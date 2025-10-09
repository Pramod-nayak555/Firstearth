package com.blute.fearth.service.mapper;

import com.blute.fearth.domain.UserTutorial;
import com.blute.fearth.service.dto.UserTutorialDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link UserTutorial} and its DTO {@link UserTutorialDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface UserTutorialMapper extends EntityMapper<UserTutorialDTO, UserTutorial> {}
