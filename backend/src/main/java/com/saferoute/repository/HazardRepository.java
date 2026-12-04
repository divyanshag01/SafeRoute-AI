package com.saferoute.repository;

import com.saferoute.entity.Hazard;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface HazardRepository extends JpaRepository<Hazard, UUID> {

}