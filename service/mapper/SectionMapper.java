package com.blute.fearth.service.mapper;

import com.blute.fearth.domain.Section;
import com.blute.fearth.service.dto.SectionDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Section} and its DTO {@link SectionDTO}.
 */
@Mapper(componentModel = "spring", uses = { TutorialMapper.class })
public interface SectionMapper extends EntityMapper<SectionDTO, Section> {
    @Mapping(target = "tutorial", source = "tutorial", qualifiedByName = "tname")
    SectionDTO toDto(Section s);

    @Named("sname")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "sname", source = "sname")
    SectionDTO toDtoSname(Section section);
}
