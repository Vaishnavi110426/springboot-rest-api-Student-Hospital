package com.example.demo.HospitalRepository;

import com.example.demo.Hospitalentity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}