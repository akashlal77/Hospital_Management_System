package com.example.hospital.service;

import java.util.List;
import java.util.Optional;

import com.example.hospital.entity.Patient;

public interface PatientService {
    Patient save(Patient obj);
    List<Patient> findAll();
    Optional<Patient> findById(Long id);
    void deleteById(Long id);
}
