package com.blute.fearth.repository;

import com.blute.fearth.domain.MediaGrp;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the MediaGrp entity.
 */
@SuppressWarnings("unused")
@Repository
public interface MediaGrpRepository extends JpaRepository<MediaGrp, Long>, JpaSpecificationExecutor<MediaGrp> {}
