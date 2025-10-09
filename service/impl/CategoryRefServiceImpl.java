package com.blute.fearth.service.impl;

import com.blute.fearth.domain.CategoryRef;
import com.blute.fearth.repository.CategoryRefRepository;
import com.blute.fearth.service.CategoryRefService;
import com.blute.fearth.service.dto.CategoryRefDTO;
import com.blute.fearth.service.mapper.CategoryRefMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link CategoryRef}.
 */
@Service
@Transactional
public class CategoryRefServiceImpl implements CategoryRefService {

    private final Logger log = LoggerFactory.getLogger(CategoryRefServiceImpl.class);

    private final CategoryRefRepository categoryRefRepository;

    private final CategoryRefMapper categoryRefMapper;

    public CategoryRefServiceImpl(CategoryRefRepository categoryRefRepository, CategoryRefMapper categoryRefMapper) {
        this.categoryRefRepository = categoryRefRepository;
        this.categoryRefMapper = categoryRefMapper;
    }

    @Override
    public CategoryRefDTO save(CategoryRefDTO categoryRefDTO) {
        log.debug("Request to save CategoryRef : {}", categoryRefDTO);
        CategoryRef categoryRef = categoryRefMapper.toEntity(categoryRefDTO);
        categoryRef = categoryRefRepository.save(categoryRef);
        return categoryRefMapper.toDto(categoryRef);
    }

    @Override
    public Optional<CategoryRefDTO> partialUpdate(CategoryRefDTO categoryRefDTO) {
        log.debug("Request to partially update CategoryRef : {}", categoryRefDTO);

        return categoryRefRepository
            .findById(categoryRefDTO.getId())
            .map(existingCategoryRef -> {
                categoryRefMapper.partialUpdate(existingCategoryRef, categoryRefDTO);

                return existingCategoryRef;
            })
            .map(categoryRefRepository::save)
            .map(categoryRefMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CategoryRefDTO> findAll(Pageable pageable) {
        log.debug("Request to get all CategoryRefs");
        return categoryRefRepository.findAll(pageable).map(categoryRefMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CategoryRefDTO> findOne(Long id) {
        log.debug("Request to get CategoryRef : {}", id);
        return categoryRefRepository.findById(id).map(categoryRefMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete CategoryRef : {}", id);
        categoryRefRepository.deleteById(id);
    }
}
