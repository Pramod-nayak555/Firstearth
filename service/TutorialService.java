package com.blute.fearth.service;

import com.blute.fearth.service.dto.TutorialDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.blute.fearth.domain.Tutorial}.
 */
public interface TutorialService {
    /**
     * Save a tutorial.
     *
     * @param tutorialDTO the entity to save.
     * @return the persisted entity.
     */
    TutorialDTO save(TutorialDTO tutorialDTO);

    /**
     * Partially updates a tutorial.
     *
     * @param tutorialDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<TutorialDTO> partialUpdate(TutorialDTO tutorialDTO);

    /**
     * Get all the tutorials.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<TutorialDTO> findAll(Pageable pageable);

    /**
     * Get the "id" tutorial.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<TutorialDTO> findOne(Long id);

    /**
     * Delete the "id" tutorial.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
