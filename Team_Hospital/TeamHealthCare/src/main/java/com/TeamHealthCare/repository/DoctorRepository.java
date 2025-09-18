package com.TeamHealthCare.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.TeamHealthCare.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {}
