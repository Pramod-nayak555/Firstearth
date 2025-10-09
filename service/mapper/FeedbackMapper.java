package com.blute.fearth.service.mapper;

import com.blute.fearth.domain.Feedback;
import com.blute.fearth.service.dto.FeedbackDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Feedback} and its DTO {@link FeedbackDTO}.
 */
@Mapper(componentModel = "spring", uses = { CategoryRefMapper.class, SectionMapper.class, MediaGrpMapper.class, UserMapper.class })
public interface FeedbackMapper extends EntityMapper<FeedbackDTO, Feedback> {
    @Mapping(target = "category", source = "category", qualifiedByName = "cname")
    @Mapping(target = "section", source = "section", qualifiedByName = "sname")
    @Mapping(target = "mediagrp", source = "mediagrp", qualifiedByName = "id")
    @Mapping(target = "user", source = "user", qualifiedByName = "id")
    FeedbackDTO toDto(Feedback s);
}
