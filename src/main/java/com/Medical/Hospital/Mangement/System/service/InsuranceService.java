package com.Medical.Hospital.Mangement.System.service;

import com.Medical.Hospital.Mangement.System.entity.Insurance;
import com.Medical.Hospital.Mangement.System.entity.Patient;
import com.Medical.Hospital.Mangement.System.repository.InsuranceRepository;
import com.Medical.Hospital.Mangement.System.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class InsuranceService {

    private InsuranceRepository insuranceRepository;
    private PatientRepository patientRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance, Long patientId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        patient.setInsurance(insurance);

        insurance.setPatient(patient);

        return patient;
    }

    public Patient disassociateInsuranceFromPatient(Long patientId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(null);
        return  patient;
    }
}
