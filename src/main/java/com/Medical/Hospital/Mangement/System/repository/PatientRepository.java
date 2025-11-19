package com.Medical.Hospital.Mangement.System.repository;

import com.Medical.Hospital.Mangement.System.dto.BloodGroupCountResponseEntity;
import com.Medical.Hospital.Mangement.System.entity.Patient;
import com.Medical.Hospital.Mangement.System.entity.type.BloodGroupType;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    Patient findByName(String name);

    List<Patient> findByBirthDateOrEmail(LocalDate birthdate, String email);


    @Query("SELECT p FROM Patient p WHERE p.bloodGroup = ?1")
    List<Patient>findByBloodGroup(@Param("bloodGroup") BloodGroupType bloodGroup);

    @Query("SELECT p FROM Patient p WHERE p.birthdate > : birthdate")
    List<Patient> findByBornAfterDate(@Param("birthdate")LocalDate birthdate);

    @Query("SELECT new com.Medical.Hospital.Mangement.System.dto.BloodGroupCountResponseEntity( p.bloodGroup"+",Count(p)) FROM Patient p GROUP BY p.bloodGroup")
//    List<Object[]> countEachBloodGroupType();
    List<BloodGroupCountResponseEntity> countEachBloodGroupType();

    @Query(value = "SELECT * FROM patient", nativeQuery = true)
    Page<Patient> findAllPatient(Pageable pageable);


    @Transactional
    @Modifying
    @Query("UPDATE Patient p SET p.name WHERE p.id = :id")
    int updateNameWithId(@Param("name") String name, @Param("id") Long id);


    Page<Patient> findAllPatients(PageRequest name);
}
