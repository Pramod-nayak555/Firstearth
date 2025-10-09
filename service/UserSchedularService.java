package com.blute.fearth.service;

import com.blute.fearth.service.dto.UserSchedularDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.blute.fearth.domain.UserSchedular}.
 */
public interface UserSchedularService {
    /**
     * Save a userSchedular.
     *
     * @param userSchedularDTO the entity to save.
     * @return the persisted entity.
     */
    UserSchedularDTO save(UserSchedularDTO userSchedularDTO);

    /**
     * Partially updates a userSchedular.
     *
     * @param userSchedularDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<UserSchedularDTO> partialUpdate(UserSchedularDTO userSchedularDTO);

    /**
     * Get all the userSchedulars.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<UserSchedularDTO> findAll(Pageable pageable);

    /**
     * Get the "id" userSchedular.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<UserSchedularDTO> findOne(Long id);

    /**
     * Delete the "id" userSchedular.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
