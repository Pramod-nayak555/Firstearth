package com.blute.fearth.service.mapper;

import com.blute.fearth.domain.MediaGrp;
import com.blute.fearth.service.dto.MediaGrpDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MediaGrp} and its DTO {@link MediaGrpDTO}.
 */
@Mapper(componentModel = "spring", uses = { CategoryRefMapper.class })
public interface MediaGrpMapper extends EntityMapper<MediaGrpDTO, MediaGrp> {
    @Mapping(target = "category", source = "category", qualifiedByName = "cname")
    MediaGrpDTO toDto(MediaGrp s);

    @Named("id")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    MediaGrpDTO toDtoId(MediaGrp mediaGrp);
}
