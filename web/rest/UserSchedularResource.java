package com.blute.fearth.web.rest;

import com.blute.fearth.repository.UserSchedularRepository;
import com.blute.fearth.service.UserSchedularQueryService;
import com.blute.fearth.service.UserSchedularService;
import com.blute.fearth.service.criteria.UserSchedularCriteria;
import com.blute.fearth.service.dto.UserSchedularDTO;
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
 * REST controller for managing {@link com.blute.fearth.domain.UserSchedular}.
 */
@RestController
@RequestMapping("/api")
public class UserSchedularResource {

    private final Logger log = LoggerFactory.getLogger(UserSchedularResource.class);

    private static final String ENTITY_NAME = "userSchedular";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final UserSchedularService userSchedularService;

    private final UserSchedularRepository userSchedularRepository;

    private final UserSchedularQueryService userSchedularQueryService;

    public UserSchedularResource(
        UserSchedularService userSchedularService,
        UserSchedularRepository userSchedularRepository,
        UserSchedularQueryService userSchedularQueryService
    ) {
        this.userSchedularService = userSchedularService;
        this.userSchedularRepository = userSchedularRepository;
        this.userSchedularQueryService = userSchedularQueryService;
    }

    /**
     * {@code POST  /user-schedulars} : Create a new userSchedular.
     *
     * @param userSchedularDTO the userSchedularDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new userSchedularDTO, or with status {@code 400 (Bad Request)} if the userSchedular has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/user-schedulars")
    public ResponseEntity<UserSchedularDTO> createUserSchedular(@RequestBody UserSchedularDTO userSchedularDTO) throws URISyntaxException {
        log.debug("REST request to save UserSchedular : {}", userSchedularDTO);
        if (userSchedularDTO.getId() != null) {
            throw new BadRequestAlertException("A new userSchedular cannot already have an ID", ENTITY_NAME, "idexists");
        }
        UserSchedularDTO result = userSchedularService.save(userSchedularDTO);
        return ResponseEntity
            .created(new URI("/api/user-schedulars/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /user-schedulars/:id} : Updates an existing userSchedular.
     *
     * @param id the id of the userSchedularDTO to save.
     * @param userSchedularDTO the userSchedularDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated userSchedularDTO,
     * or with status {@code 400 (Bad Request)} if the userSchedularDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the userSchedularDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/user-schedulars/{id}")
    public ResponseEntity<UserSchedularDTO> updateUserSchedular(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody UserSchedularDTO userSchedularDTO
    ) throws URISyntaxException {
        log.debug("REST request to update UserSchedular : {}, {}", id, userSchedularDTO);
        if (userSchedularDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, userSchedularDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!userSchedularRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        UserSchedularDTO result = userSchedularService.save(userSchedularDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, userSchedularDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /user-schedulars/:id} : Partial updates given fields of an existing userSchedular, field will ignore if it is null
     *
     * @param id the id of the userSchedularDTO to save.
     * @param userSchedularDTO the userSchedularDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated userSchedularDTO,
     * or with status {@code 400 (Bad Request)} if the userSchedularDTO is not valid,
     * or with status {@code 404 (Not Found)} if the userSchedularDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the userSchedularDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/user-schedulars/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<UserSchedularDTO> partialUpdateUserSchedular(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody UserSchedularDTO userSchedularDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update UserSchedular partially : {}, {}", id, userSchedularDTO);
        if (userSchedularDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, userSchedularDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!userSchedularRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<UserSchedularDTO> result = userSchedularService.partialUpdate(userSchedularDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, userSchedularDTO.getId().toString())
        );
    }
    
   
    /**
     * {@code GET  /user-schedulars} : get all the userSchedulars.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of userSchedulars in body.
     */
    @GetMapping("/user-schedulars")
    public ResponseEntity<List<UserSchedularDTO>> getAllUserSchedulars(
    		@org.springdoc.api.annotations.ParameterObject UserSchedularCriteria criteria,
        @org.springdoc.api.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get UserSchedulars by criteria: {}", criteria);
        Page<UserSchedularDTO> page = userSchedularQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /user-schedulars/count} : count all the userSchedulars.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/user-schedulars/count")
    public ResponseEntity<Long> countUserSchedulars(@org.springdoc.api.annotations.ParameterObject UserSchedularCriteria criteria) {
        log.debug("REST request to count UserSchedulars by criteria: {}", criteria);
        return ResponseEntity.ok().body(userSchedularQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /user-schedulars/:id} : get the "id" userSchedular.
     *
     * @param id the id of the userSchedularDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the userSchedularDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/user-schedulars/{id}")
    public ResponseEntity<UserSchedularDTO> getUserSchedular(@PathVariable Long id) {
        log.debug("REST request to get UserSchedular : {}", id);
        Optional<UserSchedularDTO> userSchedularDTO = userSchedularService.findOne(id);
        return ResponseUtil.wrapOrNotFound(userSchedularDTO);
    }

    /**
     * {@code DELETE  /user-schedulars/:id} : delete the "id" userSchedular.
     *
     * @param id the id of the userSchedularDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/user-schedulars/{id}")
    public ResponseEntity<Void> deleteUserSchedular(@PathVariable Long id) {
        log.debug("REST request to delete UserSchedular : {}", id);
        userSchedularService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
    
    @GetMapping("/user-schedulars/list")
   	public ResponseEntity<List<UserSchedularDTO>> getAllUserSchedulars(@org.springdoc.api.annotations.ParameterObject UserSchedularCriteria criteria) {
   		log.debug("REST request to get user schedular by criteria: {}", criteria);
   		List<UserSchedularDTO> list =userSchedularQueryService.findByCriteria(criteria);
   		return new ResponseEntity<List<UserSchedularDTO>>(list, HttpStatus.OK);
   	}
}
