package com.blute.fearth.service.mapper;

import com.blute.fearth.domain.NotifTemplate;
import com.blute.fearth.service.dto.NotifTemplateDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link NotifTemplate} and its DTO {@link NotifTemplateDTO}.
 */
@Mapper(componentModel = "spring", uses = { CategoryRefMapper.class })
public interface NotifTemplateMapper extends EntityMapper<NotifTemplateDTO, NotifTemplate> {
    @Mapping(target = "category", source = "category", qualifiedByName = "cname")
    NotifTemplateDTO toDto(NotifTemplate s);
}
