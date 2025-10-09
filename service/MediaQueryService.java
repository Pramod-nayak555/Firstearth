package com.blute.fearth.service;

import com.blute.fearth.domain.*; // for static metamodels
import com.blute.fearth.domain.enumeration.Status;
import com.blute.fearth.repository.MediaRepository;
import com.blute.fearth.service.criteria.MediaCriteria;
import com.blute.fearth.service.criteria.MediaCriteria.StatusFilter;
import com.blute.fearth.service.dto.MediaDTO;
import com.blute.fearth.service.mapper.MediaMapper;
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
 * Service for executing complex queries for {@link Media} entities in the database.
 * The main input is a {@link MediaCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link MediaDTO} or a {@link Page} of {@link MediaDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class MediaQueryService extends QueryService<Media> {

    private final Logger log = LoggerFactory.getLogger(MediaQueryService.class);

    private final MediaRepository mediaRepository;

    private final MediaMapper mediaMapper;

    public MediaQueryService(MediaRepository mediaRepository, MediaMapper mediaMapper) {
        this.mediaRepository = mediaRepository;
        this.mediaMapper = mediaMapper;
    }

    /**
     * Return a {@link List} of {@link MediaDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<MediaDTO> findByCriteria(MediaCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<Media> specification = createSpecification(criteria);
        return mediaMapper.toDto(mediaRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link MediaDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<MediaDTO> findByCriteria(MediaCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Media> specification = createSpecification(criteria);
        return mediaRepository.findAll(specification, page).map(mediaMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(MediaCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<Media> specification = createSpecification(criteria);
        return mediaRepository.count(specification);
    }

    /**
     * Function to convert {@link MediaCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Media> createSpecification(MediaCriteria criteria) {
        Specification<Media> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.or(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getId(), Media_.id));
            }
            if (criteria.getMname() != null) {
                specification = specification.or(buildStringSpecification(criteria.getMname(), Media_.mname));
            }
            if (criteria.getMdesc() != null) {
                specification = specification.or(buildStringSpecification(criteria.getMdesc(), Media_.mdesc));
            }
            if (criteria.getMurl() != null) {
                specification = specification.or(buildStringSpecification(criteria.getMurl(), Media_.murl));
            }
            if (criteria.getMorder() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getMorder(), Media_.morder));
            }
            if (criteria.getStatus() != null) {
                specification = specification.or(buildSpecification(criteria.getStatus(), Media_.status));
            }
            if (criteria.getCategoryId() != null) {
                specification =
                    specification.or(
                        buildSpecification(criteria.getCategoryId(), root -> root.join(Media_.category, JoinType.LEFT).get(CategoryRef_.id))
                    );
            }
            if (criteria.getStoretypeId() != null) {
                specification =
                    specification.or(
                        buildSpecification(
                            criteria.getStoretypeId(),
                            root -> root.join(Media_.storetype, JoinType.LEFT).get(CategoryRef_.id)
                        )
                    );
            }
            if (criteria.getMediagrpId() != null) {
                specification =
                    specification.or(
                        buildSpecification(criteria.getMediagrpId(), root -> root.join(Media_.mediagrp, JoinType.LEFT).get(MediaGrp_.id))
                    );
            }
            
            if (criteria.getCreatedDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getCreatedDate(), Media_.createdDate));
            }
            if (criteria.getCreatedBy() != null) {
                specification = specification.and(buildSpecification(criteria.getCreatedBy(), Media_.createdBy));
            }

        }
        return specification;
    }

	public Page<MediaDTO> findActive(MediaCriteria criteria, Pageable pageable) {
		log.debug("find by status{}",criteria);
		StatusFilter stat=new StatusFilter();
		criteria.setStatus((StatusFilter)stat.setEquals(Status.Active));
		final Specification<Media> spec2= createSpecification(criteria);
		return mediaRepository.findAll(spec2,pageable).map(mediaMapper::toDto);
	}
}
