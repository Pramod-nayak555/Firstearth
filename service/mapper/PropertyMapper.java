package com.blute.fearth.service.mapper;

import com.blute.fearth.domain.Property;
import com.blute.fearth.service.dto.PropertyDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Property} and its DTO {@link PropertyDTO}.
 */
@Mapper(componentModel = "spring", uses = { UserMapper.class, CategoryRefMapper.class })
public interface PropertyMapper extends EntityMapper<PropertyDTO, Property> {
    @Mapping(target = "user", source = "user", qualifiedByName = "id")
    @Mapping(target = "category", source = "category", qualifiedByName = "cname")
    PropertyDTO toDto(Property s);

    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    PropertyDTO toDtoId(Property property);
}
