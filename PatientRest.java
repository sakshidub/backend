package com.my.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.my.BO.PatientBO;
import com.my.VO.PatientVO;
import com.my.repo.PatientRepository;

import java.util.List;

@RestController
@RequestMapping("/patient")
@CrossOrigin(origins = "http://localhost:3000")
public class PatientRest {

    @Autowired
    private PatientBO patientBO;

    @Autowired
    private PatientRepository patientRepository;

    // POST – Save patient data
    @PostMapping("/UserForm")
    public PatientVO registerPatient(@ModelAttribute PatientVO patientVO) {
        return patientBO.registerPatient(patientVO);
    }

    // ✅ GET – Fetch all patients
    @GetMapping("/all")
    public List<PatientVO> getAllPatients() {
        return patientRepository.findAll();
    }
}
