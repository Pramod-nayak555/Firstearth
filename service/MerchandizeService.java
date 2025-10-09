package com.blute.fearth.service;

import com.blute.fearth.domain.Media;
import com.blute.fearth.service.criteria.MerchandizeCriteria;
import com.blute.fearth.service.dto.MediaDTO;
import com.blute.fearth.service.dto.MerchandizeDTO;
import com.blute.fearth.service.dto.MerchandizeMediaDTO;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.blute.fearth.domain.Merchandize}.
 */
public interface MerchandizeService {
    /**
     * Save a merchandize.
     *
     * @param merchandizeDTO the entity to save.
     * @return the persisted entity.
     */
    MerchandizeDTO save(MerchandizeDTO merchandizeDTO);

    /**
     * Partially updates a merchandize.
     *
     * @param merchandizeDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<MerchandizeDTO> partialUpdate(MerchandizeDTO merchandizeDTO);

    /**
     * Get all the merchandizes.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<MerchandizeDTO> findAll(Pageable pageable);

    /**
     * Get the "id" merchandize.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<MerchandizeDTO> findOne(Long id);
    
    
    
    Optional<MediaDTO>findByMediaId(Media mediagrpIdMedia);
    
    
	List<MerchandizeMediaDTO> getMerchandizeMedia(MerchandizeCriteria criteria, Pageable page);


    /**
     * Delete the "id" merchandize.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
