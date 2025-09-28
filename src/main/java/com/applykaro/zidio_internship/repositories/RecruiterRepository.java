package com.applykaro.zidio_internship.repositories;

import com.applykaro.zidio_internship.entities.Recruiter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

//@Repository
@Repository
public interface RecruiterRepository extends JpaRepository<Recruiter, Long> {
    Optional<Recruiter> findRecruiterByEmail(String email);

    Optional<Recruiter> findRecruiterByFirstNameAndMiddleNameAndLastName(String firstName, String middleName, String lastName);
    //    Optional<Recruiter> findRecruiterByPhoneNumber(String phoneNumber);
    Optional<Recruiter> findRecruiterByDesignation(String designation);
    Optional<Recruiter> findRecruiterByCompanyName(String companyName);
    Optional<Recruiter> findRecruiterByCompanyWebsite(String companyWebsite);

}
