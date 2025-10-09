package com.blute.fearth.service;

import com.blute.fearth.domain.*; // for static metamodels
import com.blute.fearth.domain.UserSchedular;
import com.blute.fearth.repository.UserSchedularRepository;
import com.blute.fearth.service.criteria.UserSchedularCriteria;
import com.blute.fearth.service.dto.UserSchedularDTO;
import com.blute.fearth.service.mapper.UserSchedularMapper;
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
 * Service for executing complex queries for {@link UserSchedular} entities in the database.
 * The main input is a {@link UserSchedularCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link UserSchedularDTO} or a {@link Page} of {@link UserSchedularDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class UserSchedularQueryService extends QueryService<UserSchedular> {

    private final Logger log = LoggerFactory.getLogger(UserSchedularQueryService.class);

    private final UserSchedularRepository userSchedularRepository;

    private final UserSchedularMapper userSchedularMapper;

    public UserSchedularQueryService(UserSchedularRepository userSchedularRepository, UserSchedularMapper userSchedularMapper) {
        this.userSchedularRepository = userSchedularRepository;
        this.userSchedularMapper = userSchedularMapper;
    }

    /**
     * Return a {@link List} of {@link UserSchedularDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<UserSchedularDTO> findByCriteria(UserSchedularCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<UserSchedular> specification = createSpecification(criteria);
        return userSchedularMapper.toDto(userSchedularRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link UserSchedularDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<UserSchedularDTO> findByCriteria(UserSchedularCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<UserSchedular> specification = createSpecification(criteria);
        return userSchedularRepository.findAll(specification, page).map(userSchedularMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(UserSchedularCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<UserSchedular> specification = createSpecification(criteria);
        return userSchedularRepository.count(specification);
    }

    /**
     * Function to convert {@link UserSchedularCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<UserSchedular> createSpecification(UserSchedularCriteria criteria) {
        Specification<UserSchedular> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.or(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getId(), UserSchedular_.id));
            }
            if (criteria.getUser() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getUser(), UserSchedular_.user));
            }
            if (criteria.getSchedule() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getSchedule(), UserSchedular_.schedule));
            }
            if (criteria.getNotification() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getNotification(), UserSchedular_.notification));
            }
            
            if (criteria.getCreatedDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getCreatedDate(), UserSchedular_.createdDate));
            }
            if (criteria.getCreatedBy() != null) {
                specification = specification.and(buildSpecification(criteria.getCreatedBy(), UserSchedular_.createdBy));
            }

        }
        return specification;
    }
}
