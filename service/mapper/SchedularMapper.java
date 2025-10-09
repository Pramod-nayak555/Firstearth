package com.blute.fearth.service.mapper;

import com.blute.fearth.domain.Schedular;
import com.blute.fearth.service.dto.SchedularDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Schedular} and its DTO {@link SchedularDTO}.
 */
@Mapper(componentModel = "spring", uses = { CategoryRefMapper.class })
public interface SchedularMapper extends EntityMapper<SchedularDTO, Schedular> {
    @Mapping(target = "category", source = "category", qualifiedByName = "cname")
    @Mapping(target = "triggertype", source = "triggertype", qualifiedByName = "cname")
    SchedularDTO toDto(Schedular s);
}
