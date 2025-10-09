package com.blute.fearth.repository;

import com.blute.fearth.domain.Dispatch;
import java.util.List;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the Dispatch entity.
 */
@SuppressWarnings("unused")
@Repository
public interface DispatchRepository extends JpaRepository<Dispatch, Long>, JpaSpecificationExecutor<Dispatch> {
    @Query("select dispatch from Dispatch dispatch where dispatch.user.login = ?#{principal.username}")
    List<Dispatch> findByUserIsCurrentUser();
}
