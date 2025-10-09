package com.blute.fearth.service.mapper;

import com.blute.fearth.domain.UserSubscription;
import com.blute.fearth.service.dto.UserSubscriptionDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link UserSubscription} and its DTO {@link UserSubscriptionDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface UserSubscriptionMapper extends EntityMapper<UserSubscriptionDTO, UserSubscription> {}
