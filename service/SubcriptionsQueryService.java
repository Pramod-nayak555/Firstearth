package com.blute.fearth.service;

import com.blute.fearth.domain.*; // for static metamodels
import com.blute.fearth.domain.enumeration.Status;
import com.blute.fearth.repository.SubcriptionsRepository;
import com.blute.fearth.service.criteria.SubcriptionsCriteria;
import com.blute.fearth.service.criteria.SubcriptionsCriteria.StatusFilter;
import com.blute.fearth.service.dto.SubcriptionsDTO;
import com.blute.fearth.service.mapper.SubcriptionsMapper;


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
 * Service for executing complex queries for {@link Subcriptions} entities in the database.
 * The main input is a {@link SubcriptionsCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link SubcriptionsDTO} or a {@link Page} of {@link SubcriptionsDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class SubcriptionsQueryService extends QueryService<Subcriptions> {

    private final Logger log = LoggerFactory.getLogger(SubcriptionsQueryService.class);

    private final SubcriptionsRepository subcriptionsRepository;

    private final SubcriptionsMapper subcriptionsMapper;

    public SubcriptionsQueryService(SubcriptionsRepository subcriptionsRepository, SubcriptionsMapper subcriptionsMapper) {
        this.subcriptionsRepository = subcriptionsRepository;
        this.subcriptionsMapper = subcriptionsMapper;
    }

    /**
     * Return a {@link List} of {@link SubcriptionsDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<SubcriptionsDTO> findByCriteria(SubcriptionsCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<Subcriptions> specification = createSpecification(criteria);
        return subcriptionsMapper.toDto(subcriptionsRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link SubcriptionsDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<SubcriptionsDTO> findByCriteria(SubcriptionsCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Subcriptions> specification = createSpecification(criteria);
        return subcriptionsRepository.findAll(specification, page).map(subcriptionsMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(SubcriptionsCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<Subcriptions> specification = createSpecification(criteria);
        return subcriptionsRepository.count(specification);
    }

    /**
     * Function to convert {@link SubcriptionsCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Subcriptions> createSpecification(SubcriptionsCriteria criteria) {
        Specification<Subcriptions> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.or(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getId(), Subcriptions_.id));
            }
            if (criteria.getSubsname() != null) {
                specification = specification.or(buildStringSpecification(criteria.getSubsname(), Subcriptions_.subsname));
            }
            if (criteria.getSubsdesc() != null) {
                specification = specification.or(buildStringSpecification(criteria.getSubsdesc(), Subcriptions_.subsdesc));
            }
            if (criteria.getSubsprice() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getSubsprice(), Subcriptions_.subsprice));
            }
            if (criteria.getSubsperiod() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getSubsperiod(), Subcriptions_.subsperiod));
            }
            if (criteria.getOffer() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getOffer(), Subcriptions_.offer));
            }
            if (criteria.getOfferstart() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getOfferstart(), Subcriptions_.offerstart));
            }
            if (criteria.getOfferend() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getOfferend(), Subcriptions_.offerend));
            }
            if (criteria.getStatus() != null) {
                specification = specification.or(buildSpecification(criteria.getStatus(), Subcriptions_.status));
            }
            
            if (criteria.getCreatedDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getCreatedDate(), Subcriptions_.createdDate));
            }
            if (criteria.getCreatedBy() != null) {
                specification = specification.and(buildSpecification(criteria.getCreatedBy(), Subcriptions_.createdBy));
            }

        }
        return specification;
    }

	public Page<SubcriptionsDTO> findActive(SubcriptionsCriteria criteria, Pageable pageable) {
		log.debug("find by status{}",criteria);
		StatusFilter stat=new StatusFilter();
		criteria.setStatus((StatusFilter)stat.setEquals(Status.Active));
		final Specification<Subcriptions> spec2= createSpecification(criteria);
		return subcriptionsRepository.findAll(spec2,pageable).map(subcriptionsMapper::toDto);
	}
}
