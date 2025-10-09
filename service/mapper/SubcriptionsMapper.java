package com.blute.fearth.service.mapper;

import com.blute.fearth.domain.Subcriptions;
import com.blute.fearth.service.dto.SubcriptionsDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Subcriptions} and its DTO {@link SubcriptionsDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface SubcriptionsMapper extends EntityMapper<SubcriptionsDTO, Subcriptions> {}
