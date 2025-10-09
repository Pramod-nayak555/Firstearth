package com.blute.fearth.service.impl;

import com.blute.fearth.domain.MediaGrp;
import com.blute.fearth.repository.MediaGrpRepository;
import com.blute.fearth.service.MediaGrpService;
import com.blute.fearth.service.dto.MediaGrpDTO;
import com.blute.fearth.service.mapper.MediaGrpMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link MediaGrp}.
 */
@Service
@Transactional
public class MediaGrpServiceImpl implements MediaGrpService {

    private final Logger log = LoggerFactory.getLogger(MediaGrpServiceImpl.class);

    private final MediaGrpRepository mediaGrpRepository;

    private final MediaGrpMapper mediaGrpMapper;

    public MediaGrpServiceImpl(MediaGrpRepository mediaGrpRepository, MediaGrpMapper mediaGrpMapper) {
        this.mediaGrpRepository = mediaGrpRepository;
        this.mediaGrpMapper = mediaGrpMapper;
    }

    @Override
    public MediaGrpDTO save(MediaGrpDTO mediaGrpDTO) {
        log.debug("Request to save MediaGrp : {}", mediaGrpDTO);
        MediaGrp mediaGrp = mediaGrpMapper.toEntity(mediaGrpDTO);
        mediaGrp = mediaGrpRepository.save(mediaGrp);
        return mediaGrpMapper.toDto(mediaGrp);
    }

    @Override
    public Optional<MediaGrpDTO> partialUpdate(MediaGrpDTO mediaGrpDTO) {
        log.debug("Request to partially update MediaGrp : {}", mediaGrpDTO);

        return mediaGrpRepository
            .findById(mediaGrpDTO.getId())
            .map(existingMediaGrp -> {
                mediaGrpMapper.partialUpdate(existingMediaGrp, mediaGrpDTO);

                return existingMediaGrp;
            })
            .map(mediaGrpRepository::save)
            .map(mediaGrpMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<MediaGrpDTO> findAll(Pageable pageable) {
        log.debug("Request to get all MediaGrps");
        return mediaGrpRepository.findAll(pageable).map(mediaGrpMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MediaGrpDTO> findOne(Long id) {
        log.debug("Request to get MediaGrp : {}", id);
        return mediaGrpRepository.findById(id).map(mediaGrpMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        log.debug("Request to delete MediaGrp : {}", id);
        mediaGrpRepository.deleteById(id);
    }
}
