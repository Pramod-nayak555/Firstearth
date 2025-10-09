package com.blute.fearth.web.rest;

import com.blute.fearth.repository.MediaGrpRepository;
import com.blute.fearth.service.MediaGrpQueryService;
import com.blute.fearth.service.MediaGrpService;
import com.blute.fearth.service.criteria.MediaGrpCriteria;
import com.blute.fearth.service.criteria.MerchandizeCriteria;
import com.blute.fearth.service.dto.FeedbackDTO;
import com.blute.fearth.service.dto.MediaGrpDTO;
import com.blute.fearth.service.dto.MerchandizeDTO;
import com.blute.fearth.web.rest.errors.BadRequestAlertException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.blute.fearth.domain.MediaGrp}.
 */
@RestController
@RequestMapping("/api")
public class MediaGrpResource {

    private final Logger log = LoggerFactory.getLogger(MediaGrpResource.class);

    private static final String ENTITY_NAME = "mediaGrp";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final MediaGrpService mediaGrpService;

    private final MediaGrpRepository mediaGrpRepository;

    private final MediaGrpQueryService mediaGrpQueryService;

    public MediaGrpResource(
        MediaGrpService mediaGrpService,
        MediaGrpRepository mediaGrpRepository,
        MediaGrpQueryService mediaGrpQueryService
    ) {
        this.mediaGrpService = mediaGrpService;
        this.mediaGrpRepository = mediaGrpRepository;
        this.mediaGrpQueryService = mediaGrpQueryService;
    }

    /**
     * {@code POST  /media-grps} : Create a new mediaGrp.
     *
     * @param mediaGrpDTO the mediaGrpDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new mediaGrpDTO, or with status {@code 400 (Bad Request)} if the mediaGrp has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/media-grps")
    public ResponseEntity<MediaGrpDTO> createMediaGrp(@Valid @RequestBody MediaGrpDTO mediaGrpDTO) throws URISyntaxException {
        log.debug("REST request to save MediaGrp : {}", mediaGrpDTO);
        if (mediaGrpDTO.getId() != null) {
            throw new BadRequestAlertException("A new mediaGrp cannot already have an ID", ENTITY_NAME, "idexists");
        }
        MediaGrpDTO result = mediaGrpService.save(mediaGrpDTO);
        return ResponseEntity
            .created(new URI("/api/media-grps/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /media-grps/:id} : Updates an existing mediaGrp.
     *
     * @param id the id of the mediaGrpDTO to save.
     * @param mediaGrpDTO the mediaGrpDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mediaGrpDTO,
     * or with status {@code 400 (Bad Request)} if the mediaGrpDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the mediaGrpDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/media-grps/{id}")
    public ResponseEntity<MediaGrpDTO> updateMediaGrp(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody MediaGrpDTO mediaGrpDTO
    ) throws URISyntaxException {
        log.debug("REST request to update MediaGrp : {}, {}", id, mediaGrpDTO);
        if (mediaGrpDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mediaGrpDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mediaGrpRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        MediaGrpDTO result = mediaGrpService.save(mediaGrpDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mediaGrpDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /media-grps/:id} : Partial updates given fields of an existing mediaGrp, field will ignore if it is null
     *
     * @param id the id of the mediaGrpDTO to save.
     * @param mediaGrpDTO the mediaGrpDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mediaGrpDTO,
     * or with status {@code 400 (Bad Request)} if the mediaGrpDTO is not valid,
     * or with status {@code 404 (Not Found)} if the mediaGrpDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the mediaGrpDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/media-grps/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MediaGrpDTO> partialUpdateMediaGrp(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody MediaGrpDTO mediaGrpDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update MediaGrp partially : {}, {}", id, mediaGrpDTO);
        if (mediaGrpDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mediaGrpDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mediaGrpRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MediaGrpDTO> result = mediaGrpService.partialUpdate(mediaGrpDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mediaGrpDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /media-grps} : get all the mediaGrps.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of mediaGrps in body.
     */
    @GetMapping("/media-grps")
    public ResponseEntity<List<MediaGrpDTO>> getAllMediaGrps(
    		@org.springdoc.api.annotations.ParameterObject MediaGrpCriteria criteria,
        @org.springdoc.api.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get MediaGrps by criteria: {}", criteria);
        Page<MediaGrpDTO> page = mediaGrpQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }
    
    
    @GetMapping("/media-grps/dropdown")
    public ResponseEntity<List<MediaGrpDTO>> getallactive(MediaGrpCriteria criteria,Pageable pageable){
    	log.debug("Request to get all tutorials {}",criteria);
    	Page<MediaGrpDTO> page =mediaGrpQueryService.findActive(criteria,pageable);
    	HttpHeaders headers= PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
    	return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /media-grps/count} : count all the mediaGrps.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/media-grps/count")
    public ResponseEntity<Long> countMediaGrps(@org.springdoc.api.annotations.ParameterObject MediaGrpCriteria criteria) {
        log.debug("REST request to count MediaGrps by criteria: {}", criteria);
        return ResponseEntity.ok().body(mediaGrpQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /media-grps/:id} : get the "id" mediaGrp.
     *
     * @param id the id of the mediaGrpDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the mediaGrpDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/media-grps/{id}")
    public ResponseEntity<MediaGrpDTO> getMediaGrp(@PathVariable Long id) {
        log.debug("REST request to get MediaGrp : {}", id);
        Optional<MediaGrpDTO> mediaGrpDTO = mediaGrpService.findOne(id);
        return ResponseUtil.wrapOrNotFound(mediaGrpDTO);
    }
    
    /**
     * {@code GET  /mediagrp} : get the list of feedback.
     *
     * criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the mediagrp, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/media-grps/list")
    public ResponseEntity<List<MediaGrpDTO>>getAllMedias(@org.springdoc.api.annotations.ParameterObject MediaGrpCriteria criteria){
    	log.debug("[<REST request to get media group by criteria:{}>]", criteria);
    	List<MediaGrpDTO>list =mediaGrpQueryService.findByCriteria(criteria);
    	return new ResponseEntity<List<MediaGrpDTO>>(list, HttpStatus.OK);
    }

    /**
     * {@code DELETE  /media-grps/:id} : delete the "id" mediaGrp.
     *
     * @param id the id of the mediaGrpDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/media-grps/{id}")
    public ResponseEntity<Void> deleteMediaGrp(@PathVariable Long id) {
        log.debug("REST request to delete MediaGrp : {}", id);
        mediaGrpService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
