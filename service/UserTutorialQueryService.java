package com.blute.fearth.service;

import com.blute.fearth.domain.*; // for static metamodels
import com.blute.fearth.domain.UserTutorial;
import com.blute.fearth.repository.UserTutorialRepository;
import com.blute.fearth.service.criteria.UserTutorialCriteria;
import com.blute.fearth.service.dto.UserTutorialDTO;
import com.blute.fearth.service.mapper.UserTutorialMapper;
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
 * Service for executing complex queries for {@link UserTutorial} entities in the database.
 * The main input is a {@link UserTutorialCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link UserTutorialDTO} or a {@link Page} of {@link UserTutorialDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class UserTutorialQueryService extends QueryService<UserTutorial> {

    private final Logger log = LoggerFactory.getLogger(UserTutorialQueryService.class);

    private final UserTutorialRepository userTutorialRepository;

    private final UserTutorialMapper userTutorialMapper;

    public UserTutorialQueryService(UserTutorialRepository userTutorialRepository, UserTutorialMapper userTutorialMapper) {
        this.userTutorialRepository = userTutorialRepository;
        this.userTutorialMapper = userTutorialMapper;
    }

    /**
     * Return a {@link List} of {@link UserTutorialDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<UserTutorialDTO> findByCriteria(UserTutorialCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<UserTutorial> specification = createSpecification(criteria);
        return userTutorialMapper.toDto(userTutorialRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link UserTutorialDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<UserTutorialDTO> findByCriteria(UserTutorialCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<UserTutorial> specification = createSpecification(criteria);
        return userTutorialRepository.findAll(specification, page).map(userTutorialMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(UserTutorialCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<UserTutorial> specification = createSpecification(criteria);
        return userTutorialRepository.count(specification);
    }

    /**
     * Function to convert {@link UserTutorialCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<UserTutorial> createSpecification(UserTutorialCriteria criteria) {
        Specification<UserTutorial> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.or(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getId(), UserTutorial_.id));
            }
            if (criteria.getTutorialStart() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getTutorialStart(), UserTutorial_.tutorialStart));
            }
            if (criteria.getUser() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getUser(), UserTutorial_.user));
            }
            if (criteria.getTutorial() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getTutorial(), UserTutorial_.tutorial));
            }
            if (criteria.getCreatedDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getCreatedDate(), UserTutorial_.createdDate));
            }
            if (criteria.getCreatedBy() != null) {
                specification = specification.and(buildSpecification(criteria.getCreatedBy(), UserTutorial_.createdBy));
            }

        }
        return specification;
    }
}
