package com.blute.fearth.repository;

import com.blute.fearth.domain.Subcriptions;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the Subcriptions entity.
 */
@SuppressWarnings("unused")
@Repository
public interface SubcriptionsRepository extends JpaRepository<Subcriptions, Long>, JpaSpecificationExecutor<Subcriptions> {}
