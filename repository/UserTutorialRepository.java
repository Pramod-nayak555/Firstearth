package com.blute.fearth.repository;

import com.blute.fearth.domain.UserTutorial;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the UserTutorial entity.
 */
@SuppressWarnings("unused")
@Repository
public interface UserTutorialRepository extends JpaRepository<UserTutorial, Long>, JpaSpecificationExecutor<UserTutorial> {}
