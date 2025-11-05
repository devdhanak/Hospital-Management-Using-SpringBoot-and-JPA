package com.dev.repository;

import com.dev.entitiy.Patient;
import com.dev.entitiy.type.BloodGroupTypes;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public interface PatientRepository extends JpaRepository<Patient,Long> {
    // how it can run magically ?
    // Ans -> this is call JPA query method , there is a way to write this method
    // like , findBy -> means you have to find something
    // and Name -> means you have to find something using the name field
    // (but this name field should be same in your entity class)
    // total -> findByName -> means find the record using the name field
    Patient findByName(String name);
    Patient findByEmail(String email);
    List<Patient> findByBirthDateBetween(LocalDate startDate,LocalDate endDate);
    List<Patient>findByNameContaining(String name);
    List<Patient>findByNameContainingOrderByIdDesc(String name);

    // JPQL
    @Query("SELECT p FROM Patient p WHERE p.bloodGroup = ?1")
    List<Patient> findByBloodGroup(@Param("bloodGroup") BloodGroupTypes bloodGroup);

    @Query("SELECT p FROM Patient p WHERE p.birthDate > :birthDate") // directly add the verialble
    List<Patient> findByBornAfterDate(@Param("birthDate")LocalDate birthDate);

//    @Query("SELECT p.blood_group Count(p) from Patient p group by p.blood_group")
//    List<Object[]> countEachBloodGroupType();

    // Native Query
    @Query(value = "select * from patient",nativeQuery = true)
    Page<Patient> findAllPatient(Pageable pageable); // adding pagination

    @Transactional
    @Modifying // this annotation is required to whenever we update or modifying the data
    @Query("update Patient p SET p.name = :name where p.id = :id")
    int updateNameWithId(@Param("name") String name,@Param("id") Long id);

    // custom query
    // @Query("SELECT p FROM Patient p LEFT JOIN FETCH p.appointments a LEFT JOIN FETCH a.doctor ")
    @Query("SELECT p FROM Patient p LEFT JOIN FETCH p.appointments")
    List<Patient> findAllPatientsWithAppointment();


}

