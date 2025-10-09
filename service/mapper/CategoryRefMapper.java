package com.blute.fearth.service.mapper;

import com.blute.fearth.domain.CategoryRef;
import com.blute.fearth.service.dto.CategoryRefDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link CategoryRef} and its DTO {@link CategoryRefDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface CategoryRefMapper extends EntityMapper<CategoryRefDTO, CategoryRef> {
    @Named("cname")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "cname", source = "cname")
    CategoryRefDTO toDtoCname(CategoryRef categoryRef);
}
