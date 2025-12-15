package com.example.hospital.service;

import java.util.List;
import java.util.Optional;

import com.example.hospital.entity.Department;

public interface DepartmentService {
    Department save(Department obj);
    List<Department> findAll();
    Optional<Department> findById(Long id);
    void deleteById(Long id);
}
