package com.blute.fearth.repository;

import com.blute.fearth.domain.Merchandize;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the Merchandize entity.
 */
@SuppressWarnings("unused")
@Repository
public interface MerchandizeRepository extends JpaRepository<Merchandize, Long>, JpaSpecificationExecutor<Merchandize> {}
