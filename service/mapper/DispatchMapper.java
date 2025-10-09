package com.blute.fearth.service.mapper;

import com.blute.fearth.domain.Dispatch;
import com.blute.fearth.service.dto.DispatchDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Dispatch} and its DTO {@link DispatchDTO}.
 */
@Mapper(componentModel = "spring", uses = { UserMapper.class, PropertyMapper.class })
public interface DispatchMapper extends EntityMapper<DispatchDTO, Dispatch> {
    @Mapping(target = "user", source = "user", qualifiedByName = "id")
    @Mapping(target = "property", source = "property", qualifiedByName = "id")
    DispatchDTO toDto(Dispatch s);

    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    DispatchDTO toDtoId(Dispatch dispatch);
}
