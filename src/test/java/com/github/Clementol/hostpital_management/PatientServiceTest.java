package com.github.Clementol.hostpital_management;

import com.github.Clementol.hostpital_management.dto.BloodGroupStats;
import com.github.Clementol.hostpital_management.dto.CPatientInfo;
import com.github.Clementol.hostpital_management.dto.IPatientinfo;
import com.github.Clementol.hostpital_management.entity.Patient;
import com.github.Clementol.hostpital_management.repository.PatientRepository;
import com.github.Clementol.hostpital_management.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class PatientServiceTest {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientService() {
//        List<Patient> patients = patientRepository.findAll();
//        List<CPatientInfo> patients = patientRepository.getAllPatientsInfoConcrete();
//        List<BloodGroupStats> patients = patientRepository.getAllBloodGroupStats();
//        assertEquals(5, patients.size());
//        for (var patient : patients) {
//            System.out.println(patient);
//            System.out.printf("Patent{id = %d, name = %s, email = %s}%n", patient.getId(), patient.getName(), patient.getEmail());
//        }
//        patientService.testPatientTransaction();
        List<Patient> patients = patientRepository.getAllPatientWithAppointment();
        for (Patient patient : patients) {
            System.out.println(patient);
        }
    }

    @Test
    public void testUpdatePatient() {
        int rowAffected = patientRepository.updatePatientNameWithId("Aarav Ama", 1);
        System.out.println(rowAffected);
    }
}
