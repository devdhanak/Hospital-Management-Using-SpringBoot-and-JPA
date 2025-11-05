package com.dev.service;

import com.dev.entitiy.Appointment;
import com.dev.entitiy.Doctor;
import com.dev.entitiy.Patient;
import com.dev.repository.AppointmentRepository;
import com.dev.repository.DoctorRepository;
import com.dev.repository.PatientRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    public AppointmentService(AppointmentRepository appointmentRepository, DoctorRepository doctorRepository, PatientRepository patientRepository) {
        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
    }

    @Transactional
    public Appointment createNewAppointment(Appointment appointment, Long doctorId, Long patientId){

        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        if(appointment.getId() != null){
            throw new IllegalArgumentException("Appointment should not have id");
        }
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        patient.getAppointments().add(appointment); // bidirectional consistency

        return  appointmentRepository.save(appointment);


    }
    @Transactional
    public Appointment reassignAppointmentToAnotherDoctor(Long appointmentId,Long doctorId){

        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        doctor.getAppointments().add(appointment); // bidirectional consistency

        appointment.setDoctor(doctor);
        return appointment;

    }


}
