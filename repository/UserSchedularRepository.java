package com.blute.fearth.repository;

import com.blute.fearth.domain.UserSchedular;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the UserSchedular entity.
 */
@SuppressWarnings("unused")
@Repository
public interface UserSchedularRepository extends JpaRepository<UserSchedular, Long>, JpaSpecificationExecutor<UserSchedular> {}
