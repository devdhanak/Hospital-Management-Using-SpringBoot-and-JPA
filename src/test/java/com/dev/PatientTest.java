package com.dev;

import com.dev.entitiy.Patient;
import com.dev.repository.PatientRepository;
import com.dev.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientTest {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository(){
//        List<Patient>list = patientRepository.findAll();
        List<Patient>list = patientRepository.findAllPatientsWithAppointment();
        for(Patient p:list){
            System.out.println(p);
        }

    }
    @Test
    public void TestTransaction(){
        patientService.findByName("Aarav Sharma");

    }

}
