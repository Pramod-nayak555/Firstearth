package com.blute.fearth.service;

import com.blute.fearth.domain.*; // for static metamodels
import com.blute.fearth.domain.enumeration.Status;
import com.blute.fearth.repository.ChapterRepository;
import com.blute.fearth.service.criteria.ChapterCriteria;
import com.blute.fearth.service.criteria.ChapterCriteria.StatusFilter;
import com.blute.fearth.service.dto.ChapterDTO;
import com.blute.fearth.service.mapper.ChapterMapper;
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
 * Service for executing complex queries for {@link Chapter} entities in the database.
 * The main input is a {@link ChapterCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link ChapterDTO} or a {@link Page} of {@link ChapterDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ChapterQueryService extends QueryService<Chapter> {

    private final Logger log = LoggerFactory.getLogger(ChapterQueryService.class);

    private final ChapterRepository chapterRepository;

    private final ChapterMapper chapterMapper;

    public ChapterQueryService(ChapterRepository chapterRepository, ChapterMapper chapterMapper) {
        this.chapterRepository = chapterRepository;
        this.chapterMapper = chapterMapper;
    }

    /**
     * Return a {@link List} of {@link ChapterDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<ChapterDTO> findByCriteria(ChapterCriteria criteria) {
        log.debug("find by criteria : {}", criteria);
        final Specification<Chapter> specification = createSpecification(criteria);
        return chapterMapper.toDto(chapterRepository.findAll(specification));
    }

    /**
     * Return a {@link Page} of {@link ChapterDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ChapterDTO> findByCriteria(ChapterCriteria criteria, Pageable page) {
        log.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Chapter> specification = createSpecification(criteria);
        return chapterRepository.findAll(specification, page).map(chapterMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ChapterCriteria criteria) {
        log.debug("count by criteria : {}", criteria);
        final Specification<Chapter> specification = createSpecification(criteria);
        return chapterRepository.count(specification);
    }

    /**
     * Function to convert {@link ChapterCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Chapter> createSpecification(ChapterCriteria criteria) {
        Specification<Chapter> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.or(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getId(), Chapter_.id));
            }
            if (criteria.getCname() != null) {
                specification = specification.or(buildStringSpecification(criteria.getCname(), Chapter_.cname));
            }
            if (criteria.getCdesc() != null) {
                specification = specification.or(buildStringSpecification(criteria.getCdesc(), Chapter_.cdesc));
            }
            if (criteria.getCorder() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getCorder(), Chapter_.corder));
            }
            if (criteria.getViews() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getViews(), Chapter_.views));
            }
            if (criteria.getLikes() != null) {
                specification = specification.or(buildRangeSpecification(criteria.getLikes(), Chapter_.likes));
            }
            if (criteria.getStatus() != null) {
                specification = specification.or(buildSpecification(criteria.getStatus(), Chapter_.status));
            }
            if (criteria.getMediaId() != null) {
                specification =
                    specification.or(
                        buildSpecification(criteria.getMediaId(), root -> root.join(Chapter_.media, JoinType.LEFT).get(Media_.id))
                    );
            }
            if (criteria.getSectionId() != null) {
                specification =
                    specification.or(
                        buildSpecification(criteria.getSectionId(), root -> root.join(Chapter_.section, JoinType.LEFT).get(Section_.id))
                    );
            }
            
            if (criteria.getCreatedDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getCreatedDate(), Chapter_.createdDate));
            }
            if (criteria.getCreatedBy() != null) {
                specification = specification.and(buildSpecification(criteria.getCreatedBy(), Chapter_.createdBy));
            }

            
        }
        return specification;
    }

	public Page<ChapterDTO> findActive(ChapterCriteria criteria, Pageable pageable) {
		log.debug("find by status{}",criteria);
		StatusFilter stat=new StatusFilter();
		criteria.setStatus((StatusFilter)stat.setEquals(Status.Active));
		final Specification<Chapter> spec2= createSpecification(criteria);
		return chapterRepository.findAll(spec2,pageable).map(chapterMapper::toDto);
	}
}
