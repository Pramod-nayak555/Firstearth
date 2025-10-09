package com.blute.fearth.service.mapper;

import com.blute.fearth.domain.Orders;
import com.blute.fearth.service.dto.OrdersDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Orders} and its DTO {@link OrdersDTO}.
 */
@Mapper(componentModel = "spring", uses = { UserMapper.class, MerchandizeMapper.class, DispatchMapper.class })
public interface OrdersMapper extends EntityMapper<OrdersDTO, Orders> {
    @Mapping(target = "user", source = "user", qualifiedByName = "id")
    @Mapping(target = "merchandize", source = "merchandize", qualifiedByName = "mname")
    @Mapping(target = "discpatch", source = "discpatch", qualifiedByName = "id")
    OrdersDTO toDto(Orders s);
}
