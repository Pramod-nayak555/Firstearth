package com.blute.fearth.service.impl;

import com.blute.fearth.domain.Dispatch;
import com.blute.fearth.repository.DispatchRepository;
import com.blute.fearth.service.DispatchService;
import com.blute.fearth.service.dto.DispatchDTO;
import com.blute.fearth.service.mapper.DispatchMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link Dispatch}.
 */
@Service
@Transactional
public class DispatchServiceImpl implements DispatchService {

    private final Logger log = LoggerFactory.getLogger(DispatchServiceImpl.class);

    private final DispatchRepository dispatchRepository;

    private final DispatchMapper dispatchMapper;

    public DispatchServiceImpl(DispatchRepository dispatchRepository, DispatchMapper dispatchMapper) {
        this.dispatchRepository = dispatchRepository;
        this.dispatchMapper = dispatchMapper;
    }

    @Override
    public DispatchDTO save(DispatchDTO dispatchDTO) {
        log.debug("Request to save Dispatch : {}", dispatchDTO);
        Dispatch dispatch = dispatchMapper.toEntity(dispatchDTO);
        dispatch = dispatchRepository.save(dispatch);
        return dispatchMapper.toDto(dispatch);
    }

    @Override
    public Optional<DispatchDTO> partialUpdate(DispatchDTO dispatchDTO) {
        log.debug("Request to partially update Dispatch : {}", dispatchDTO);

        return dispatchRepository
            .findById(dispatchDTO.getId())
            .map(existingDispatch -> {
                dispatchMapper.partialUpdate(existingDispatch, dispatchDTO);

                return existingDispatch;
            })
            .map(dispatchRepository::save)
            .map(dispatchMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<DispatchDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Dispatches");
        return dispatchRepository.findAll(pageable).map(dispatchMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DispatchDTO> findOne(Long id) {
        log.debug("Request to get Dispatch : {}", id);
        return dispatchRepository.findById(id).map(dispatchMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete Dispatch : {}", id);
        dispatchRepository.deleteById(id);
    }
}
