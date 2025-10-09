package com.blute.fearth.service;

import com.blute.fearth.domain.*; // for static metamodels
import com.blute.fearth.domain.enumeration.Status;
import com.blute.fearth.repository.MerchandizeRepository;
import com.blute.fearth.service.criteria.MerchandizeCriteria;
import com.blute.fearth.service.criteria.MerchandizeCriteria.StatusFilter;
import com.blute.fearth.service.criteria.SubcriptionsCriteria;

import com.blute.fearth.service.dto.MerchandizeDTO;
import com.blute.fearth.service.mapper.MerchandizeMapper;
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
 * Service for executing complex queries for {@link Merchandize} entities in the database.
 * The main input is a {@link MerchandizeCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link MerchandizeDTO} or a {@link Page} of {@link MerchandizeDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class MerchandizeQueryService extends QueryService<Merchandize> {

    private final Logger log = LoggerFactory.getLogger(MerchandizeQueryService.class);

    private final MerchandizeRepository merchandizeRepository;

    private final MerchandizeMapper merchandizeMapper;

    public MerchandizeQueryService(MerchandizeRepository merchandizeRepository, MerchandizeMapper merchandizeMapper) {
        this.merchandizeRepository = merchandizeRepository;
        this.merchandizeMapper = merchandizeMapper;
    }

    /**
     * Return a {@link List} of {@link MerchandizeDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<MerchandizeDTO> findByCriteria(MerchandizeCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<Merchandize> specification = createSpecification(criteria);
        return merchandizeMapper.toDto(merchandizeRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link MerchandizeDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<MerchandizeDTO> findByCriteria(MerchandizeCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Merchandize> specification = createSpecification(criteria);
        return merchandizeRepository.findAll(specification, page).map(merchandizeMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(MerchandizeCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<Merchandize> specification = createSpecification(criteria);
        return merchandizeRepository.count(specification);
    }

    /**
     * Function to convert {@link MerchandizeCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Merchandize> createSpecification(MerchandizeCriteria criteria) {
        Specification<Merchandize> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), Merchandize_.id));
            }
            if (criteria.getMname() != null) {
                specification = specification.and(buildStringSpecification(criteria.getMname(), Merchandize_.mname));
            }
            if (criteria.getMdesc() != null) {
                specification = specification.and(buildStringSpecification(criteria.getMdesc(), Merchandize_.mdesc));
            }
            if (criteria.getMprice() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getMprice(), Merchandize_.mprice));
            }
            if (criteria.getMoffer() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getMoffer(), Merchandize_.moffer));
            }
            if (criteria.getStatus() != null) {
                specification = specification.and(buildSpecification(criteria.getStatus(), Merchandize_.status));
            }
            if (criteria.getCreatedDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getCreatedDate(), Merchandize_.createdDate));
            }
            if (criteria.getCreatedBy() != null) {
                specification = specification.and(buildSpecification(criteria.getCreatedBy(), Merchandize_.createdBy));
            }

            if (criteria.getMediagrpId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getMediagrpId(),
                            root -> root.join(Merchandize_.mediagrp, JoinType.LEFT).get(MediaGrp_.id)
                        )
                    );
            }
        }
        return specification;
    }

	public Page<MerchandizeDTO> findActive(MerchandizeCriteria criteria, Pageable pageable) {
		log.debug("find by status{}",criteria);
		StatusFilter stat=new StatusFilter();
		criteria.setStatus((StatusFilter)stat.setEquals(Status.Active));
		final Specification<Merchandize> spec2= createSpecification(criteria);
		return merchandizeRepository.findAll(spec2,pageable).map(merchandizeMapper::toDto);
	}
}
