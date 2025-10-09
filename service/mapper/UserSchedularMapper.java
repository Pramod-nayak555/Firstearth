package com.blute.fearth.service.mapper;

import com.blute.fearth.domain.UserSchedular;
import com.blute.fearth.service.dto.UserSchedularDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link UserSchedular} and its DTO {@link UserSchedularDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface UserSchedularMapper extends EntityMapper<UserSchedularDTO, UserSchedular> {}
