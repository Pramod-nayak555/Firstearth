package com.blute.fearth.repository;

import com.blute.fearth.domain.Schedular;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the Schedular entity.
 */
@SuppressWarnings("unused")
@Repository
public interface SchedularRepository extends JpaRepository<Schedular, Long>, JpaSpecificationExecutor<Schedular> {}
