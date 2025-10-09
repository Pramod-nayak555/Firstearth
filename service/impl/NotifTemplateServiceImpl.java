package com.blute.fearth.service.impl;

import com.blute.fearth.domain.NotifTemplate;
import com.blute.fearth.repository.NotifTemplateRepository;
import com.blute.fearth.service.NotifTemplateService;
import com.blute.fearth.service.dto.NotifTemplateDTO;
import com.blute.fearth.service.mapper.NotifTemplateMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link NotifTemplate}.
 */
@Service
@Transactional
public class NotifTemplateServiceImpl implements NotifTemplateService {

    private final Logger log = LoggerFactory.getLogger(NotifTemplateServiceImpl.class);

    private final NotifTemplateRepository notifTemplateRepository;

    private final NotifTemplateMapper notifTemplateMapper;

    public NotifTemplateServiceImpl(NotifTemplateRepository notifTemplateRepository, NotifTemplateMapper notifTemplateMapper) {
        this.notifTemplateRepository = notifTemplateRepository;
        this.notifTemplateMapper = notifTemplateMapper;
    }

    @Override
    public NotifTemplateDTO save(NotifTemplateDTO notifTemplateDTO) {
        log.debug("Request to save NotifTemplate : {}", notifTemplateDTO);
        NotifTemplate notifTemplate = notifTemplateMapper.toEntity(notifTemplateDTO);
        notifTemplate = notifTemplateRepository.save(notifTemplate);
        return notifTemplateMapper.toDto(notifTemplate);
    }

    @Override
    public Optional<NotifTemplateDTO> partialUpdate(NotifTemplateDTO notifTemplateDTO) {
        log.debug("Request to partially update NotifTemplate : {}", notifTemplateDTO);

        return notifTemplateRepository
            .findById(notifTemplateDTO.getId())
            .map(existingNotifTemplate -> {
                notifTemplateMapper.partialUpdate(existingNotifTemplate, notifTemplateDTO);

                return existingNotifTemplate;
            })
            .map(notifTemplateRepository::save)
            .map(notifTemplateMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<NotifTemplateDTO> findAll(Pageable pageable) {
        log.debug("Request to get all NotifTemplates");
        return notifTemplateRepository.findAll(pageable).map(notifTemplateMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<NotifTemplateDTO> findOne(Long id) {
        log.debug("Request to get NotifTemplate : {}", id);
        return notifTemplateRepository.findById(id).map(notifTemplateMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete NotifTemplate : {}", id);
        notifTemplateRepository.deleteById(id);
    }
}
