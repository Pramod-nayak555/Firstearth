package com.blute.fearth.web.rest;

HEAD
import com.blute.fearth.repository.MerchandizeRepository;
import com.blute.fearth.service.MerchandizeQueryService;
import com.blute.fearth.service.MerchandizeService;
import com.blute.fearth.service.criteria.MerchandizeCriteria;
import com.blute.fearth.service.dto.MerchandizeDTO;
import com.blute.fearth.web.rest.errors.BadRequestAlertException;
83d24a0d (status filters in entities)
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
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

import com.blute.fearth.repository.MediaGrpRepository;
import com.blute.fearth.repository.MediaRepository;
import com.blute.fearth.repository.MerchandizeRepository;
import com.blute.fearth.service.MediaService;
import com.blute.fearth.service.MerchandizeQueryService;
import com.blute.fearth.service.MerchandizeService;
import com.blute.fearth.service.criteria.MerchandizeCriteria;
import com.blute.fearth.service.dto.MediaDTO;
import com.blute.fearth.service.dto.MerchandizeDTO;
import com.blute.fearth.service.dto.MerchandizeMediaDTO;
import com.blute.fearth.web.rest.errors.BadRequestAlertException;

import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.blute.fearth.domain.Merchandize}.
 */
@RestController
@RequestMapping("/api")
public class MerchandizeResource {

	private final Logger log = LoggerFactory.getLogger(MerchandizeResource.class);

	private static final String ENTITY_NAME = "merchandize";

	@Value("${jhipster.clientApp.name}")
	private String applicationName;

	private final MerchandizeService merchandizeService;

	private final MerchandizeRepository merchandizeRepository;

	private final MerchandizeQueryService merchandizeQueryService;

	@Autowired
	private MediaGrpRepository mediaGrpRepository;

	@Autowired
	private MediaService mediaService;

	@Autowired
	private MediaRepository mediaRepository;

	public MerchandizeResource(MerchandizeService merchandizeService, MerchandizeRepository merchandizeRepository,
			MerchandizeQueryService merchandizeQueryService) {
		this.merchandizeService = merchandizeService;
		this.merchandizeRepository = merchandizeRepository;
		this.merchandizeQueryService = merchandizeQueryService;

	}

	/**
	 * {@code POST  /merchandizes} : Create a new merchandize.
	 *
	 * @param merchandizeDTO the merchandizeDTO to create.
	 * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with
	 *         body the new merchandizeDTO, or with status {@code 400 (Bad Request)}
	 *         if the merchandize has already an ID.
	 * @throws URISyntaxException if the Location URI syntax is incorrect.
	 */
	@PostMapping("/merchandizes")
	public ResponseEntity<MerchandizeDTO> createMerchandize(@Valid @RequestBody MerchandizeDTO merchandizeDTO)
			throws URISyntaxException {
		log.debug("REST request to save Merchandize : {}", merchandizeDTO);
		if (merchandizeDTO.getId() != null) {
			throw new BadRequestAlertException("A new merchandize cannot already have an ID", ENTITY_NAME, "idexists");
		}
		MerchandizeDTO result = merchandizeService.save(merchandizeDTO);
		return ResponseEntity
				.created(new URI("/api/merchandizes/" + result.getId())).headers(HeaderUtil
						.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
				.body(result);
	}

	/**
	 * {@code PUT  /merchandizes/:id} : Updates an existing merchandize.
	 *
	 * @param id             the id of the merchandizeDTO to save.
	 * @param merchandizeDTO the merchandizeDTO to update.
	 * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body
	 *         the updated merchandizeDTO, or with status {@code 400 (Bad Request)}
	 *         if the merchandizeDTO is not valid, or with status
	 *         {@code 500 (Internal Server Error)} if the merchandizeDTO couldn't be
	 *         updated.
	 * @throws URISyntaxException if the Location URI syntax is incorrect.
	 */
	@PutMapping("/merchandizes/{id}")
	public ResponseEntity<MerchandizeDTO> updateMerchandize(@PathVariable(value = "id", required = false) final Long id,
			@Valid @RequestBody MerchandizeDTO merchandizeDTO) throws URISyntaxException {
		log.debug("REST request to update Merchandize : {}, {}", id, merchandizeDTO);
		if (merchandizeDTO.getId() == null) {
			throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
		}
		if (!Objects.equals(id, merchandizeDTO.getId())) {
			throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
		}

		if (!merchandizeRepository.existsById(id)) {
			throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
		}

		MerchandizeDTO result = merchandizeService.save(merchandizeDTO);
		return ResponseEntity.ok().headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME,
				merchandizeDTO.getId().toString())).body(result);
	}

<<<<<<< HEAD
	/**
	 * {@code PATCH  /merchandizes/:id} : Partial updates given fields of an
	 * existing merchandize, field will ignore if it is null
	 *
	 * @param id             the id of the merchandizeDTO to save.
	 * @param merchandizeDTO the merchandizeDTO to update.
	 * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body
	 *         the updated merchandizeDTO, or with status {@code 400 (Bad Request)}
	 *         if the merchandizeDTO is not valid, or with status
	 *         {@code 404 (Not Found)} if the merchandizeDTO is not found, or with
	 *         status {@code 500 (Internal Server Error)} if the merchandizeDTO
	 *         couldn't be updated.
	 * @throws URISyntaxException if the Location URI syntax is incorrect.
	 */
	@PatchMapping(value = "/merchandizes/{id}", consumes = { "application/json", "application/merge-patch+json" })
	public ResponseEntity<MerchandizeDTO> partialUpdateMerchandize(
			@PathVariable(value = "id", required = false) final Long id,
			@NotNull @RequestBody MerchandizeDTO merchandizeDTO) throws URISyntaxException {
		log.debug("REST request to partial update Merchandize partially : {}, {}", id, merchandizeDTO);
		if (merchandizeDTO.getId() == null) {
			throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
		}
		if (!Objects.equals(id, merchandizeDTO.getId())) {
			throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
		}
=======
    /**
     * {@code GET  /merchandizes} : get all the merchandizes.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of merchandizes in body.
     */
    @GetMapping("/merchandizes")
    public ResponseEntity<List<MerchandizeDTO>> getAllMerchandizes(
    		@org.springdoc.api.annotations.ParameterObject MerchandizeCriteria criteria,
        @org.springdoc.api.annotations.ParameterObject Pageable pageable
    ) {
        log.debug("REST request to get Merchandizes by criteria: {}", criteria);
        Page<MerchandizeDTO> page = merchandizeQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }
    
    @GetMapping("/merchandizes/dropdown")
    public ResponseEntity<List<MerchandizeDTO>> getallactive(MerchandizeCriteria criteria,Pageable pageable){
    	log.debug("Request to get all tutorials {}",criteria);
    	Page<MerchandizeDTO> page =merchandizeQueryService.findActive(criteria,pageable);
    	HttpHeaders headers= PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
    	return ResponseEntity.ok().headers(headers).body(page.getContent());
    }
>>>>>>> 83d24a0d (status filters in entities)

		if (!merchandizeRepository.existsById(id)) {
			throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
		}

		Optional<MerchandizeDTO> result = merchandizeService.partialUpdate(merchandizeDTO);

		return ResponseUtil.wrapOrNotFound(result, HeaderUtil.createEntityUpdateAlert(applicationName, true,
				ENTITY_NAME, merchandizeDTO.getId().toString()));
	}

	/**
	 * {@code GET  /merchandizes} : get all the merchandizes.
	 *
	 * @param pageable the pagination information.
	 * @param criteria the criteria which the requested entities should match.
	 * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list
	 *         of merchandizes in body.
	 */
	@GetMapping("/merchandizes")
	public ResponseEntity<List<MerchandizeDTO>> getAllMerchandizes(
			@org.springdoc.api.annotations.ParameterObject MerchandizeCriteria criteria,
			@org.springdoc.api.annotations.ParameterObject Pageable pageable) {
		log.debug("REST request to get Merchandizes by criteria: {}", criteria);
		Page<MerchandizeDTO> page = merchandizeQueryService.findByCriteria(criteria, pageable);
		HttpHeaders headers = PaginationUtil
				.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
		return ResponseEntity.ok().headers(headers).body(page.getContent());
	}

	/**
	 * {@code GET  /merchandizes/count} : count all the merchandizes.
	 *
	 * @param criteria the criteria which the requested entities should match.
	 * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count
	 *         in body.
	 */
	@GetMapping("/merchandizes/count")
	public ResponseEntity<Long> countMerchandizes(
			@org.springdoc.api.annotations.ParameterObject MerchandizeCriteria criteria) {
		log.debug("REST request to count Merchandizes by criteria: {}", criteria);
		return ResponseEntity.ok().body(merchandizeQueryService.countByCriteria(criteria));
	}

	/**
	 * {@code GET  /merchandizes/:id} : get the "id" merchandize.
	 *
	 * @param id the id of the merchandizeDTO to retrieve.
	 * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body
	 *         the merchandizeDTO, or with status {@code 404 (Not Found)}.
	 */
	@GetMapping("/merchandizes/{id}")
	public ResponseEntity<MerchandizeDTO> getMerchandize(@PathVariable Long id) {
		log.debug("REST request to get Merchandize : {}", id);
		Optional<MerchandizeDTO> merchandizeDTO = merchandizeService.findOne(id);
		return ResponseUtil.wrapOrNotFound(merchandizeDTO);
	}

	/**
	 * {@code GET  /merchandizes} : count all the merchandizes.
	 *
	 * @param criteria the criteria which the requested entities should match.
	 * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count
	 *         in body.
	 */
	@GetMapping("/merchandizes/list")
	public ResponseEntity<List<MerchandizeDTO>> getAllMerchandizes(
			@org.springdoc.api.annotations.ParameterObject MerchandizeCriteria criteria) {
		log.debug("[<REST request to get merchandizes group by criteria:{}>]", criteria);
		List<MerchandizeDTO> list = merchandizeQueryService.findByCriteria(criteria);
		return new ResponseEntity<List<MerchandizeDTO>>(list, HttpStatus.OK);
	}

	/**
	 * {@code DELETE  /merchandizes/:id} : delete the "id" merchandize.
	 *
	 * @param id the id of the merchandizeDTO to delete.
	 * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
	 */
	@DeleteMapping("/merchandizes/{id}")
	public ResponseEntity<Void> deleteMerchandize(@PathVariable Long id) {
		log.debug("REST request to delete Merchandize : {}", id);
		merchandizeService.delete(id);
		return ResponseEntity.noContent()
				.headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
				.build();
	}

	

//	

    @GetMapping("/merchandizes/media/{id}")
    public ResponseEntity<MediaDTO> getMerchandizebymediagrp(@PathVariable Long id) {
        log.debug("REST request to get Merchandize : {}", id);
        Optional<MediaDTO> merchandizeDTO = mediaService.findOne(id);
        return ResponseUtil.wrapOrNotFound(merchandizeDTO);
    }
    
//    @GetMapping("/merchandizes/media/findbymediagrpid")
//    public ResponseEntity<List<MerchandizeDTO>> getmediabymediagrp(@PathVariable Long id){
//    	log.debug("REST request to get Merchandize : {}", id);
//    	List<Long>merchandizeDTO = mediaRepository.findByMediaId(id);
//    	return new ResponseEntity<List<MerchandizeDTO>>(list, HttpStatus.OK);
//    }
    

    
    @GetMapping("/merchandizes/v2")
	public ResponseEntity<List<MerchandizeMediaDTO>> getAllMerchandizesWithMedia(
			@org.springdoc.api.annotations.ParameterObject MerchandizeCriteria criteria,
			@org.springdoc.api.annotations.ParameterObject Pageable pageable) {
		log.debug("REST request to get Merchandizes by criteria: {}", criteria);
		
		/**
		 * Prepare a custom DTO for merchandize
		 * Get List of media using the mediaGrp ID
		 * 
		 */
		
		List<MerchandizeMediaDTO> list = merchandizeService.getMerchandizeMedia(criteria, pageable);
		
		Page<MerchandizeMediaDTO> page = new PageImpl<MerchandizeMediaDTO>(list, pageable, list.size());
		HttpHeaders headers = PaginationUtil
				.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
		return ResponseEntity.ok().headers(headers).body(page.getContent());
	}

}
