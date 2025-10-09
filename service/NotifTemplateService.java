package com.blute.fearth.service;

import com.blute.fearth.service.dto.NotifTemplateDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.blute.fearth.domain.NotifTemplate}.
 */
public interface NotifTemplateService {
    /**
     * Save a notifTemplate.
     *
     * @param notifTemplateDTO the entity to save.
     * @return the persisted entity.
     */
    NotifTemplateDTO save(NotifTemplateDTO notifTemplateDTO);

    /**
     * Partially updates a notifTemplate.
     *
     * @param notifTemplateDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<NotifTemplateDTO> partialUpdate(NotifTemplateDTO notifTemplateDTO);

    /**
     * Get all the notifTemplates.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<NotifTemplateDTO> findAll(Pageable pageable);

    /**
     * Get the "id" notifTemplate.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<NotifTemplateDTO> findOne(Long id);

    /**
     * Delete the "id" notifTemplate.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
