package com.blute.fearth.service.mapper;

import com.blute.fearth.domain.Payment;
import com.blute.fearth.service.dto.PaymentDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Payment} and its DTO {@link PaymentDTO}.
 */
@Mapper(componentModel = "spring", uses = { DispatchMapper.class, UserMapper.class })
public interface PaymentMapper extends EntityMapper<PaymentDTO, Payment> {
    @Mapping(target = "dispatch", source = "dispatch", qualifiedByName = "id")
    @Mapping(target = "user", source = "user", qualifiedByName = "id")
    PaymentDTO toDto(Payment s);
}
