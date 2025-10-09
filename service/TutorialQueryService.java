package com.blute.fearth.service;

import com.blute.fearth.domain.*; // for static metamodels
import com.blute.fearth.domain.enumeration.Status;
import com.blute.fearth.repository.TutorialRepository;
import com.blute.fearth.service.criteria.CategoryRefCriteria;
import com.blute.fearth.service.criteria.SectionCriteria;
import com.blute.fearth.service.criteria.TutorialCriteria;
import com.blute.fearth.service.criteria.TutorialCriteria.StatusFilter;
import com.blute.fearth.service.dto.CategoryRefDTO;
import com.blute.fearth.service.dto.TutorialDTO;
import com.blute.fearth.service.mapper.TutorialMapper;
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
 * Service for executing complex queries for {@link Tutorial} entities in the database.
 * The main input is a {@link TutorialCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link TutorialDTO} or a {@link Page} of {@link TutorialDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class TutorialQueryService extends QueryService<Tutorial> {

    private final Logger log = LoggerFactory.getLogger(TutorialQueryService.class);

    private final TutorialRepository tutorialRepository;

    private final TutorialMapper tutorialMapper;

    public TutorialQueryService(TutorialRepository tutorialRepository, TutorialMapper tutorialMapper) {
        this.tutorialRepository = tutorialRepository;
        this.tutorialMapper = tutorialMapper;
    }

    /**
     * Return a {@link List} of {@link TutorialDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<TutorialDTO> findByCriteria(TutorialCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<Tutorial> specification = createSpecification(criteria);
        return tutorialMapper.toDto(tutorialRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link TutorialDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<TutorialDTO> findByCriteria(TutorialCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Tutorial> specification = createSpecification(criteria);
        log.debug("SECTION IN QUERY {}", specification);
		  return tutorialRepository.findAll(specification, page).map(tutorialMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(TutorialCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<Tutorial> specification = createSpecification(criteria);
        return tutorialRepository.count(specification);
    }

    /**
     * Function to convert {@link TutorialCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Tutorial> createSpecification(TutorialCriteria criteria) {
        Specification<Tutorial> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.or(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getId(), Tutorial_.id));
            }
            if (criteria.getTname() != null) {
                specification = specification.or(buildStringSpecification(criteria.getTname(), Tutorial_.tname));
            }
            if (criteria.getTdesc() != null) {
                specification = specification.or(buildStringSpecification(criteria.getTdesc(), Tutorial_.tdesc));
            }
            if (criteria.getStatus() != null) {
                specification = specification.or(buildSpecification(criteria.getStatus(), Tutorial_.status));
            }
            if (criteria.getCategoryId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getCategoryId(),
                            root -> root.join(Tutorial_.category, JoinType.LEFT).get(CategoryRef_.id)
                        )
                    );
                if (criteria.getCreatedDate() != null) {
                    specification = specification.and(buildRangeSpecification(criteria.getCreatedDate(), Tutorial_.createdDate));
                }
                if (criteria.getCreatedBy() != null) {
                    specification = specification.and(buildSpecification(criteria.getCreatedBy(), Tutorial_.createdBy));
                }

            }
        }
        return specification;
    }

	public Page<TutorialDTO> findActive(TutorialCriteria criteria, Pageable pageable) {
		log.debug("find by status{}",criteria);
		StatusFilter stat=new StatusFilter();
		criteria.setStatus((StatusFilter)stat.setEquals(Status.Active));
		final Specification<Tutorial> spec2= createSpecification(criteria);
		return tutorialRepository.findAll(spec2,pageable).map(tutorialMapper::toDto);
	}

}
