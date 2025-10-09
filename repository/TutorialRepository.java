package com.blute.fearth.repository;

import com.blute.fearth.domain.Tutorial;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the Tutorial entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TutorialRepository extends JpaRepository<Tutorial, Long>, JpaSpecificationExecutor<Tutorial> {}
