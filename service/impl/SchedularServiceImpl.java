package com.blute.fearth.service.impl;

import com.blute.fearth.domain.Schedular;
import com.blute.fearth.repository.SchedularRepository;
import com.blute.fearth.service.SchedularService;
import com.blute.fearth.service.dto.SchedularDTO;
import com.blute.fearth.service.mapper.SchedularMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link Schedular}.
 */
@Service
@Transactional
public class SchedularServiceImpl implements SchedularService {

    private final Logger log = LoggerFactory.getLogger(SchedularServiceImpl.class);

    private final SchedularRepository schedularRepository;

    private final SchedularMapper schedularMapper;

    public SchedularServiceImpl(SchedularRepository schedularRepository, SchedularMapper schedularMapper) {
        this.schedularRepository = schedularRepository;
        this.schedularMapper = schedularMapper;
    }

    @Override
    public SchedularDTO save(SchedularDTO schedularDTO) {
        log.debug("Request to save Schedular : {}", schedularDTO);
        Schedular schedular = schedularMapper.toEntity(schedularDTO);
        schedular = schedularRepository.save(schedular);
        return schedularMapper.toDto(schedular);
    }

    @Override
    public Optional<SchedularDTO> partialUpdate(SchedularDTO schedularDTO) {
        log.debug("Request to partially update Schedular : {}", schedularDTO);

        return schedularRepository
            .findById(schedularDTO.getId())
            .map(existingSchedular -> {
                schedularMapper.partialUpdate(existingSchedular, schedularDTO);

                return existingSchedular;
            })
            .map(schedularRepository::save)
            .map(schedularMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SchedularDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Schedulars");
        return schedularRepository.findAll(pageable).map(schedularMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SchedularDTO> findOne(Long id) {
        log.debug("Request to get Schedular : {}", id);
        return schedularRepository.findById(id).map(schedularMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete Schedular : {}", id);
        schedularRepository.deleteById(id);
    }
}
