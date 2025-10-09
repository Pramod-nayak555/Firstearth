package com.blute.fearth.repository;

import com.blute.fearth.domain.Media;

import java.util.List;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data SQL repository for the Media entity.
 */
@SuppressWarnings("unused")
@Repository
public interface MediaRepository extends JpaRepository<Media, Long>, JpaSpecificationExecutor<Media> {

@Query(value = "SELECT media FROM Media media WHERE media.mediagrp.id in ?1 ")
List<Media> findByMediaId(Long mediagrpId);
}