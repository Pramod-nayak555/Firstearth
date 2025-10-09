package com.blute.fearth.service.mapper;

import com.blute.fearth.domain.Tutorial;
import com.blute.fearth.service.dto.TutorialDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Tutorial} and its DTO {@link TutorialDTO}.
 */
@Mapper(componentModel = "spring", uses = { CategoryRefMapper.class })
public interface TutorialMapper extends EntityMapper<TutorialDTO, Tutorial> {
    @Mapping(target = "category", source = "category", qualifiedByName = "cname")
    TutorialDTO toDto(Tutorial s);

    @Named("tname")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "tname", source = "tname")
    TutorialDTO toDtoTname(Tutorial tutorial);
}
