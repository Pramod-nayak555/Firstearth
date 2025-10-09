package com.blute.fearth.service.mapper;

import com.blute.fearth.domain.Merchandize;
import com.blute.fearth.service.dto.MerchandizeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Merchandize} and its DTO {@link MerchandizeDTO}.
 */
@Mapper(componentModel = "spring", uses = { MediaGrpMapper.class })
public interface MerchandizeMapper extends EntityMapper<MerchandizeDTO, Merchandize> {
    @Mapping(target = "mediagrp", source = "mediagrp", qualifiedByName = "id")
    MerchandizeDTO toDto(Merchandize s);

    @Named("mname")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "mname", source = "mname")
    MerchandizeDTO toDtoMname(Merchandize merchandize);
}
