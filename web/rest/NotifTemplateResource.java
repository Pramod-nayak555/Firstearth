package com.blute.fearth.web.rest;

import com.blute.fearth.repository.NotifTemplateRepository;
import com.blute.fearth.service.NotifTemplateQueryService;
import com.blute.fearth.service.NotifTemplateService;
import com.blute.fearth.service.criteria.NotifTemplateCriteria;
import com.blute.fearth.service.dto.NotifTemplateDTO;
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
 * REST controller for managing {@link com.blute.fearth.domain.NotifTemplate}.
 */
@RestController
@RequestMapping("/api")
public class NotifTemplateResource {

    private final Logger log = LoggerFactory.getLogger(NotifTemplateResource.class);

    private static final String ENTITY_NAME = "notifTemplate";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final NotifTemplateService notifTemplateService;

    private final NotifTemplateRepository notifTemplateRepository;

    private final NotifTemplateQueryService notifTemplateQueryService;

    public NotifTemplateResource(
        NotifTemplateService notifTemplateService,
        NotifTemplateRepository notifTemplateRepository,
        NotifTemplateQueryService notifTemplateQueryService
    ) {
        this.notifTemplateService = notifTemplateService;
        this.notifTemplateRepository = notifTemplateRepository;
        this.notifTemplateQueryService = notifTemplateQueryService;
    }

    /**
     * {@code POST  /notif-templates} : Create a new notifTemplate.
     *
     * @param notifTemplateDTO the notifTemplateDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new notifTemplateDTO, or with status {@code 400 (Bad Request)} if the notifTemplate has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("/notif-templates")
    public ResponseEntity<NotifTemplateDTO> createNotifTemplate(@Valid @RequestBody NotifTemplateDTO notifTemplateDTO)
        throws URISyntaxException {
        log.debug("REST request to save NotifTemplate : {}", notifTemplateDTO);
        if (notifTemplateDTO.getId() != null) {
            throw new BadRequestAlertException("A new notifTemplate cannot already have an ID", ENTITY_NAME, "idexists");
        }
        NotifTemplateDTO result = notifTemplateService.save(notifTemplateDTO);
        return ResponseEntity
            .created(new URI("/api/notif-templates/" + result.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
            .body(result);
    }

    /**
     * {@code PUT  /notif-templates/:id} : Updates an existing notifTemplate.
     *
     * @param id the id of the notifTemplateDTO to save.
     * @param notifTemplateDTO the notifTemplateDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated notifTemplateDTO,
     * or with status {@code 400 (Bad Request)} if the notifTemplateDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the notifTemplateDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/notif-templates/{id}")
    public ResponseEntity<NotifTemplateDTO> updateNotifTemplate(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody NotifTemplateDTO notifTemplateDTO
    ) throws URISyntaxException {
        log.debug("REST request to update NotifTemplate : {}, {}", id, notifTemplateDTO);
        if (notifTemplateDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, notifTemplateDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!notifTemplateRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        NotifTemplateDTO result = notifTemplateService.save(notifTemplateDTO);
        return ResponseEntity
            .ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, notifTemplateDTO.getId().toString()))
            .body(result);
    }

    /**
     * {@code PATCH  /notif-templates/:id} : Partial updates given fields of an existing notifTemplate, field will ignore if it is null
     *
     * @param id the id of the notifTemplateDTO to save.
     * @param notifTemplateDTO the notifTemplateDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated notifTemplateDTO,
     * or with status {@code 400 (Bad Request)} if the notifTemplateDTO is not valid,
     * or with status {@code 404 (Not Found)} if the notifTemplateDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the notifTemplateDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/notif-templates/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<NotifTemplateDTO> partialUpdateNotifTemplate(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody NotifTemplateDTO notifTemplateDTO
    ) throws URISyntaxException {
        log.debug("REST request to partial update NotifTemplate partially : {}, {}", id, notifTemplateDTO);
        if (notifTemplateDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, notifTemplateDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!notifTemplateRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<NotifTemplateDTO> result = notifTemplateService.partialUpdate(notifTemplateDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, notifTemplateDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /notif-templates} : get all the notifTemplates.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of notifTemplates in body.
     */
    @GetMapping("/notif-templates")
    public ResponseEntity<List<NotifTemplateDTO>> getAllNotifTemplates(
    		@org.springdoc.api.annotations.ParameterObject NotifTemplateCriteria criteria,
        @org.springdoc.api.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get NotifTemplates by criteria: {}", criteria);
        Page<NotifTemplateDTO> page = notifTemplateQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }
    @GetMapping("/notif-templates/dropdown")
    public ResponseEntity<List<NotifTemplateDTO>> getallactive(NotifTemplateCriteria criteria,Pageable pageable){
    	log.debug("Request to get all tutorials {}",criteria);
    	Page<NotifTemplateDTO> page =notifTemplateQueryService.findActive(criteria,pageable);
    	HttpHeaders headers= PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
    	return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /notif-templates/count} : count all the notifTemplates.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/notif-templates/count")
    public ResponseEntity<Long> countNotifTemplates(@org.springdoc.api.annotations.ParameterObject NotifTemplateCriteria criteria) {
        log.debug("REST request to count NotifTemplates by criteria: {}", criteria);
        return ResponseEntity.ok().body(notifTemplateQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /notif-templates/:id} : get the "id" notifTemplate.
     *
     * @param id the id of the notifTemplateDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the notifTemplateDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/notif-templates/{id}")
    public ResponseEntity<NotifTemplateDTO> getNotifTemplate(@PathVariable Long id) {
        log.debug("REST request to get NotifTemplate : {}", id);
        Optional<NotifTemplateDTO> notifTemplateDTO = notifTemplateService.findOne(id);
        return ResponseUtil.wrapOrNotFound(notifTemplateDTO);
    }
    
    /**
     * {@code GET  /c} : count all the notification.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @RequestMapping("/notif-templates/list")
    public ResponseEntity<List<NotifTemplateDTO>>getAllNotification(@org.springdoc.api.annotations.ParameterObject NotifTemplateCriteria criteria){
    	log.debug("[<REST request to get notification group by criteria:{}>]", criteria);
    	List<NotifTemplateDTO> list = notifTemplateQueryService.findByCriteria(criteria);
    	return new ResponseEntity<List<NotifTemplateDTO>>(list, HttpStatus.OK);
    }
    

    /**
     * {@code DELETE  /notif-templates/:id} : delete the "id" notifTemplate.
     *
     * @param id the id of the notifTemplateDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/notif-templates/{id}")
    public ResponseEntity<Void> deleteNotifTemplate(@PathVariable Long id) {
        log.debug("REST request to delete NotifTemplate : {}", id);
        notifTemplateService.delete(id);
        return ResponseEntity
            .noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
