package com.blute.fearth.service.mapper;

import com.blute.fearth.domain.Advertisement;
import com.blute.fearth.service.dto.AdvertisementDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Advertisement} and its DTO {@link AdvertisementDTO}.
 */
@Mapper(componentModel = "spring", uses = { CategoryRefMapper.class, MediaGrpMapper.class })
public interface AdvertisementMapper extends EntityMapper<AdvertisementDTO, Advertisement> {
    @Mapping(target = "category", source = "category", qualifiedByName = "cname")
    @Mapping(target = "mediagrp", source = "mediagrp", qualifiedByName = "id")
    AdvertisementDTO toDto(Advertisement s);
}
