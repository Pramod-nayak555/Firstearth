package com.blute.fearth.service.mapper;

import com.blute.fearth.domain.Favorite;
import com.blute.fearth.service.dto.FavoriteDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Favorite} and its DTO {@link FavoriteDTO}.
 */
@Mapper(componentModel = "spring", uses = { CategoryRefMapper.class })
public interface FavoriteMapper extends EntityMapper<FavoriteDTO, Favorite> {
    @Mapping(target = "category", source = "category", qualifiedByName = "cname")
    FavoriteDTO toDto(Favorite s);
}
