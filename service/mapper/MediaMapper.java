package com.blute.fearth.service.mapper;

import com.blute.fearth.domain.Media;
import com.blute.fearth.service.dto.MediaDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Media} and its DTO {@link MediaDTO}.
 */
@Mapper(componentModel = "spring", uses = { CategoryRefMapper.class, MediaGrpMapper.class })
public interface MediaMapper extends EntityMapper<MediaDTO, Media> {
    @Mapping(target = "category", source = "category", qualifiedByName = "cname")
    @Mapping(target = "storetype", source = "storetype", qualifiedByName = "cname")
    @Mapping(target = "mediagrp", source = "mediagrp", qualifiedByName = "id")
    MediaDTO toDto(Media s);

    @Named("mname")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "mname", source = "mname")
    MediaDTO toDtoMname(Media media);
}
