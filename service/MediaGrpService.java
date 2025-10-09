package com.blute.fearth.service;

import com.blute.fearth.service.dto.MediaGrpDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.blute.fearth.domain.MediaGrp}.
 */
public interface MediaGrpService {
    /**
     * Save a mediaGrp.
     *
     * @param mediaGrpDTO the entity to save.
     * @return the persisted entity.
     */
    MediaGrpDTO save(MediaGrpDTO mediaGrpDTO);

    /**
     * Partially updates a mediaGrp.
     *
     * @param mediaGrpDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<MediaGrpDTO> partialUpdate(MediaGrpDTO mediaGrpDTO);

    /**
     * Get all the mediaGrps.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<MediaGrpDTO> findAll(Pageable pageable);

    /**
     * Get the "id" mediaGrp.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<MediaGrpDTO> findOne(Long id);

    /**
     * Delete the "id" mediaGrp.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
