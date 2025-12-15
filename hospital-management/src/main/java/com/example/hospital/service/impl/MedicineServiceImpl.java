package com.example.hospital.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.example.hospital.repository.MedicineRepository;
import com.example.hospital.entity.Medicine;
import com.example.hospital.service.MedicineService;

@Service
public class MedicineServiceImpl implements MedicineService {

    private final MedicineRepository repository;

    public MedicineServiceImpl(MedicineRepository repository) {
        this.repository = repository;
    }

    @Override
    public Medicine save(Medicine obj) {
        return repository.save(obj);
    }

    @Override
    public List<Medicine> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Medicine> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
