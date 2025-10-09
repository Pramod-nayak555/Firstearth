package com.blute.fearth.service.impl;

import com.blute.fearth.domain.UserSchedular;
import com.blute.fearth.repository.UserSchedularRepository;
import com.blute.fearth.service.UserSchedularService;
import com.blute.fearth.service.dto.UserSchedularDTO;
import com.blute.fearth.service.mapper.UserSchedularMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link UserSchedular}.
 */
@Service
@Transactional
public class UserSchedularServiceImpl implements UserSchedularService {

    private final Logger log = LoggerFactory.getLogger(UserSchedularServiceImpl.class);

    private final UserSchedularRepository userSchedularRepository;

    private final UserSchedularMapper userSchedularMapper;

    public UserSchedularServiceImpl(UserSchedularRepository userSchedularRepository, UserSchedularMapper userSchedularMapper) {
        this.userSchedularRepository = userSchedularRepository;
        this.userSchedularMapper = userSchedularMapper;
    }

    @Override
    public UserSchedularDTO save(UserSchedularDTO userSchedularDTO) {
        log.debug("Request to save UserSchedular : {}", userSchedularDTO);
        UserSchedular userSchedular = userSchedularMapper.toEntity(userSchedularDTO);
        userSchedular = userSchedularRepository.save(userSchedular);
        return userSchedularMapper.toDto(userSchedular);
    }

    @Override
    public Optional<UserSchedularDTO> partialUpdate(UserSchedularDTO userSchedularDTO) {
        log.debug("Request to partially update UserSchedular : {}", userSchedularDTO);

        return userSchedularRepository
            .findById(userSchedularDTO.getId())
            .map(existingUserSchedular -> {
                userSchedularMapper.partialUpdate(existingUserSchedular, userSchedularDTO);

                return existingUserSchedular;
            })
            .map(userSchedularRepository::save)
            .map(userSchedularMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserSchedularDTO> findAll(Pageable pageable) {
        log.debug("Request to get all UserSchedulars");
        return userSchedularRepository.findAll(pageable).map(userSchedularMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<UserSchedularDTO> findOne(Long id) {
        log.debug("Request to get UserSchedular : {}", id);
        return userSchedularRepository.findById(id).map(userSchedularMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete UserSchedular : {}", id);
        userSchedularRepository.deleteById(id);
    }
}
