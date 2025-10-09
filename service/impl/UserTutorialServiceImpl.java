package com.blute.fearth.service.impl;

import com.blute.fearth.domain.UserTutorial;
import com.blute.fearth.repository.UserTutorialRepository;
import com.blute.fearth.service.UserTutorialService;
import com.blute.fearth.service.dto.UserTutorialDTO;
import com.blute.fearth.service.mapper.UserTutorialMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link UserTutorial}.
 */
@Service
@Transactional
public class UserTutorialServiceImpl implements UserTutorialService {

    private final Logger log = LoggerFactory.getLogger(UserTutorialServiceImpl.class);

    private final UserTutorialRepository userTutorialRepository;

    private final UserTutorialMapper userTutorialMapper;

    public UserTutorialServiceImpl(UserTutorialRepository userTutorialRepository, UserTutorialMapper userTutorialMapper) {
        this.userTutorialRepository = userTutorialRepository;
        this.userTutorialMapper = userTutorialMapper;
    }

    @Override
    public UserTutorialDTO save(UserTutorialDTO userTutorialDTO) {
        log.debug("Request to save UserTutorial : {}", userTutorialDTO);
        UserTutorial userTutorial = userTutorialMapper.toEntity(userTutorialDTO);
        userTutorial = userTutorialRepository.save(userTutorial);
        return userTutorialMapper.toDto(userTutorial);
    }

    @Override
    public Optional<UserTutorialDTO> partialUpdate(UserTutorialDTO userTutorialDTO) {
        log.debug("Request to partially update UserTutorial : {}", userTutorialDTO);

        return userTutorialRepository
            .findById(userTutorialDTO.getId())
            .map(existingUserTutorial -> {
                userTutorialMapper.partialUpdate(existingUserTutorial, userTutorialDTO);

                return existingUserTutorial;
            })
            .map(userTutorialRepository::save)
            .map(userTutorialMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserTutorialDTO> findAll(Pageable pageable) {
        log.debug("Request to get all UserTutorials");
        return userTutorialRepository.findAll(pageable).map(userTutorialMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<UserTutorialDTO> findOne(Long id) {
        log.debug("Request to get UserTutorial : {}", id);
        return userTutorialRepository.findById(id).map(userTutorialMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete UserTutorial : {}", id);
        userTutorialRepository.deleteById(id);
    }
}
