package com.blute.fearth.service;

import com.blute.fearth.service.dto.CategoryRefDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.blute.fearth.domain.CategoryRef}.
 */
public interface CategoryRefService {
    /**
     * Save a categoryRef.
     *
     * @param categoryRefDTO the entity to save.
     * @return the persisted entity.
     */
    CategoryRefDTO save(CategoryRefDTO categoryRefDTO);

    /**
     * Partially updates a categoryRef.
     *
     * @param categoryRefDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<CategoryRefDTO> partialUpdate(CategoryRefDTO categoryRefDTO);

    /**
     * Get all the categoryRefs.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<CategoryRefDTO> findAll(Pageable pageable);

    /**
     * Get the "id" categoryRef.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<CategoryRefDTO> findOne(Long id);

    /**
     * Delete the "id" categoryRef.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
