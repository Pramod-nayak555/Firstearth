package com.blute.fearth.service.impl;

import com.blute.fearth.domain.Media;
import com.blute.fearth.domain.Merchandize;
import com.blute.fearth.repository.MerchandizeRepository;
import com.blute.fearth.service.MediaService;
import com.blute.fearth.service.MerchandizeQueryService;
import com.blute.fearth.service.MerchandizeService;
import com.blute.fearth.service.criteria.MerchandizeCriteria;
import com.blute.fearth.service.dto.MediaDTO;
import com.blute.fearth.service.dto.MerchandizeDTO;
import com.blute.fearth.service.dto.MerchandizeMediaDTO;
import com.blute.fearth.service.mapper.MerchandizeMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link Merchandize}.
 */
@Service
@Transactional
public class MerchandizeServiceImpl implements MerchandizeService {

    private final Logger log = LoggerFactory.getLogger(MerchandizeServiceImpl.class);

    private final MerchandizeRepository merchandizeRepository;

    private final MerchandizeMapper merchandizeMapper;
    
    @Autowired
	private MerchandizeQueryService merchandizeQueryService;

	@Autowired
	private MediaService mediaService;


    public MerchandizeServiceImpl(MerchandizeRepository merchandizeRepository, MerchandizeMapper merchandizeMapper) {
        this.merchandizeRepository = merchandizeRepository;
        this.merchandizeMapper = merchandizeMapper;
    }

    @Override
    public MerchandizeDTO save(MerchandizeDTO merchandizeDTO) {
        log.debug("Request to save Merchandize : {}", merchandizeDTO);
        Merchandize merchandize = merchandizeMapper.toEntity(merchandizeDTO);
        merchandize = merchandizeRepository.save(merchandize);
        return merchandizeMapper.toDto(merchandize);
    }

    @Override
    public Optional<MerchandizeDTO> partialUpdate(MerchandizeDTO merchandizeDTO) {
        log.debug("Request to partially update Merchandize : {}", merchandizeDTO);

        return merchandizeRepository
            .findById(merchandizeDTO.getId())
            .map(existingMerchandize -> {
                merchandizeMapper.partialUpdate(existingMerchandize, merchandizeDTO);

                return existingMerchandize;
            })
            .map(merchandizeRepository::save)
            .map(merchandizeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<MerchandizeDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Merchandizes");
        return merchandizeRepository.findAll(pageable).map(merchandizeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MerchandizeDTO> findOne(Long id) {
        log.debug("Request to get Merchandize : {}", id);
        return merchandizeRepository.findById(id).map(merchandizeMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete Merchandize : {}", id);
        merchandizeRepository.deleteById(id);
    }

	@Override
	public Optional<MediaDTO> findByMediaId(Media mediagrpIdMedia) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<MerchandizeMediaDTO> getMerchandizeMedia(MerchandizeCriteria criteria, Pageable pageable) {
		log.debug("Request to get meadia for mechandise");
		List<MerchandizeMediaDTO> merchandizeMediaDTOs = new ArrayList<MerchandizeMediaDTO>();

		Page<MerchandizeDTO> page = merchandizeQueryService.findByCriteria(criteria, pageable);

		for (MerchandizeDTO merchandizeDTO : page) {
			List<MediaDTO> mediaDTOs = mediaService.getByMediaGroup(merchandizeDTO.getMediagrp());
			log.debug("mediaDTO*********** {}", mediaDTOs.size());

			MerchandizeMediaDTO merchandizeMedia = new MerchandizeMediaDTO();

			merchandizeMedia.setId(merchandizeDTO.getId());
			merchandizeMedia.setMname(merchandizeDTO.getMname());
			merchandizeMedia.setMdesc(merchandizeDTO.getMdesc());
			merchandizeMedia.setMprice(merchandizeDTO.getMprice());
			merchandizeMedia.setMoffer(merchandizeDTO.getMoffer());
			merchandizeMedia.setStatus(merchandizeDTO.getStatus());
//			merchandizeMedia.setMediagrp(merchandizeDTO.getMediagrp());
			merchandizeMedia.setMedias(mediaDTOs);
			merchandizeMediaDTOs.add(merchandizeMedia);

		}

		return merchandizeMediaDTOs;
	}

}
