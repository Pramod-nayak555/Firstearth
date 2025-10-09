package com.blute.fearth.service;

import com.blute.fearth.domain.*; // for static metamodels
import com.blute.fearth.domain.enumeration.DispatchStatus;
import com.blute.fearth.repository.DispatchRepository;
import com.blute.fearth.service.criteria.DispatchCriteria;
import com.blute.fearth.service.criteria.DispatchCriteria.DispatchStatusFilter;
import com.blute.fearth.service.dto.DispatchDTO;
import com.blute.fearth.service.mapper.DispatchMapper;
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
 * Service for executing complex queries for {@link Dispatch} entities in the database.
 * The main input is a {@link DispatchCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link DispatchDTO} or a {@link Page} of {@link DispatchDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class DispatchQueryService extends QueryService<Dispatch> {

    private final Logger log = LoggerFactory.getLogger(DispatchQueryService.class);

    private final DispatchRepository dispatchRepository;

    private final DispatchMapper dispatchMapper;

    public DispatchQueryService(DispatchRepository dispatchRepository, DispatchMapper dispatchMapper) {
        this.dispatchRepository = dispatchRepository;
        this.dispatchMapper = dispatchMapper;
    }

    /**
     * Return a {@link List} of {@link DispatchDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<DispatchDTO> findByCriteria(DispatchCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<Dispatch> specification = createSpecification(criteria);
        return dispatchMapper.toDto(dispatchRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link DispatchDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<DispatchDTO> findByCriteria(DispatchCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Dispatch> specification = createSpecification(criteria);
        return dispatchRepository.findAll(specification, page).map(dispatchMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(DispatchCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<Dispatch> specification = createSpecification(criteria);
        return dispatchRepository.count(specification);
    }

    /**
     * Function to convert {@link DispatchCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Dispatch> createSpecification(DispatchCriteria criteria) {
        Specification<Dispatch> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.or(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getId(), Dispatch_.id));
            }
            if (criteria.getAmount() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getAmount(), Dispatch_.amount));
            }
            if (criteria.getRemarks() != null) {
                specification = specification.or(buildStringSpecification(criteria.getRemarks(), Dispatch_.remarks));
            }
            if (criteria.getDispatchdate() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getDispatchdate(), Dispatch_.dispatchdate));
            }
            if (criteria.getDispatched() != null) {
                specification = specification.or(buildStringSpecification(criteria.getDispatched(), Dispatch_.dispatched));
            }
            if (criteria.getStatus() != null) {
                specification = specification.or(buildSpecification(criteria.getStatus(), Dispatch_.status));
            }
            if (criteria.getUserId() != null) {
                specification =
                    specification.or(
                        buildSpecification(criteria.getUserId(), root -> root.join(Dispatch_.user, JoinType.LEFT).get(User_.id))
                    );
            }
            if (criteria.getPropertyId() != null) {
                specification =
                    specification.or(
                        buildSpecification(criteria.getPropertyId(), root -> root.join(Dispatch_.property, JoinType.LEFT).get(Property_.id))
                    );
            }
            if (criteria.getCreatedDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getCreatedDate(), Dispatch_.createdDate));
            }
            if (criteria.getCreatedBy() != null) {
                specification = specification.and(buildSpecification(criteria.getCreatedBy(), Dispatch_.createdBy));
            }

        }
        return specification;
    }

	public Page<DispatchDTO> findActive(DispatchCriteria criteria, Pageable pageable) {
		log.debug("find by status{}",criteria);
		DispatchStatusFilter stat=new DispatchStatusFilter();
		criteria.setStatus((DispatchStatusFilter)stat.setEquals(DispatchStatus.Delivered));
		final Specification<Dispatch> spec2= createSpecification(criteria);
		return dispatchRepository.findAll(spec2,pageable).map(dispatchMapper::toDto);
	}
}
