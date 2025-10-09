package com.blute.fearth.service;

import com.blute.fearth.service.dto.AdvertisementDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.blute.fearth.domain.Advertisement}.
 */
public interface AdvertisementService {
    /**
     * Save a advertisement.
     *
     * @param advertisementDTO the entity to save.
     * @return the persisted entity.
     */
    AdvertisementDTO save(AdvertisementDTO advertisementDTO);

    /**
     * Partially updates a advertisement.
     *
     * @param advertisementDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<AdvertisementDTO> partialUpdate(AdvertisementDTO advertisementDTO);

    /**
     * Get all the advertisements.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<AdvertisementDTO> findAll(Pageable pageable);

    /**
     * Get the "id" advertisement.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<AdvertisementDTO> findOne(Long id);

    /**
     * Delete the "id" advertisement.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
