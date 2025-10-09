package com.blute.fearth.service;

import com.blute.fearth.domain.*; // for static metamodels
import com.blute.fearth.domain.enumeration.Status;
import com.blute.fearth.repository.AdvertisementRepository;
import com.blute.fearth.service.criteria.AdvertisementCriteria;
import com.blute.fearth.service.criteria.AdvertisementCriteria.StatusFilter;
import com.blute.fearth.service.dto.AdvertisementDTO;
import com.blute.fearth.service.mapper.AdvertisementMapper;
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
 * Service for executing complex queries for {@link Advertisement} entities in the database.
 * The main input is a {@link AdvertisementCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link AdvertisementDTO} or a {@link Page} of {@link AdvertisementDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class AdvertisementQueryService extends QueryService<Advertisement> {

    private final Logger log = LoggerFactory.getLogger(AdvertisementQueryService.class);

    private final AdvertisementRepository advertisementRepository;

    private final AdvertisementMapper advertisementMapper;

    public AdvertisementQueryService(AdvertisementRepository advertisementRepository, AdvertisementMapper advertisementMapper) {
        this.advertisementRepository = advertisementRepository;
        this.advertisementMapper = advertisementMapper;
    }

    /**
     * Return a {@link List} of {@link AdvertisementDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<AdvertisementDTO> findByCriteria(AdvertisementCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<Advertisement> specification = createSpecification(criteria);
        return advertisementMapper.toDto(advertisementRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link AdvertisementDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<AdvertisementDTO> findByCriteria(AdvertisementCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Advertisement> specification = createSpecification(criteria);
        return advertisementRepository.findAll(specification, page).map(advertisementMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(AdvertisementCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<Advertisement> specification = createSpecification(criteria);
        return advertisementRepository.count(specification);
    }

    /**
     * Function to convert {@link AdvertisementCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Advertisement> createSpecification(AdvertisementCriteria criteria) {
        Specification<Advertisement> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.or(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getId(), Advertisement_.id));
            }
            if (criteria.getAdvname() != null) {
                specification = specification.or(buildStringSpecification(criteria.getAdvname(), Advertisement_.advname));
            }
            if (criteria.getAdvdesc() != null) {
                specification = specification.or(buildStringSpecification(criteria.getAdvdesc(), Advertisement_.advdesc));
            }
            if (criteria.getStatus() != null) {
                specification = specification.or(buildSpecification(criteria.getStatus(), Advertisement_.status));
            }
            if (criteria.getCategoryId() != null) {
                specification =
                    specification.or(
                        buildSpecification(
                            criteria.getCategoryId(),
                            root -> root.join(Advertisement_.category, JoinType.LEFT).get(CategoryRef_.id)
                        )
                    );
            }
            if (criteria.getMediagrpId() != null) {
                specification =
                    specification.or(
                        buildSpecification(
                            criteria.getMediagrpId(),
                            root -> root.join(Advertisement_.mediagrp, JoinType.LEFT).get(MediaGrp_.id)
                        )
                    );
            }
            if (criteria.getCreatedDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getCreatedDate(), Advertisement_.createdDate));
            }
            if (criteria.getCreatedBy() != null) {
                specification = specification.and(buildSpecification(criteria.getCreatedBy(), Advertisement_.createdBy));
            }

            
        }
        return specification;
    }

	public Page<AdvertisementDTO> findActive(AdvertisementCriteria criteria, Pageable pageable) {
		log.debug("find by status{}",criteria);
		StatusFilter stat=new StatusFilter();
		criteria.setStatus((StatusFilter)stat.setEquals(Status.Active));
		final Specification<Advertisement> spec2= createSpecification(criteria);
		return advertisementRepository.findAll(spec2,pageable).map(advertisementMapper::toDto);
	}
}
