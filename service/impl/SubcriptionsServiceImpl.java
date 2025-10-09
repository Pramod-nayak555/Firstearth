package com.blute.fearth.service.impl;

import com.blute.fearth.domain.Subcriptions;
import com.blute.fearth.repository.SubcriptionsRepository;
import com.blute.fearth.service.SubcriptionsService;
import com.blute.fearth.service.dto.SubcriptionsDTO;
import com.blute.fearth.service.mapper.SubcriptionsMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link Subcriptions}.
 */
@Service
@Transactional
public class SubcriptionsServiceImpl implements SubcriptionsService {

    private final Logger log = LoggerFactory.getLogger(SubcriptionsServiceImpl.class);

    private final SubcriptionsRepository subcriptionsRepository;

    private final SubcriptionsMapper subcriptionsMapper;

    public SubcriptionsServiceImpl(SubcriptionsRepository subcriptionsRepository, SubcriptionsMapper subcriptionsMapper) {
        this.subcriptionsRepository = subcriptionsRepository;
        this.subcriptionsMapper = subcriptionsMapper;
    }

    @Override
    public SubcriptionsDTO save(SubcriptionsDTO subcriptionsDTO) {
        log.debug("Request to save Subcriptions : {}", subcriptionsDTO);
        Subcriptions subcriptions = subcriptionsMapper.toEntity(subcriptionsDTO);
        subcriptions = subcriptionsRepository.save(subcriptions);
        return subcriptionsMapper.toDto(subcriptions);
    }

    @Override
    public Optional<SubcriptionsDTO> partialUpdate(SubcriptionsDTO subcriptionsDTO) {
        log.debug("Request to partially update Subcriptions : {}", subcriptionsDTO);

        return subcriptionsRepository
            .findById(subcriptionsDTO.getId())
            .map(existingSubcriptions -> {
                subcriptionsMapper.partialUpdate(existingSubcriptions, subcriptionsDTO);

                return existingSubcriptions;
            })
            .map(subcriptionsRepository::save)
            .map(subcriptionsMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SubcriptionsDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Subcriptions");
        return subcriptionsRepository.findAll(pageable).map(subcriptionsMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SubcriptionsDTO> findOne(Long id) {
        log.debug("Request to get Subcriptions : {}", id);
        return subcriptionsRepository.findById(id).map(subcriptionsMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete Subcriptions : {}", id);
        subcriptionsRepository.deleteById(id);
    }
}
