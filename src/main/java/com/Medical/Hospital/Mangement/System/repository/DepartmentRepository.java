package com.Medical.Hospital.Mangement.System.repository;

import com.Medical.Hospital.Mangement.System.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}