package com.example.hospital.service;

import java.util.List;
import java.util.Optional;

import com.example.hospital.entity.Medicine;

public interface MedicineService {
    Medicine save(Medicine obj);
    List<Medicine> findAll();
    Optional<Medicine> findById(Long id);
    void deleteById(Long id);
}
