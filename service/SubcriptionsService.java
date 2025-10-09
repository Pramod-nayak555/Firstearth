package com.blute.fearth.service;

import com.blute.fearth.service.dto.SubcriptionsDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.blute.fearth.domain.Subcriptions}.
 */
public interface SubcriptionsService {
    /**
     * Save a subcriptions.
     *
     * @param subcriptionsDTO the entity to save.
     * @return the persisted entity.
     */
    SubcriptionsDTO save(SubcriptionsDTO subcriptionsDTO);

    /**
     * Partially updates a subcriptions.
     *
     * @param subcriptionsDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<SubcriptionsDTO> partialUpdate(SubcriptionsDTO subcriptionsDTO);

    /**
     * Get all the subcriptions.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<SubcriptionsDTO> findAll(Pageable pageable);

    /**
     * Get the "id" subcriptions.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<SubcriptionsDTO> findOne(Long id);

    /**
     * Delete the "id" subcriptions.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
