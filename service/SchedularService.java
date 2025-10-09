package com.blute.fearth.service;

import com.blute.fearth.service.dto.SchedularDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.blute.fearth.domain.Schedular}.
 */
public interface SchedularService {
    /**
     * Save a schedular.
     *
     * @param schedularDTO the entity to save.
     * @return the persisted entity.
     */
    SchedularDTO save(SchedularDTO schedularDTO);

    /**
     * Partially updates a schedular.
     *
     * @param schedularDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<SchedularDTO> partialUpdate(SchedularDTO schedularDTO);

    /**
     * Get all the schedulars.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<SchedularDTO> findAll(Pageable pageable);

    /**
     * Get the "id" schedular.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<SchedularDTO> findOne(Long id);

    /**
     * Delete the "id" schedular.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
