package com.Medical.Hospital.Mangement.System.repository;

import com.Medical.Hospital.Mangement.System.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}