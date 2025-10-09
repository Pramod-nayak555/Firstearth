package com.blute.fearth.service;

import com.blute.fearth.domain.*; // for static metamodels
import com.blute.fearth.domain.enumeration.Status;
import com.blute.fearth.repository.FeedbackRepository;
import com.blute.fearth.service.criteria.FeedbackCriteria;
import com.blute.fearth.service.criteria.FeedbackCriteria.StatusFilter;
import com.blute.fearth.service.dto.FeedbackDTO;
import com.blute.fearth.service.mapper.FeedbackMapper;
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
 * Service for executing complex queries for {@link Feedback} entities in the database.
 * The main input is a {@link FeedbackCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link FeedbackDTO} or a {@link Page} of {@link FeedbackDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class FeedbackQueryService extends QueryService<Feedback> {

    private final Logger log = LoggerFactory.getLogger(FeedbackQueryService.class);

    private final FeedbackRepository feedbackRepository;

    private final FeedbackMapper feedbackMapper;

    public FeedbackQueryService(FeedbackRepository feedbackRepository, FeedbackMapper feedbackMapper) {
        this.feedbackRepository = feedbackRepository;
        this.feedbackMapper = feedbackMapper;
    }

    /**
     * Return a {@link List} of {@link FeedbackDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<FeedbackDTO> findByCriteria(FeedbackCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<Feedback> specification = createSpecification(criteria);
        return feedbackMapper.toDto(feedbackRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link FeedbackDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<FeedbackDTO> findByCriteria(FeedbackCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Feedback> specification = createSpecification(criteria);
        return feedbackRepository.findAll(specification, page).map(feedbackMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(FeedbackCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<Feedback> specification = createSpecification(criteria);
        return feedbackRepository.count(specification);
    }

    /**
     * Function to convert {@link FeedbackCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Feedback> createSpecification(FeedbackCriteria criteria) {
        Specification<Feedback> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.or(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getId(), Feedback_.id));
            }
            if (criteria.getRemarks() != null) {
                specification = specification.or(buildStringSpecification(criteria.getRemarks(), Feedback_.remarks));
            }
            if (criteria.getStatus() != null) {
                specification = specification.or(buildSpecification(criteria.getStatus(), Feedback_.status));
            }
            if (criteria.getCategoryId() != null) {
                specification =
                    specification.or(
                        buildSpecification(
                            criteria.getCategoryId(),
                            root -> root.join(Feedback_.category, JoinType.LEFT).get(CategoryRef_.id)
                        )
                    );
            }
            if (criteria.getSectionId() != null) {
                specification =
                    specification.or(
                        buildSpecification(criteria.getSectionId(), root -> root.join(Feedback_.section, JoinType.LEFT).get(Section_.id))
                    );
            }
            if (criteria.getMediagrpId() != null) {
                specification =
                    specification.or(
                        buildSpecification(criteria.getMediagrpId(), root -> root.join(Feedback_.mediagrp, JoinType.LEFT).get(MediaGrp_.id))
                    );
            }
            if (criteria.getUserId() != null) {
                specification =
                    specification.or(
                        buildSpecification(criteria.getUserId(), root -> root.join(Feedback_.user, JoinType.LEFT).get(User_.id))
                    );
            }
            if (criteria.getCreatedDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getCreatedDate(), MediaGrp_.createdDate));
            }
            if (criteria.getCreatedBy() != null) {
                specification = specification.and(buildSpecification(criteria.getCreatedBy(), MediaGrp_.createdBy));
            }

        }
        return specification;
    }

	public Page<FeedbackDTO> findActive(FeedbackCriteria criteria, Pageable pageable) {
		log.debug("find by status{}",criteria);
		StatusFilter stat=new StatusFilter();
		criteria.setStatus((StatusFilter)stat.setEquals(Status.Active));
		final Specification<Feedback> spec2= createSpecification(criteria);
		return feedbackRepository.findAll(spec2,pageable).map(feedbackMapper::toDto);
	}
}
