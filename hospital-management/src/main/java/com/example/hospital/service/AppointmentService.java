package com.example.hospital.service;

import java.util.List;
import java.util.Optional;

import com.example.hospital.entity.Appointment;

public interface AppointmentService {
    Appointment save(Appointment obj);
    List<Appointment> findAll();
    Optional<Appointment> findById(Long id);
    void deleteById(Long id);
}
