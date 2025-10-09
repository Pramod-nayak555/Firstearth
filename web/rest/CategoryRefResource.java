package com.blute.fearth.web.rest;

import com.blute.fearth.repository.CategoryRefRepository;
import com.blute.fearth.service.CategoryRefQueryService;
import com.blute.fearth.service.CategoryRefService;
import com.blute.fearth.service.criteria.CategoryRefCriteria;
import com.blute.fearth.service.criteria.SectionCriteria;
import com.blute.fearth.service.dto.CategoryRefDTO;
import com.blute.fearth.service.dto.SectionDTO;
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
import org.springdoc.api.annotations.ParameterObject;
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
 * REST controller for managing {@link com.blute.fearth.domain.CategoryRef}.
 */
@RestController
@RequestMapping("/api")
public class CategoryRefResource {

    private final Logger log = LoggerFactory.getLogger(CategoryRefResource.class);

    private static final String ENTITY_NAME = "categoryRef";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final CategoryRefService categoryRefService;

    private final CategoryRefRepository categoryRefRepository;

    private final CategoryRefQueryService categoryRefQueryService;

    public CategoryRefResource(
        CategoryRefService categoryRefService,
        CategoryRefRepository categoryRefRepository,
        CategoryRefQueryService categoryRefQueryService
    ) {
        this.categoryRefService = categoryRefService;
        this.categoryRefRepository = categoryRefRepository;
        this.categoryRefQueryService = categoryRefQueryService;
    }

    /**
     * {@code POST  /category-refs} : Create a new categoryRef.
     *
     * @param categoryRefDTO the categoryRefDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new categoryRefDTO, or with status {@code 400 (Bad Request)} if the categoryRef has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/category-refs")
    public ResponseEntity<CategoryRefDTO> createCategoryRef(@Valid @RequestBody CategoryRefDTO categoryRefDTO) throws URISyntaxException {
        log.debug("REST request to save CategoryRef : {}", categoryRefDTO);
        if (categoryRefDTO.getId() != null) {
            throw new BadRequestAlertException("A new categoryRef cannot already have an ID", ENTITY_NAME, "idexists");
        }
        CategoryRefDTO result = categoryRefService.save(categoryRefDTO);
        return ResponseEntity
            .created(new URI("/api/category-refs/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }


    /**
     * {@code PUT  /category-refs/:id} : Updates an existing categoryRef.
     *
     * @param id the id of the categoryRefDTO to save.
     * @param categoryRefDTO the categoryRefDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated categoryRefDTO,
     * or with status {@code 400 (Bad Request)} if the categoryRefDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the categoryRefDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/category-refs/{id}")
    public ResponseEntity<CategoryRefDTO> updateCategoryRef(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody CategoryRefDTO categoryRefDTO
    ) throws URISyntaxException {
        log.debug("REST request to update CategoryRef : {}, {}", id, categoryRefDTO);
        if (categoryRefDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, categoryRefDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!categoryRefRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        CategoryRefDTO result = categoryRefService.save(categoryRefDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, categoryRefDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /category-refs/:id} : Partial updates given fields of an existing categoryRef, field will ignore if it is null
     *
     * @param id the id of the categoryRefDTO to save.
     * @param categoryRefDTO the categoryRefDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated categoryRefDTO,
     * or with status {@code 400 (Bad Request)} if the categoryRefDTO is not valid,
     * or with status {@code 404 (Not Found)} if the categoryRefDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the categoryRefDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/category-refs/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<CategoryRefDTO> partialUpdateCategoryRef(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody CategoryRefDTO categoryRefDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update CategoryRef partially : {}, {}", id, categoryRefDTO);
        if (categoryRefDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, categoryRefDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!categoryRefRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<CategoryRefDTO> result = categoryRefService.partialUpdate(categoryRefDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, categoryRefDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /category-refs} : get all the categoryRefs.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of categoryRefs in body.
     */
    @GetMapping("/category-refs")
    public ResponseEntity<List<CategoryRefDTO>> getAllCategoryRefs(
    		@org.springdoc.api.annotations.ParameterObject CategoryRefCriteria criteria,
        @org.springdoc.api.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get CategoryRefs by criteria: {}", criteria);
        Page<CategoryRefDTO> page = categoryRefQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }
    
    @GetMapping("/category-refs/dropdown")
    public ResponseEntity<List<CategoryRefDTO>> getallactive(CategoryRefCriteria criteria,Pageable pageable){
    	log.debug("getting all categories-ref {}",criteria);
    	Page<CategoryRefDTO> page = categoryRefQueryService.findactive(criteria,pageable);
    	log.debug("getting all the categories-ref based on status {}",page);
    	 HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
         return ResponseEntity.ok().headers(headers).body(page.getContent());
    	
   }
    
    @GetMapping("/category-refs/list")
    public ResponseEntity<List<CategoryRefDTO>> getAllCategoryRefList(
    		@org.springdoc.api.annotations.ParameterObject CategoryRefCriteria criteria) {
        log.debug("REST request to get CategoryRefs list  by criteria: {}", criteria);
        List<CategoryRefDTO> list = categoryRefQueryService.findByCriteria(criteria);
        return new ResponseEntity<List<CategoryRefDTO>>(list, HttpStatus.OK);
    }

    /**
     * {@code GET  /category-refs/count} : count all the categoryRefs.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/category-refs/count")
    public ResponseEntity<Long> countCategoryRefs(
    		@org.springdoc.api.annotations.ParameterObject CategoryRefCriteria criteria) {
        log.debug("REST request to count CategoryRefs by criteria: {}", criteria);
        return ResponseEntity.ok().body(categoryRefQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /category-refs/:id} : get the "id" categoryRef.
     *
     * @param id the id of the categoryRefDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the categoryRefDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/category-refs/{id}")
    public ResponseEntity<CategoryRefDTO> getCategoryRef(@PathVariable Long id) {
        log.debug("REST request to get CategoryRef : {}", id);
        Optional<CategoryRefDTO> categoryRefDTO = categoryRefService.findOne(id);
        return ResponseUtil.wrapOrNotFound(categoryRefDTO);
    }

    /**
     * {@code DELETE  /category-refs/:id} : delete the "id" categoryRef.
     *
     * @param id the id of the categoryRefDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/category-refs/{id}")
    public ResponseEntity<Void> deleteCategoryRef(@PathVariable Long id) {
        log.debug("REST request to delete CategoryRef : {}", id);
        categoryRefService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
