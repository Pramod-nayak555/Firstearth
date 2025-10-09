package com.blute.fearth.service.impl;

import com.blute.fearth.domain.Advertisement;
import com.blute.fearth.repository.AdvertisementRepository;
import com.blute.fearth.service.AdvertisementService;
import com.blute.fearth.service.dto.AdvertisementDTO;
import com.blute.fearth.service.mapper.AdvertisementMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link Advertisement}.
 */
@Service
@Transactional
public class AdvertisementServiceImpl implements AdvertisementService {

    private final Logger log = LoggerFactory.getLogger(AdvertisementServiceImpl.class);

    private final AdvertisementRepository advertisementRepository;

    private final AdvertisementMapper advertisementMapper;

    public AdvertisementServiceImpl(AdvertisementRepository advertisementRepository, AdvertisementMapper advertisementMapper) {
        this.advertisementRepository = advertisementRepository;
        this.advertisementMapper = advertisementMapper;
    }

    @Override
    public AdvertisementDTO save(AdvertisementDTO advertisementDTO) {
        log.debug("Request to save Advertisement : {}", advertisementDTO);
        Advertisement advertisement = advertisementMapper.toEntity(advertisementDTO);
        log.debug("22222222222222222222222",advertisement);
        advertisement = advertisementRepository.save(advertisement);
        log.debug("3333333333333333333333333333333",advertisement);
        return advertisementMapper.toDto(advertisement);
    }

    @Override
    public Optional<AdvertisementDTO> partialUpdate(AdvertisementDTO advertisementDTO) {
        log.debug("Request to partially update Advertisement : {}", advertisementDTO);

        return advertisementRepository
            .findById(advertisementDTO.getId())
            .map(existingAdvertisement -> {
                advertisementMapper.partialUpdate(existingAdvertisement, advertisementDTO);

                return existingAdvertisement;
            })
            .map(advertisementRepository::save)
            .map(advertisementMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AdvertisementDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Advertisements");
        return advertisementRepository.findAll(pageable).map(advertisementMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AdvertisementDTO> findOne(Long id) {
        log.debug("Request to get Advertisement : {}", id);
        return advertisementRepository.findById(id).map(advertisementMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete Advertisement : {}", id);
        advertisementRepository.deleteById(id);
    }
}
