package com.blute.fearth.web.rest;

import com.blute.fearth.repository.TutorialRepository;
import com.blute.fearth.service.TutorialQueryService;
import com.blute.fearth.service.TutorialService;
import com.blute.fearth.service.criteria.TutorialCriteria;
import com.blute.fearth.service.dto.TutorialDTO;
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
 * REST controller for managing {@link com.blute.fearth.domain.Tutorial}.
 */
@RestController
@RequestMapping("/api")
public class TutorialResource {

    private final Logger log = LoggerFactory.getLogger(TutorialResource.class);

    private static final String ENTITY_NAME = "tutorial";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final TutorialService tutorialService;

    private final TutorialRepository tutorialRepository;

    private final TutorialQueryService tutorialQueryService;

    public TutorialResource(
        TutorialService tutorialService,
        TutorialRepository tutorialRepository,
        TutorialQueryService tutorialQueryService
    ) {
        this.tutorialService = tutorialService;
        this.tutorialRepository = tutorialRepository;
        this.tutorialQueryService = tutorialQueryService;
    }

    /**
     * {@code POST  /tutorials} : Create a new tutorial.
     *
     * @param tutorialDTO the tutorialDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new tutorialDTO, or with status {@code 400 (Bad Request)} if the tutorial has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/tutorials")
    public ResponseEntity<TutorialDTO> createTutorial(@Valid @RequestBody TutorialDTO tutorialDTO) throws URISyntaxException {
        log.debug("REST request to save Tutorial : {}", tutorialDTO);
        if (tutorialDTO.getId() != null) {
            throw new BadRequestAlertException("A new tutorial cannot already have an ID", ENTITY_NAME, "idexists");
        }
        TutorialDTO result = tutorialService.save(tutorialDTO);
        return ResponseEntity
            .created(new URI("/api/tutorials/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }
    
    

    /**
     * {@code PUT  /tutorials/:id} : Updates an existing tutorial.
     *
     * @param id the id of the tutorialDTO to save.
     * @param tutorialDTO the tutorialDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated tutorialDTO,
     * or with status {@code 400 (Bad Request)} if the tutorialDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the tutorialDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/tutorials/{id}")
    public ResponseEntity<TutorialDTO> updateTutorial(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody TutorialDTO tutorialDTO
    ) throws URISyntaxException {
        log.debug("REST request to update Tutorial : {}, {}", id, tutorialDTO);
        if (tutorialDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tutorialDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!tutorialRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        TutorialDTO result = tutorialService.save(tutorialDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, tutorialDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /tutorials/:id} : Partial updates given fields of an existing tutorial, field will ignore if it is null
     *
     * @param id the id of the tutorialDTO to save.
     * @param tutorialDTO the tutorialDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated tutorialDTO,
     * or with status {@code 400 (Bad Request)} if the tutorialDTO is not valid,
     * or with status {@code 404 (Not Found)} if the tutorialDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the tutorialDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/tutorials/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TutorialDTO> partialUpdateTutorial(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody TutorialDTO tutorialDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update Tutorial partially : {}, {}", id, tutorialDTO);
        if (tutorialDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tutorialDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!tutorialRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TutorialDTO> result = tutorialService.partialUpdate(tutorialDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, tutorialDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /tutorials} : get all the tutorials.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of tutorials in body.
     */
    @GetMapping("/tutorials")
    public ResponseEntity<List<TutorialDTO>> getAllTutorials(
    		@org.springdoc.api.annotations.ParameterObject TutorialCriteria criteria,
        @org.springdoc.api.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get Tutorials by criteria: {}", criteria);
        Page<TutorialDTO> page = tutorialQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }
    
    
    @GetMapping("/tutorials/dropdown")
    public ResponseEntity<List<TutorialDTO>> getallactive(TutorialCriteria criteria,Pageable pageable){
    	log.debug("Request to get all tutorials {}",criteria);
    	Page<TutorialDTO> page =tutorialQueryService.findActive(criteria,pageable);
    	HttpHeaders headers= PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
    	return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /tutorials/count} : count all the tutorials.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/tutorials/count")
    public ResponseEntity<Long> countTutorials(@org.springdoc.api.annotations.ParameterObject TutorialCriteria criteria) {
        log.debug("REST request to count Tutorials by criteria: {}", criteria);
        return ResponseEntity.ok().body(tutorialQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /tutorials/:id} : get the "id" tutorial.
     *
     * @param id the id of the tutorialDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the tutorialDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/tutorials/{id}")
    public ResponseEntity<TutorialDTO> getTutorial(@PathVariable Long id) {
        log.debug("REST request to get Tutorial : {}", id);
        Optional<TutorialDTO> tutorialDTO = tutorialService.findOne(id);
        return ResponseUtil.wrapOrNotFound(tutorialDTO);
    }

    /**
     * {@code DELETE  /tutorials/:id} : delete the "id" tutorial.
     *
     * @param id the id of the tutorialDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/tutorials/{id}")
    public ResponseEntity<Void> deleteTutorial(@PathVariable Long id) {
        log.debug("REST request to delete Tutorial : {}", id);
        tutorialService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
    
    @GetMapping("/tutorials/list")
   	public ResponseEntity<List<TutorialDTO>> getAlltutorial(@org.springdoc.api.annotations.ParameterObject TutorialCriteria criteria) {
   		log.debug("REST request to get user Tutorials by criteria: {}", criteria);
   		List<TutorialDTO> list = tutorialQueryService.findByCriteria(criteria);
   		return new ResponseEntity<List<TutorialDTO>>(list, HttpStatus.OK);
   	}

}
