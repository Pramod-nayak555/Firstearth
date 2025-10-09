package com.blute.fearth.web.rest;

import com.blute.fearth.repository.SchedularRepository;
import com.blute.fearth.service.SchedularQueryService;
import com.blute.fearth.service.SchedularService;
import com.blute.fearth.service.criteria.SchedularCriteria;
import com.blute.fearth.service.dto.SchedularDTO;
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
 * REST controller for managing {@link com.blute.fearth.domain.Schedular}.
 */
@RestController
@RequestMapping("/api")
public class SchedularResource {

    private final Logger log = LoggerFactory.getLogger(SchedularResource.class);

    private static final String ENTITY_NAME = "schedular";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final SchedularService schedularService;

    private final SchedularRepository schedularRepository;

    private final SchedularQueryService schedularQueryService;

    public SchedularResource(
        SchedularService schedularService,
        SchedularRepository schedularRepository,
        SchedularQueryService schedularQueryService
    ) {
        this.schedularService = schedularService;
        this.schedularRepository = schedularRepository;
        this.schedularQueryService = schedularQueryService;
    }

    /**
     * {@code POST  /schedulars} : Create a new schedular.
     *
     * @param schedularDTO the schedularDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new schedularDTO, or with status {@code 400 (Bad Request)} if the schedular has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/schedulars")
    public ResponseEntity<SchedularDTO> createSchedular(@Valid @RequestBody SchedularDTO schedularDTO) throws URISyntaxException {
        log.debug("REST request to save Schedular : {}", schedularDTO);
        if (schedularDTO.getId() != null) {
            throw new BadRequestAlertException("A new schedular cannot already have an ID", ENTITY_NAME, "idexists");
        }
        SchedularDTO result = schedularService.save(schedularDTO);
        return ResponseEntity
            .created(new URI("/api/schedulars/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /schedulars/:id} : Updates an existing schedular.
     *
     * @param id the id of the schedularDTO to save.
     * @param schedularDTO the schedularDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated schedularDTO,
     * or with status {@code 400 (Bad Request)} if the schedularDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the schedularDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/schedulars/{id}")
    public ResponseEntity<SchedularDTO> updateSchedular(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody SchedularDTO schedularDTO
    ) throws URISyntaxException {
        log.debug("REST request to update Schedular : {}, {}", id, schedularDTO);
        if (schedularDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, schedularDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!schedularRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        SchedularDTO result = schedularService.save(schedularDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, schedularDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /schedulars/:id} : Partial updates given fields of an existing schedular, field will ignore if it is null
     *
     * @param id the id of the schedularDTO to save.
     * @param schedularDTO the schedularDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated schedularDTO,
     * or with status {@code 400 (Bad Request)} if the schedularDTO is not valid,
     * or with status {@code 404 (Not Found)} if the schedularDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the schedularDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/schedulars/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<SchedularDTO> partialUpdateSchedular(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody SchedularDTO schedularDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update Schedular partially : {}, {}", id, schedularDTO);
        if (schedularDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, schedularDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!schedularRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<SchedularDTO> result = schedularService.partialUpdate(schedularDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, schedularDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /schedulars} : get all the schedulars.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of schedulars in body.
     */
    @GetMapping("/schedulars")
    public ResponseEntity<List<SchedularDTO>> getAllSchedulars(
    		@org.springdoc.api.annotations.ParameterObject SchedularCriteria criteria,
        @org.springdoc.api.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get Schedulars by criteria: {}", criteria);
        Page<SchedularDTO> page = schedularQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    
    @GetMapping("/schedulars/dropdown")
    public ResponseEntity<List<SchedularDTO>> getallactive(SchedularCriteria criteria,Pageable pageable){
    	log.debug("Request to get all tutorials {}",criteria);
    	Page<SchedularDTO> page =schedularQueryService.findActive(criteria,pageable);
    	HttpHeaders headers= PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
    	return ResponseEntity.ok().headers(headers).body(page.getContent());
    }
    /**
     * {@code GET  /schedulars/count} : count all the schedulars.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/schedulars/count")
    public ResponseEntity<Long> countSchedulars(@org.springdoc.api.annotations.ParameterObject SchedularCriteria criteria) {
        log.debug("REST request to count Schedulars by criteria: {}", criteria);
        return ResponseEntity.ok().body(schedularQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /schedulars/:id} : get the "id" schedular.
     *
     * @param id the id of the schedularDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the schedularDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/schedulars/{id}")
    public ResponseEntity<SchedularDTO> getSchedular(@PathVariable Long id) {
        log.debug("REST request to get Schedular : {}", id);
        Optional<SchedularDTO> schedularDTO = schedularService.findOne(id);
        return ResponseUtil.wrapOrNotFound(schedularDTO);
    }
    
    /**
     * {@code GET  /c} : count all the schedulers.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/schedulers/list")
    public ResponseEntity<List<SchedularDTO>> getAllSchedulers(@org.springdoc.api.annotations.ParameterObject SchedularCriteria criteria){
    	log.debug("[<REST request to get schedulers group by criteria:{}>]", criteria);
    	List<SchedularDTO>list = schedularQueryService.findByCriteria(criteria);
    	return new ResponseEntity<List<SchedularDTO>>(list, HttpStatus.OK);
    }

    /**
     * {@code DELETE  /schedulars/:id} : delete the "id" schedular.
     *
     * @param id the id of the schedularDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/schedulars/{id}")
    public ResponseEntity<Void> deleteSchedular(@PathVariable Long id) {
        log.debug("REST request to delete Schedular : {}", id);
        schedularService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
