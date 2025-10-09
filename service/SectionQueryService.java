package com.blute.fearth.service;

import com.blute.fearth.domain.*; // for static metamodels
import com.blute.fearth.domain.enumeration.Status;
import com.blute.fearth.repository.SectionRepository;
import com.blute.fearth.service.criteria.SectionCriteria;
import com.blute.fearth.service.criteria.SectionCriteria.StatusFilter;
import com.blute.fearth.service.dto.SectionDTO;
import com.blute.fearth.service.mapper.SectionMapper;
import java.util.List;
import javax.persistence.criteria.JoinType;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link Section} entities in the
 * database. The main input is a {@link SectionCriteria} which gets converted to
 * {@link Specification}, in a way that all the filters must apply. It returns a
 * {@link List} of {@link SectionDTO} or a {@link Page} of {@link SectionDTO}
 * which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class SectionQueryService extends QueryService<Section> {

	private final Logger log = LoggerFactory.getLogger(SectionQueryService.class);

	private final SectionRepository sectionRepository;

	private final SectionMapper sectionMapper;

	public SectionQueryService(SectionRepository sectionRepository, SectionMapper sectionMapper) {
		this.sectionRepository = sectionRepository;
		this.sectionMapper = sectionMapper;
	}

	/**
	 * Return a {@link List} of {@link SectionDTO} which matches the criteria from
	 * the database.
	 * 
	 * @param criteria The object which holds all the filters, which the entities
	 *                 should match.
	 * @return the matching entities.
	 */
	@Transactional(readOnly = true)
	public List<SectionDTO> findByCriteria(SectionCriteria criteria) {
		log.debug("find by criteria : {}", criteria);
		final Specification<Section> specification = createSpecification(criteria);
		return sectionMapper.toDto(sectionRepository.findAll(specification));
	}

	/**
	 * Return a {@link Page} of {@link SectionDTO} which matches the criteria from
	 * the database.
	 * 
	 * @param criteria The object which holds all the filters, which the entities
	 *                 should match.
	 * @param page     The page, which should be returned.
	 * @return the matching entities.
	 */
	@Transactional(readOnly = true)
	public Page<SectionDTO> findByCriteria(SectionCriteria criteria, Pageable page) {
		log.debug("find by criteria : {}, page: {}", criteria, page);
		final Specification<Section> specification = createSpecification(criteria);
		return sectionRepository.findAll(specification, page).map(sectionMapper::toDto);
	}

	/**
	 * Return the number of matching entities in the database.
	 * 
	 * @param criteria The object which holds all the filters, which the entities
	 *                 should match.
	 * @return the number of matching entities.
	 */
	@Transactional(readOnly = true)
	public long countByCriteria(SectionCriteria criteria) {
		log.debug("count by criteria : {}", criteria);
		final Specification<Section> specification = createSpecification(criteria);
		return sectionRepository.count(specification);
	}

	/**
	 * Function to convert {@link SectionCriteria} to a {@link Specification}
	 * 
	 * @param criteria The object which holds all the filters, which the entities
	 *                 should match.
	 * @return the matching {@link Specification} of the entity.
	 */
	protected Specification<Section> createSpecification(SectionCriteria criteria) {
		Specification<Section> specification = Specification.where(null);
		if (criteria != null) {
			// This has to be called first, because the distinct method returns null
			if (criteria.getDistinct() != null) {
				specification = specification.or(distinct(criteria.getDistinct()));
			}
			if (criteria.getId() != null) {
				specification = specification.or(buildRangeSpecification(criteria.getId(), Section_.id));
			}
			if (criteria.getSname() != null) {
				specification = specification.or(buildStringSpecification(criteria.getSname(), Section_.sname));
			}
			if (criteria.getSdesc() != null) {
				specification = specification.or(buildStringSpecification(criteria.getSdesc(), Section_.sdesc));
			}
			if (criteria.getSorder() != null) {
				specification = specification.or(buildRangeSpecification(criteria.getSorder(), Section_.sorder));
			}
			if (criteria.getSduration() != null) {
				specification = specification.or(buildRangeSpecification(criteria.getSduration(), Section_.sduration));
			}
			if (criteria.getSinterval() != null) {
				specification = specification.or(buildRangeSpecification(criteria.getSinterval(), Section_.sinterval));
			}
			if (criteria.getStatus() != null) {
				specification = specification.or(buildSpecification(criteria.getStatus(), Section_.status));
			}
			if (criteria.getCreatedDate() != null) {
				specification = specification
						.and(buildRangeSpecification(criteria.getCreatedDate(), CategoryRef_.createdDate));
			}
			if (criteria.getCreatedBy() != null) {
				specification = specification.and(buildSpecification(criteria.getCreatedBy(), CategoryRef_.createdBy));
			}

			if (criteria.getTutorialId() != null) {
				specification = specification.and(buildSpecification(criteria.getTutorialId(),
						root -> root.join(Section_.tutorial, JoinType.LEFT).get(Tutorial_.id))

				);
				if (criteria.getCreatedDate() != null) {
					specification = specification
							.and(buildRangeSpecification(criteria.getCreatedDate(), Section_.createdDate));
				}
				if (criteria.getCreatedBy() != null) {
					specification = specification.and(buildSpecification(criteria.getCreatedBy(), Section_.createdBy));
				}
			}
		}
		return specification;
	}
	 

	public Page<SectionDTO> findactive(SectionCriteria criteria,Pageable page) {
		log.debug("find by criteria : {}, page: {}", criteria);
		StatusFilter stat=new  StatusFilter();
		criteria.setStatus((StatusFilter)stat.setEquals(Status.Active));
		final Specification<Section> spec2 = createSpecification(criteria);
		return sectionRepository.findAll(spec2,page).map(sectionMapper::toDto);
		
	}

}
