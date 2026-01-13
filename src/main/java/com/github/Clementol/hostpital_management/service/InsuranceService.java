package com.github.Clementol.hostpital_management.service;

import com.github.Clementol.hostpital_management.entity.Insurance;
import com.github.Clementol.hostpital_management.entity.Patient;
import com.github.Clementol.hostpital_management.repository.InsuranceRepository;
import com.github.Clementol.hostpital_management.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
//@RequiredArgsConstructor
public class InsuranceService {
    InsuranceRepository insuranceRepository;

    private final PatientRepository patientRepository;
    public InsuranceService(PatientRepository patientRepository, InsuranceRepository insuranceRepository) {
        this.insuranceRepository = insuranceRepository;
        this.patientRepository = patientRepository;
    }
    @Transactional
    public Insurance assignPatientToInsurance(Insurance insurance, Long patientId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(insurance); // dirty patient

        insurance.setPatient(patient); // optional
        return insurance;
    }

    @Transactional
    public Patient removeInsuranceFromPatient(Long patientId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(null); // dirty patient
        return patient;
    }

}
