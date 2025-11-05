package com.dev;

import com.dev.entitiy.Appointment;
import com.dev.entitiy.Insurance;
import com.dev.entitiy.Patient;
import com.dev.service.AppointmentService;
import com.dev.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTest {

    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void testInsurance(){
        Insurance insurance = new Insurance();
        insurance.setPolicyNumber("HDFC_1234");
        insurance.setProvider("HDFC");
        insurance.setValidUntil(LocalDate.of(2030,12,12));

        Patient patient = insuranceService.assignInsuranceToPatient(insurance,1L);
        System.out.println("Patient Insurance:" + patient);

       var patientWithNoAssociation =   insuranceService.disassociateInsuranceFromPatient(patient.getId());
        System.out.println("patientWithNoAssociation: " + patientWithNoAssociation );
    }

    @Test
    public void testCreateAppointment(){
        Appointment appointment = new Appointment();

        appointment.setAppointmentTime(LocalDateTime.of(2025,11,1,14,23));
        appointment.setReason("Cancer");
        var newAppointment = appointmentService.createNewAppointment(appointment,1L,2L);

        System.out.println(newAppointment);

        var updatedAppointment = appointmentService.reassignAppointmentToAnotherDoctor(newAppointment.getId(),3L);
        System.out.println("updatedAppointment: " + updatedAppointment);

    }

}
