package com.github.Clementol.hostpital_management.repository;

import com.github.Clementol.hostpital_management.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}
