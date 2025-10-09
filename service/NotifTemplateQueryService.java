package com.blute.fearth.service;

import com.blute.fearth.domain.*; // for static metamodels
import com.blute.fearth.domain.enumeration.NotificationStatus;
import com.blute.fearth.repository.NotifTemplateRepository;
import com.blute.fearth.service.criteria.NotifTemplateCriteria;
import com.blute.fearth.service.criteria.NotifTemplateCriteria.NotificationStatusFilter;
import com.blute.fearth.service.dto.NotifTemplateDTO;
import com.blute.fearth.service.mapper.NotifTemplateMapper;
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
 * Service for executing complex queries for {@link NotifTemplate} entities in the database.
 * The main input is a {@link NotifTemplateCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link NotifTemplateDTO} or a {@link Page} of {@link NotifTemplateDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class NotifTemplateQueryService extends QueryService<NotifTemplate> {

    private final Logger log = LoggerFactory.getLogger(NotifTemplateQueryService.class);

    private final NotifTemplateRepository notifTemplateRepository;

    private final NotifTemplateMapper notifTemplateMapper;

    public NotifTemplateQueryService(NotifTemplateRepository notifTemplateRepository, NotifTemplateMapper notifTemplateMapper) {
        this.notifTemplateRepository = notifTemplateRepository;
        this.notifTemplateMapper = notifTemplateMapper;
    }

    /**
     * Return a {@link List} of {@link NotifTemplateDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<NotifTemplateDTO> findByCriteria(NotifTemplateCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<NotifTemplate> specification = createSpecification(criteria);
        return notifTemplateMapper.toDto(notifTemplateRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link NotifTemplateDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<NotifTemplateDTO> findByCriteria(NotifTemplateCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<NotifTemplate> specification = createSpecification(criteria);
        return notifTemplateRepository.findAll(specification, page).map(notifTemplateMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(NotifTemplateCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<NotifTemplate> specification = createSpecification(criteria);
        return notifTemplateRepository.count(specification);
    }

    /**
     * Function to convert {@link NotifTemplateCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<NotifTemplate> createSpecification(NotifTemplateCriteria criteria) {
        Specification<NotifTemplate> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), NotifTemplate_.id));
            }
            if (criteria.getNtitle() != null) {
                specification = specification.and(buildStringSpecification(criteria.getNtitle(), NotifTemplate_.ntitle));
            }
            if (criteria.getNdesc() != null) {
                specification = specification.and(buildStringSpecification(criteria.getNdesc(), NotifTemplate_.ndesc));
            }
            if (criteria.getNstatus() != null) {
                specification = specification.and(buildSpecification(criteria.getNstatus(), NotifTemplate_.nstatus));
            }
            if (criteria.getCreatedDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getCreatedDate(), NotifTemplate_.createdDate));
            }
            if (criteria.getCreatedBy() != null) {
                specification = specification.and(buildSpecification(criteria.getCreatedBy(), NotifTemplate_.createdBy));
            }

            if (criteria.getCategoryId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getCategoryId(),
                            root -> root.join(NotifTemplate_.category, JoinType.LEFT).get(CategoryRef_.id)
                        )
                    );
            }
        }
        return specification;
    }

	public Page<NotifTemplateDTO> findActive(NotifTemplateCriteria criteria, Pageable pageable) {
		log.debug("find by status{}",criteria);
		NotificationStatusFilter stat=new NotificationStatusFilter();
		criteria.setNstatus((NotificationStatusFilter)stat.setEquals(NotificationStatus.Noified));
		final Specification<NotifTemplate> spec2= createSpecification(criteria);
		return notifTemplateRepository.findAll(spec2,pageable).map(notifTemplateMapper::toDto);
	}
}
