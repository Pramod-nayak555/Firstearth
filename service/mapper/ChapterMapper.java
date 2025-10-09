package com.blute.fearth.service.mapper;

import com.blute.fearth.domain.Chapter;
import com.blute.fearth.service.dto.ChapterDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Chapter} and its DTO {@link ChapterDTO}.
 */
@Mapper(componentModel = "spring", uses = { MediaMapper.class, SectionMapper.class })
public interface ChapterMapper extends EntityMapper<ChapterDTO, Chapter> {
    @Mapping(target = "media", source = "media", qualifiedByName = "mname")
    @Mapping(target = "section", source = "section", qualifiedByName = "sname")
    ChapterDTO toDto(Chapter s);
}
