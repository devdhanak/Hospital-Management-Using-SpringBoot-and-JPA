package com.dev.service;

import com.dev.entitiy.Patient;
import com.dev.entitiy.type.BloodGroupTypes;
import com.dev.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Transactional
    public void findByName(String name) {

//        Patient p1 = patientRepository.findByName("Aarav Sharma");
//        Patient p2 = patientRepository.findByEmail("diya.patel@example.com");
//        List<Patient> list = patientRepository.findByNameContaining("Di");
//        List<Patient> list2 = patientRepository.findByNameContainingOrderByIdDesc("Di");
//        System.out.println(p1);
//        System.out.println(p2 );
//        for(Patient p:list){
//            System.out.println(p);
//        }
//        List<Patient> list2 = patientRepository.findByBloodGroup(BloodGroupTypes.O_POSITIVE);
//        List<Patient> list3 = patientRepository.findByBornAfterDate(LocalDate.of(1993,3,15));
       // List<Object[]> list4 = patientRepository.countEachBloodGroupType();

//        for(Object[] objects:list4){
//            System.out.println("By BornAfterDate ");
//            System.out.println(objects[0] + " " +objects[1]);
//        }

        Page<Patient> ls = patientRepository.findAllPatient(PageRequest.of(0,2, Sort.by("name")));
        for(Patient p:ls){
            System.out.println("Patients ");
            System.out.println(p);
        }
//        int affect = patientRepository.updateNameWithId("Arav Sharma",1L);
//        System.out.println("Affected rows: " + affect);

    }


}
