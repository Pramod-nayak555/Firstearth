package com.blute.fearth.service;

import com.blute.fearth.service.dto.UserTutorialDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.blute.fearth.domain.UserTutorial}.
 */
public interface UserTutorialService {
    /**
     * Save a userTutorial.
     *
     * @param userTutorialDTO the entity to save.
     * @return the persisted entity.
     */
    UserTutorialDTO save(UserTutorialDTO userTutorialDTO);

    /**
     * Partially updates a userTutorial.
     *
     * @param userTutorialDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<UserTutorialDTO> partialUpdate(UserTutorialDTO userTutorialDTO);

    /**
     * Get all the userTutorials.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<UserTutorialDTO> findAll(Pageable pageable);

    /**
     * Get the "id" userTutorial.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<UserTutorialDTO> findOne(Long id);

    /**
     * Delete the "id" userTutorial.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
