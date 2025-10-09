package com.blute.fearth.web.rest;

import com.blute.fearth.repository.DispatchRepository;
import com.blute.fearth.service.DispatchQueryService;
import com.blute.fearth.service.DispatchService;
import com.blute.fearth.service.criteria.DispatchCriteria;
import com.blute.fearth.service.dto.DispatchDTO;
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
 * REST controller for managing {@link com.blute.fearth.domain.Dispatch}.
 */
@RestController
@RequestMapping("/api")
public class DispatchResource {

    private final Logger log = LoggerFactory.getLogger(DispatchResource.class);

    private static final String ENTITY_NAME = "dispatch";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final DispatchService dispatchService;

    private final DispatchRepository dispatchRepository;

    private final DispatchQueryService dispatchQueryService;

    public DispatchResource(
        DispatchService dispatchService,
        DispatchRepository dispatchRepository,
        DispatchQueryService dispatchQueryService
    ) {
        this.dispatchService = dispatchService;
        this.dispatchRepository = dispatchRepository;
        this.dispatchQueryService = dispatchQueryService;
    }

    /**
     * {@code POST  /dispatches} : Create a new dispatch.
     *
     * @param dispatchDTO the dispatchDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new dispatchDTO, or with status {@code 400 (Bad Request)} if the dispatch has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/dispatches")
    public ResponseEntity<DispatchDTO> createDispatch(@Valid @RequestBody DispatchDTO dispatchDTO) throws URISyntaxException {
        log.debug("REST request to save Dispatch : {}", dispatchDTO);
        if (dispatchDTO.getId() != null) {
            throw new BadRequestAlertException("A new dispatch cannot already have an ID", ENTITY_NAME, "idexists");
        }
        DispatchDTO result = dispatchService.save(dispatchDTO);
        return ResponseEntity
            .created(new URI("/api/dispatches/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /dispatches/:id} : Updates an existing dispatch.
     *
     * @param id the id of the dispatchDTO to save.
     * @param dispatchDTO the dispatchDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated dispatchDTO,
     * or with status {@code 400 (Bad Request)} if the dispatchDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the dispatchDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/dispatches/{id}")
    public ResponseEntity<DispatchDTO> updateDispatch(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody DispatchDTO dispatchDTO
    ) throws URISyntaxException {
        log.debug("REST request to update Dispatch : {}, {}", id, dispatchDTO);
        if (dispatchDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, dispatchDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!dispatchRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        DispatchDTO result = dispatchService.save(dispatchDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, dispatchDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /dispatches/:id} : Partial updates given fields of an existing dispatch, field will ignore if it is null
     *
     * @param id the id of the dispatchDTO to save.
     * @param dispatchDTO the dispatchDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated dispatchDTO,
     * or with status {@code 400 (Bad Request)} if the dispatchDTO is not valid,
     * or with status {@code 404 (Not Found)} if the dispatchDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the dispatchDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/dispatches/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<DispatchDTO> partialUpdateDispatch(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody DispatchDTO dispatchDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update Dispatch partially : {}, {}", id, dispatchDTO);
        if (dispatchDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, dispatchDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!dispatchRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DispatchDTO> result = dispatchService.partialUpdate(dispatchDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, dispatchDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /dispatches} : get all the dispatches.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of dispatches in body.
     */
    @GetMapping("/dispatches")
    public ResponseEntity<List<DispatchDTO>> getAllDispatches(
    		@org.springdoc.api.annotations.ParameterObject DispatchCriteria criteria,
        @org.springdoc.api.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get Dispatches by criteria: {}", criteria);
        Page<DispatchDTO> page = dispatchQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }
    
    
    @GetMapping("/dispatches/dropdown")
    public ResponseEntity<List<DispatchDTO>> getallactive(DispatchCriteria criteria,Pageable pageable){
    	log.debug("Request to get all tutorials {}",criteria);
    	Page<DispatchDTO> page =dispatchQueryService.findActive(criteria,pageable);
    	HttpHeaders headers= PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
    	return ResponseEntity.ok().headers(headers).body(page.getContent());
    }
    
    @GetMapping("/dispatches/list")
    public ResponseEntity<List<DispatchDTO>> getAlldispatchesList(
    		@org.springdoc.api.annotations.ParameterObject DispatchCriteria criteria) {
        log.debug("REST request to get dispatches by criteria: {}", criteria);
        List<DispatchDTO> list = dispatchQueryService.findByCriteria(criteria);
        return new ResponseEntity<List<DispatchDTO>>(list, HttpStatus.OK);
    }

    /**
     * {@code GET  /dispatches/count} : count all the dispatches.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/dispatches/count")
    public ResponseEntity<Long> countDispatches(@org.springdoc.api.annotations.ParameterObject DispatchCriteria criteria) {
        log.debug("REST request to count Dispatches by criteria: {}", criteria);
        return ResponseEntity.ok().body(dispatchQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /dispatches/:id} : get the "id" dispatch.
     *
     * @param id the id of the dispatchDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the dispatchDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/dispatches/{id}")
    public ResponseEntity<DispatchDTO> getDispatch(@PathVariable Long id) {
        log.debug("REST request to get Dispatch : {}", id);
        Optional<DispatchDTO> dispatchDTO = dispatchService.findOne(id);
        return ResponseUtil.wrapOrNotFound(dispatchDTO);
    }

    /**
     * {@code DELETE  /dispatches/:id} : delete the "id" dispatch.
     *
     * @param id the id of the dispatchDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/dispatches/{id}")
    public ResponseEntity<Void> deleteDispatch(@PathVariable Long id) {
        log.debug("REST request to delete Dispatch : {}", id);
        dispatchService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
