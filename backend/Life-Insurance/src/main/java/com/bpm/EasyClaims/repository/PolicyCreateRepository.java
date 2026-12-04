package com.bpm.EasyClaims.repository;

import com.bpm.EasyClaims.entity.PolicyDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PolicyCreateRepository extends JpaRepository<PolicyDetails, Integer> {
}
