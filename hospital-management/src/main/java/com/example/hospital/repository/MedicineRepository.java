package com.example.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hospital.entity.Medicine;

public interface MedicineRepository extends JpaRepository<Medicine, Long> {
}
