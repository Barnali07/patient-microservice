/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Patient.Microservice.pmcservice;

/**
 *
 * @author hp
 */

import com.Patient.Microservice.pmcmodel.Patient;
import com.Patient.Microservice.pmcrepository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    @Autowired
    private PatientRepository repository;

    public List<Patient> getAllPatients() {
        return repository.findAll();
    }

    public Patient getPatientById(String id) {
        return repository.findById(id).orElse(null);
    }

    public Patient addPatient(Patient patient) {
        return repository.save(patient);
    }

    public Patient updatePatient(String id, Patient patient) {
        patient.setId(id);
        return repository.save(patient);
    }

    public void deletePatient(String id) {
        repository.deleteById(id);
    }
}

