package com.blute.fearth.service;

import com.blute.fearth.service.dto.ChapterDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.blute.fearth.domain.Chapter}.
 */
public interface ChapterService {
    /**
     * Save a chapter.
     *
     * @param chapterDTO the entity to save.
     * @return the persisted entity.
     */
    ChapterDTO save(ChapterDTO chapterDTO);

    /**
     * Partially updates a chapter.
     *
     * @param chapterDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ChapterDTO> partialUpdate(ChapterDTO chapterDTO);

    /**
     * Get all the chapters.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ChapterDTO> findAll(Pageable pageable);

    /**
     * Get the "id" chapter.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ChapterDTO> findOne(Long id);

    /**
     * Delete the "id" chapter.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
