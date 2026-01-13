package com.github.Clementol.hostpital_management;

import com.github.Clementol.hostpital_management.entity.Appointment;
import com.github.Clementol.hostpital_management.entity.Insurance;
import com.github.Clementol.hostpital_management.repository.InsuranceRepository;
import com.github.Clementol.hostpital_management.service.AppointmentService;
import com.github.Clementol.hostpital_management.service.InsuranceService;
import com.github.Clementol.hostpital_management.service.PatientService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

//@Transactional
@SpringBootTest
public class InsuranceTests {
    @Autowired
    private PatientService patientService;

    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void testAssignInsurance() {
        Insurance insurance = Insurance.builder()
                .provider("RELIANCE")
                .policyNumber("R-2322")
                .validUntil(LocalDate.of(2026, 1, 1))
                .build();
        var updatedInsurance = insuranceService.assignPatientToInsurance(insurance, 1L);
        System.out.println(updatedInsurance);
//        patientService.deletePatient(1L);
        var patient = insuranceService.removeInsuranceFromPatient(1L);
        System.out.println(patient);
    }

    @Test
    public void testCreateAppointment() {
        Appointment appointment = Appointment.builder()
                .appointmentDate(LocalDateTime.of(2026,1, 30, 14, 0, 0))
                .reason("Cancer")
                .build();
        var updatedAppointment = appointmentService.createAppointment(appointment, 2L, 1L);
        System.out.println(updatedAppointment);

        patientService.deletePatient(2L);
    }
}
