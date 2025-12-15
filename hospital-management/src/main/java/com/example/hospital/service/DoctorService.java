package com.example.hospital.service;

import java.util.List;
import java.util.Optional;

import com.example.hospital.entity.Doctor;

public interface DoctorService {
    Doctor save(Doctor obj);
    List<Doctor> findAll();
    Optional<Doctor> findById(Long id);
    void deleteById(Long id);
}
