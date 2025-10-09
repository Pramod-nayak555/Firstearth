package com.blute.fearth.web.rest;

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
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.blute.fearth.repository.SubcriptionsRepository;
import com.blute.fearth.service.SubcriptionsQueryService;
import com.blute.fearth.service.SubcriptionsService;
import com.blute.fearth.service.criteria.SubcriptionsCriteria;
import com.blute.fearth.service.criteria.TutorialCriteria;
import com.blute.fearth.service.dto.SubcriptionsDTO;
import com.blute.fearth.service.dto.TutorialDTO;
import com.blute.fearth.web.rest.errors.BadRequestAlertException;

import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.blute.fearth.domain.Subcriptions}.
 */
@RestController
@RequestMapping("/api")
public class SubcriptionsResource {

    private final Logger log = LoggerFactory.getLogger(SubcriptionsResource.class);

    private static final String ENTITY_NAME = "subcriptions";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final SubcriptionsService subcriptionsService;

    private final SubcriptionsRepository subcriptionsRepository;

    private final SubcriptionsQueryService subcriptionsQueryService;

    public SubcriptionsResource(
        SubcriptionsService subcriptionsService,
        SubcriptionsRepository subcriptionsRepository,
        SubcriptionsQueryService subcriptionsQueryService
    ) {
        this.subcriptionsService = subcriptionsService;
        this.subcriptionsRepository = subcriptionsRepository;
        this.subcriptionsQueryService = subcriptionsQueryService;
    }

    /**
     * {@code POST  /subcriptions} : Create a new subcriptions.
     *
     * @param subcriptionsDTO the subcriptionsDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new subcriptionsDTO, or with status {@code 400 (Bad Request)} if the subcriptions has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/subcriptions")
    public ResponseEntity<SubcriptionsDTO> createSubcriptions(@Valid @RequestBody SubcriptionsDTO subcriptionsDTO)
        throws URISyntaxException {
        log.debug("REST request to save Subcriptions : {}", subcriptionsDTO);
        if (subcriptionsDTO.getId() != null) {
            throw new BadRequestAlertException("A new subcriptions cannot already have an ID", ENTITY_NAME, "idexists");
        }
        SubcriptionsDTO result = subcriptionsService.save(subcriptionsDTO);
        return ResponseEntity
            .created(new URI("/api/subcriptions/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }
    
   

    /**
     * {@code PUT  /subcriptions/:id} : Updates an existing subcriptions.
     *
     * @param id the id of the subcriptionsDTO to save.
     * @param subcriptionsDTO the subcriptionsDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated subcriptionsDTO,
     * or with status {@code 400 (Bad Request)} if the subcriptionsDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the subcriptionsDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/subcriptions/{id}")
    public ResponseEntity<SubcriptionsDTO> updateSubcriptions(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody SubcriptionsDTO subcriptionsDTO
    ) throws URISyntaxException {
        log.debug("REST request to update Subcriptions : {}, {}", id, subcriptionsDTO);
        if (subcriptionsDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, subcriptionsDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!subcriptionsRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        SubcriptionsDTO result = subcriptionsService.save(subcriptionsDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, subcriptionsDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /subcriptions/:id} : Partial updates given fields of an existing subcriptions, field will ignore if it is null
     *
     * @param id the id of the subcriptionsDTO to save.
     * @param subcriptionsDTO the subcriptionsDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated subcriptionsDTO,
     * or with status {@code 400 (Bad Request)} if the subcriptionsDTO is not valid,
     * or with status {@code 404 (Not Found)} if the subcriptionsDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the subcriptionsDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/subcriptions/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<SubcriptionsDTO> partialUpdateSubcriptions(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody SubcriptionsDTO subcriptionsDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update Subcriptions partially : {}, {}", id, subcriptionsDTO);
        if (subcriptionsDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, subcriptionsDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!subcriptionsRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<SubcriptionsDTO> result = subcriptionsService.partialUpdate(subcriptionsDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, subcriptionsDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /subcriptions} : get all the subcriptions.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of subcriptions in body.
     */
    @GetMapping("/subcriptions")
    public ResponseEntity<List<SubcriptionsDTO>> getAllSubcriptions(
    		@org.springdoc.api.annotations.ParameterObject SubcriptionsCriteria criteria,
        @org.springdoc.api.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get Subcriptions by criteria: {}", criteria);
        Page<SubcriptionsDTO> page = subcriptionsQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }
    
    @GetMapping("/subcriptions/dropdown")
    public ResponseEntity<List<SubcriptionsDTO>> getallactive(SubcriptionsCriteria criteria,Pageable pageable){
    	log.debug("Request to get all tutorials {}",criteria);
    	Page<SubcriptionsDTO> page =subcriptionsQueryService.findActive(criteria,pageable);
    	HttpHeaders headers= PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
    	return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /subcriptions/count} : count all the subcriptions.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/subcriptions/count")
    public ResponseEntity<Long> countSubcriptions(@org.springdoc.api.annotations.ParameterObject SubcriptionsCriteria criteria) {
        log.debug("REST request to count Subcriptions by criteria: {}", criteria);
        return ResponseEntity.ok().body(subcriptionsQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /subcriptions/:id} : get the "id" subcriptions.
     *
     * @param id the id of the subcriptionsDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the subcriptionsDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/subcriptions/{id}")
    public ResponseEntity<SubcriptionsDTO> getSubcriptions(@PathVariable Long id) {
        log.debug("REST request to get Subcriptions : {}", id);
        Optional<SubcriptionsDTO> subcriptionsDTO = subcriptionsService.findOne(id);
        return ResponseUtil.wrapOrNotFound(subcriptionsDTO);
    }

    /**
     * {@code DELETE  /subcriptions/:id} : delete the "id" subcriptions.
     *
     * @param id the id of the subcriptionsDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/subcriptions/{id}")
    public ResponseEntity<Void> deleteSubcriptions(@PathVariable Long id) {
        log.debug("REST request to delete Subcriptions : {}", id);
        subcriptionsService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
    
    
    @GetMapping("/subscription/list")
	public ResponseEntity<List<SubcriptionsDTO>> getAllSubscription(@org.springdoc.api.annotations.ParameterObject SubcriptionsCriteria criteria) {
		log.debug("REST request to get Subscription by criteria: {}", criteria);
		List<SubcriptionsDTO> list = subcriptionsQueryService.findByCriteria(criteria);
		return new ResponseEntity<List<SubcriptionsDTO>>(list, HttpStatus.OK);
	}

    
    
}
