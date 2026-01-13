package com.github.Clementol.hostpital_management.repository;

import com.github.Clementol.hostpital_management.dto.BloodGroupStats;
import com.github.Clementol.hostpital_management.dto.CPatientInfo;
import com.github.Clementol.hostpital_management.dto.IPatientinfo;
import com.github.Clementol.hostpital_management.entity.Patient;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    @Query("select p.id as id, p.name as name, p.email as email from Patient p")
    List<IPatientinfo> getAllPatientInfo();

    @Query("select new com.github.Clementol.hostpital_management.dto.CPatientInfo(p.id, p.name) from Patient p")
    List<CPatientInfo> getAllPatientsInfoConcrete();

    @Query("select new com.github.Clementol.hostpital_management.dto.BloodGroupStats(p.bloodGroup," +
            "COUNT(p)) from Patient p group by p.bloodGroup order by COUNT(p)")
    List<BloodGroupStats> getAllBloodGroupStats();

    @Transactional
    @Modifying
    @Query("UPDATE Patient p set p.name = :name where p.id = :id")
    int updatePatientNameWithId(@Param("name") String name, @Param("id") long id);

    @Query("select p from Patient p LEFT JOIN FETCH p.appointments")
    List<Patient> getAllPatientWithAppointment();
}
