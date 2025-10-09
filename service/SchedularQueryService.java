package com.blute.fearth.service;

import com.blute.fearth.domain.*; // for static metamodels
import com.blute.fearth.domain.enumeration.Status;
import com.blute.fearth.repository.SchedularRepository;
import com.blute.fearth.service.criteria.SchedularCriteria;
import com.blute.fearth.service.criteria.SchedularCriteria.StatusFilter;
import com.blute.fearth.service.dto.SchedularDTO;
import com.blute.fearth.service.mapper.SchedularMapper;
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
 * Service for executing complex queries for {@link Schedular} entities in the database.
 * The main input is a {@link SchedularCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link SchedularDTO} or a {@link Page} of {@link SchedularDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class SchedularQueryService extends QueryService<Schedular> {

    private final Logger log = LoggerFactory.getLogger(SchedularQueryService.class);

    private final SchedularRepository schedularRepository;

    private final SchedularMapper schedularMapper;

    public SchedularQueryService(SchedularRepository schedularRepository, SchedularMapper schedularMapper) {
        this.schedularRepository = schedularRepository;
        this.schedularMapper = schedularMapper;
    }

    /**
     * Return a {@link List} of {@link SchedularDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<SchedularDTO> findByCriteria(SchedularCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<Schedular> specification = createSpecification(criteria);
        return schedularMapper.toDto(schedularRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link SchedularDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<SchedularDTO> findByCriteria(SchedularCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Schedular> specification = createSpecification(criteria);
        return schedularRepository.findAll(specification, page).map(schedularMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(SchedularCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<Schedular> specification = createSpecification(criteria);
        return schedularRepository.count(specification);
    }

    /**
     * Function to convert {@link SchedularCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Schedular> createSpecification(SchedularCriteria criteria) {
        Specification<Schedular> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), Schedular_.id));
            }
            if (criteria.getJobname() != null) {
                specification = specification.and(buildStringSpecification(criteria.getJobname(), Schedular_.jobname));
            }
            if (criteria.getRefid() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getRefid(), Schedular_.refid));
            }
            if (criteria.getTriggertime() != null) {
                specification = specification.and(buildStringSpecification(criteria.getTriggertime(), Schedular_.triggertime));
            }
            if (criteria.getTriggerinterval() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getTriggerinterval(), Schedular_.triggerinterval));
            }
            if (criteria.getStatus() != null) {
                specification = specification.and(buildSpecification(criteria.getStatus(), Schedular_.status));
            }
            if (criteria.getCreatedDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getCreatedDate(), Schedular_.createdDate));
            }
            if (criteria.getCreatedBy() != null) {
                specification = specification.and(buildSpecification(criteria.getCreatedBy(), Schedular_.createdBy));
            }
            if (criteria.getCategoryId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getCategoryId(),
                            root -> root.join(Schedular_.category, JoinType.LEFT).get(CategoryRef_.id)
                        )
                    );
            }
            if (criteria.getTriggertypeId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getTriggertypeId(),
                            root -> root.join(Schedular_.triggertype, JoinType.LEFT).get(CategoryRef_.id)
                        )
                    );
            }
        }
        return specification;
    }

	public Page<SchedularDTO> findActive(SchedularCriteria criteria, Pageable pageable) {
		log.debug("find by status{}",criteria);
		StatusFilter stat=new StatusFilter();
		criteria.setStatus((StatusFilter)stat.setEquals(Status.Active));
		final Specification<Schedular> spec2= createSpecification(criteria);
		return schedularRepository.findAll(spec2,pageable).map(schedularMapper::toDto);
	}
}
