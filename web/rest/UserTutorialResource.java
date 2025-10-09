package com.blute.fearth.web.rest;

import com.blute.fearth.repository.UserTutorialRepository;
import com.blute.fearth.service.UserTutorialQueryService;
import com.blute.fearth.service.UserTutorialService;
import com.blute.fearth.service.criteria.UserSubscriptionCriteria;
import com.blute.fearth.service.criteria.UserTutorialCriteria;
import com.blute.fearth.service.dto.UserSubscriptionDTO;
import com.blute.fearth.service.dto.UserTutorialDTO;
import com.blute.fearth.web.rest.errors.BadRequestAlertException;


import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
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
 * REST controller for managing {@link com.blute.fearth.domain.UserTutorial}.
 */
@RestController
@RequestMapping("/api")
public class UserTutorialResource {

    private final Logger log = LoggerFactory.getLogger(UserTutorialResource.class);

    private static final String ENTITY_NAME = "userTutorial";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final UserTutorialService userTutorialService;

    private final UserTutorialRepository userTutorialRepository;

    private final UserTutorialQueryService userTutorialQueryService;

    public UserTutorialResource(
        UserTutorialService userTutorialService,
        UserTutorialRepository userTutorialRepository,
        UserTutorialQueryService userTutorialQueryService
    ) {
        this.userTutorialService = userTutorialService;
        this.userTutorialRepository = userTutorialRepository;
        this.userTutorialQueryService = userTutorialQueryService;
    }

    /**
     * {@code POST  /user-tutorials} : Create a new userTutorial.
     *
     * @param userTutorialDTO the userTutorialDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new userTutorialDTO, or with status {@code 400 (Bad Request)} if the userTutorial has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/user-tutorials")
    public ResponseEntity<UserTutorialDTO> createUserTutorial(@RequestBody UserTutorialDTO userTutorialDTO) throws URISyntaxException {
        log.debug("REST request to save UserTutorial : {}", userTutorialDTO);
        if (userTutorialDTO.getId() != null) {
            throw new BadRequestAlertException("A new userTutorial cannot already have an ID", ENTITY_NAME, "idexists");
        }
        UserTutorialDTO result = userTutorialService.save(userTutorialDTO);
        return ResponseEntity
            .created(new URI("/api/user-tutorials/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }
    
    
    /**
     * {@code PUT  /user-tutorials/:id} : Updates an existing userTutorial.
     *
     * @param id the id of the userTutorialDTO to save.
     * @param userTutorialDTO the userTutorialDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated userTutorialDTO,
     * or with status {@code 400 (Bad Request)} if the userTutorialDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the userTutorialDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/user-tutorials/{id}")
    public ResponseEntity<UserTutorialDTO> updateUserTutorial(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody UserTutorialDTO userTutorialDTO
    ) throws URISyntaxException {
        log.debug("REST request to update UserTutorial : {}, {}", id, userTutorialDTO);
        if (userTutorialDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, userTutorialDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!userTutorialRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        UserTutorialDTO result = userTutorialService.save(userTutorialDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, userTutorialDTO.getId().toString()))
            .body(result);
    }
    
   

    /**
     * {@code PATCH  /user-tutorials/:id} : Partial updates given fields of an existing userTutorial, field will ignore if it is null
     *
     * @param id the id of the userTutorialDTO to save.
     * @param userTutorialDTO the userTutorialDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated userTutorialDTO,
     * or with status {@code 400 (Bad Request)} if the userTutorialDTO is not valid,
     * or with status {@code 404 (Not Found)} if the userTutorialDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the userTutorialDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/user-tutorials/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<UserTutorialDTO> partialUpdateUserTutorial(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody UserTutorialDTO userTutorialDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update UserTutorial partially : {}, {}", id, userTutorialDTO);
        if (userTutorialDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, userTutorialDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!userTutorialRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<UserTutorialDTO> result = userTutorialService.partialUpdate(userTutorialDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, userTutorialDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /user-tutorials} : get all the userTutorials.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of userTutorials in body.
     */
    @GetMapping("/user-tutorials")
    public ResponseEntity<List<UserTutorialDTO>> getAllUserTutorials(
    		@org.springdoc.api.annotations.ParameterObject UserTutorialCriteria criteria,
        @org.springdoc.api.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get UserTutorials by criteria: {}", criteria);
        Page<UserTutorialDTO> page = userTutorialQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /user-tutorials/count} : count all the userTutorials.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/user-tutorials/count")
    public ResponseEntity<Long> countUserTutorials(@org.springdoc.api.annotations.ParameterObject UserTutorialCriteria criteria) {
        log.debug("REST request to count UserTutorials by criteria: {}", criteria);
        return ResponseEntity.ok().body(userTutorialQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /user-tutorials/:id} : get the "id" userTutorial.
     *
     * @param id the id of the userTutorialDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the userTutorialDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/user-tutorials/{id}")
    public ResponseEntity<UserTutorialDTO> getUserTutorial(@PathVariable Long id) {
        log.debug("REST request to get UserTutorial : {}", id);
        Optional<UserTutorialDTO> userTutorialDTO = userTutorialService.findOne(id);
        return ResponseUtil.wrapOrNotFound(userTutorialDTO);
    }

    /**
     * {@code DELETE  /user-tutorials/:id} : delete the "id" userTutorial.
     *
     * @param id the id of the userTutorialDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/user-tutorials/{id}")
    public ResponseEntity<Void> deleteUserTutorial(@PathVariable Long id) {
        log.debug("REST request to delete UserTutorial : {}", id);
        userTutorialService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
    
    @GetMapping("/user-tutorials/list")
   	public ResponseEntity<List<UserTutorialDTO>> getAllUserTutorial(@org.springdoc.api.annotations.ParameterObject UserTutorialCriteria criteria) {
   		log.debug("REST request to get user tutorial by criteria: {}", criteria);
   		List<UserTutorialDTO> list =userTutorialQueryService.findByCriteria(criteria);
   		return new ResponseEntity<List<UserTutorialDTO>>(list, HttpStatus.OK);
   	}
 
}
