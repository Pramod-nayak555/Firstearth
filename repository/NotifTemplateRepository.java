package com.blute.fearth.repository;

import com.blute.fearth.domain.NotifTemplate;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the NotifTemplate entity.
 */
@SuppressWarnings("unused")
@Repository
public interface NotifTemplateRepository extends JpaRepository<NotifTemplate, Long>, JpaSpecificationExecutor<NotifTemplate> {}
