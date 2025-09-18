package com.TeamHealthCare.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.TeamHealthCare.entity.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {}
