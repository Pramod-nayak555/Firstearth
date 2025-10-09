package com.blute.fearth.service.impl;

import com.blute.fearth.domain.Tutorial;
import com.blute.fearth.repository.TutorialRepository;
import com.blute.fearth.service.TutorialService;
import com.blute.fearth.service.dto.TutorialDTO;
import com.blute.fearth.service.mapper.TutorialMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link Tutorial}.
 */
@Service
@Transactional
public class TutorialServiceImpl implements TutorialService {

    private final Logger log = LoggerFactory.getLogger(TutorialServiceImpl.class);

    private final TutorialRepository tutorialRepository;

    private final TutorialMapper tutorialMapper;

    public TutorialServiceImpl(TutorialRepository tutorialRepository, TutorialMapper tutorialMapper) {
        this.tutorialRepository = tutorialRepository;
        this.tutorialMapper = tutorialMapper;
    }

    @Override
    public TutorialDTO save(TutorialDTO tutorialDTO) {
        log.debug("Request to save Tutorial : {}", tutorialDTO);
        Tutorial tutorial = tutorialMapper.toEntity(tutorialDTO);
        tutorial = tutorialRepository.save(tutorial);
        return tutorialMapper.toDto(tutorial);
    }

    @Override
    public Optional<TutorialDTO> partialUpdate(TutorialDTO tutorialDTO) {
        log.debug("Request to partially update Tutorial : {}", tutorialDTO);

        return tutorialRepository
            .findById(tutorialDTO.getId())
            .map(existingTutorial -> {
                tutorialMapper.partialUpdate(existingTutorial, tutorialDTO);

                return existingTutorial;
            })
            .map(tutorialRepository::save)
            .map(tutorialMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TutorialDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Tutorials");
        return tutorialRepository.findAll(pageable).map(tutorialMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TutorialDTO> findOne(Long id) {
        log.debug("Request to get Tutorial : {}", id);
        return tutorialRepository.findById(id).map(tutorialMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete Tutorial : {}", id);
        tutorialRepository.deleteById(id);
    }
}
