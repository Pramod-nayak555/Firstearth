package com.blute.fearth.repository;

import com.blute.fearth.domain.CategoryRef;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the CategoryRef entity.
 */
@SuppressWarnings("unused")
@Repository
public interface CategoryRefRepository extends JpaRepository<CategoryRef, Long>, JpaSpecificationExecutor<CategoryRef> {}
