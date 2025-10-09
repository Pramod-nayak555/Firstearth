package com.blute.fearth.service;

import com.blute.fearth.domain.*; // for static metamodels
import com.blute.fearth.domain.enumeration.Status;
import com.blute.fearth.repository.MediaGrpRepository;
import com.blute.fearth.service.criteria.MediaGrpCriteria;
import com.blute.fearth.service.criteria.MediaGrpCriteria.StatusFilter;
import com.blute.fearth.service.dto.MediaGrpDTO;
import com.blute.fearth.service.mapper.MediaGrpMapper;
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
 * Service for executing complex queries for {@link MediaGrp} entities in the database.
 * The main input is a {@link MediaGrpCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link MediaGrpDTO} or a {@link Page} of {@link MediaGrpDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class MediaGrpQueryService extends QueryService<MediaGrp> {

    private final Logger log = LoggerFactory.getLogger(MediaGrpQueryService.class);

    private final MediaGrpRepository mediaGrpRepository;

    private final MediaGrpMapper mediaGrpMapper;

    public MediaGrpQueryService(MediaGrpRepository mediaGrpRepository, MediaGrpMapper mediaGrpMapper) {
        this.mediaGrpRepository = mediaGrpRepository;
        this.mediaGrpMapper = mediaGrpMapper;
    }

    /**
     * Return a {@link List} of {@link MediaGrpDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<MediaGrpDTO> findByCriteria(MediaGrpCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<MediaGrp> specification = createSpecification(criteria);
        return mediaGrpMapper.toDto(mediaGrpRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link MediaGrpDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<MediaGrpDTO> findByCriteria(MediaGrpCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<MediaGrp> specification = createSpecification(criteria);
        return mediaGrpRepository.findAll(specification, page).map(mediaGrpMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(MediaGrpCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<MediaGrp> specification = createSpecification(criteria);
        return mediaGrpRepository.count(specification);
    }

    /**
     * Function to convert {@link MediaGrpCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<MediaGrp> createSpecification(MediaGrpCriteria criteria) {
        Specification<MediaGrp> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), MediaGrp_.id));
            }
            if (criteria.getMmdesc() != null) {
                specification = specification.and(buildStringSpecification(criteria.getMmdesc(), MediaGrp_.mmdesc));
            }
            if (criteria.getStatus() != null) {
                specification = specification.and(buildSpecification(criteria.getStatus(), MediaGrp_.status));
            }
            if (criteria.getCreatedDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getCreatedDate(), MediaGrp_.createdDate));
            }
            if (criteria.getCreatedBy() != null) {
                specification = specification.and(buildSpecification(criteria.getCreatedBy(), MediaGrp_.createdBy));
            }

            if (criteria.getCategoryId() != null) {
                specification =
                    specification.and(
                        buildSpecification(
                            criteria.getCategoryId(),
                            root -> root.join(MediaGrp_.category, JoinType.LEFT).get(CategoryRef_.id)
                        )
                    );
            }
        }
        return specification;
    }
    
    protected Specification<MediaGrp> activeMediaGrp(MediaGrpCriteria criteria) {
        Specification<MediaGrp> specification = Specification.where(null);
        if (criteria != null) {
            if (criteria.getStatus() != null) {
                                specification = specification.and(buildSpecification(criteria.getStatus(), MediaGrp_.status));
                        }
        }
        return specification;
    }

	public Page<MediaGrpDTO> findActive(MediaGrpCriteria criteria, Pageable pageable) {
		log.debug("find by status{}",criteria);
		StatusFilter stat=new StatusFilter();
		criteria.setStatus((StatusFilter)stat.setEquals(Status.Active));
		final Specification<MediaGrp> spec2= createSpecification(criteria);
		return mediaGrpRepository.findAll(spec2,pageable).map(mediaGrpMapper::toDto);
	}
   
}
