package com.blute.fearth.service;

import com.blute.fearth.service.dto.DispatchDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.blute.fearth.domain.Dispatch}.
 */
public interface DispatchService {
    /**
     * Save a dispatch.
     *
     * @param dispatchDTO the entity to save.
     * @return the persisted entity.
     */
    DispatchDTO save(DispatchDTO dispatchDTO);

    /**
     * Partially updates a dispatch.
     *
     * @param dispatchDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<DispatchDTO> partialUpdate(DispatchDTO dispatchDTO);

    /**
     * Get all the dispatches.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<DispatchDTO> findAll(Pageable pageable);

    /**
     * Get the "id" dispatch.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<DispatchDTO> findOne(Long id);

    /**
     * Delete the "id" dispatch.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
