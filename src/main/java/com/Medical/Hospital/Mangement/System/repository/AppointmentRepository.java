package com.Medical.Hospital.Mangement.System.repository;

import com.Medical.Hospital.Mangement.System.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}