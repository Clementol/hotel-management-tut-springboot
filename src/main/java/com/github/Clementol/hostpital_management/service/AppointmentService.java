package com.github.Clementol.hostpital_management.service;

import com.github.Clementol.hostpital_management.entity.Appointment;
import com.github.Clementol.hostpital_management.entity.Doctor;
import com.github.Clementol.hostpital_management.entity.Patient;
import com.github.Clementol.hostpital_management.repository.AppointmentRepository;
import com.github.Clementol.hostpital_management.repository.DoctorRepository;
import com.github.Clementol.hostpital_management.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Appointment createAppointment(Appointment appointment, Long patientId, Long doctorId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointmentRepository.save(appointment);
        return appointment;
    }
}
