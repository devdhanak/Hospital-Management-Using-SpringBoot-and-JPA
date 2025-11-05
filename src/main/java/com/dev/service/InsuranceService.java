package com.dev.service;

import com.dev.entitiy.Appointment;
import com.dev.entitiy.Doctor;
import com.dev.entitiy.Insurance;
import com.dev.entitiy.Patient;
import com.dev.repository.AppointmentRepository;
import com.dev.repository.DoctorRepository;
import com.dev.repository.InsuranceRepository;
import com.dev.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;

    public InsuranceService(InsuranceRepository insuranceRepository, PatientRepository patientRepository,
                            AppointmentRepository appointmentRepository,
                            DoctorRepository doctorRepository) {
        this.insuranceRepository = insuranceRepository;
        this.patientRepository = patientRepository;
        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
    }

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance,Long patientId){
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(()-> new EntityNotFoundException("Patient not found with id: " + patientId ));

        patient.setInsurance(insurance);
        insurance.setPatient(patient); // bidirectional consistence maintained

        return patient;

    }

    @Transactional
    public Patient disassociateInsuranceFromPatient(Long patientId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        patient.setInsurance(null);
        return  patient;
    }







}
