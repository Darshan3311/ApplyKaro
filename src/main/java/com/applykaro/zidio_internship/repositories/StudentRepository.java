package com.applykaro.zidio_internship.repositories;

import com.applykaro.zidio_internship.entities.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Primary Lookup Methods
    Optional<Student> findByEmail(String email);
    Optional<Student> findById(Long id);
    Optional<Student> findByFirstNameAndMiddleNameAndLastName(String firstName, String middleName, String lastName);
    Optional<Student> findByPhoneNumber(String phoneNumber);

    // Filter/Search Oriented Methods
    List<Student> findByFirstNameContainingIgnoreCase(String firstName);
    List<Student> findByLastNameContainingIgnoreCase(String lastName);
    List<Student> findByCityIgnoreCase(String city);
    List<Student> findByStateIgnoreCase(String state);
    List<Student> findByCountryIgnoreCase(String country);
    List<Student> findByQualificationIgnoreCase(String qualification);

    // Combined Filters (for advanced search)
    List<Student> findByCityAndQualificationAllIgnoreCase(String city, String qualification);
    List<Student> findByStateAndQualificationAllIgnoreCase(String state, String qualification);
    List<Student> findByCountryAndStateAllIgnoreCase(String country, String state);

    // New Search Methods
    Page<Student> findBySkillsContainingIgnoreCase(String skill, Pageable pageable);
    Page<Student> findByCgpaGreaterThanEqual(Double cgpa, Pageable pageable);
}