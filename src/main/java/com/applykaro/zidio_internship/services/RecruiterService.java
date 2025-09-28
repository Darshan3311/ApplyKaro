package com.applykaro.zidio_internship.services;

import com.applykaro.zidio_internship.dtos.RecruiterDTO;
import com.applykaro.zidio_internship.entities.Recruiter;
import com.applykaro.zidio_internship.repositories.RecruiterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RecruiterService {

    @Autowired
    private RecruiterRepository recruiterRepository;

    public RecruiterDTO createOrUpdateRecruiter(RecruiterDTO dto) {
        Recruiter recruiter = mapToEntity(dto);
        Recruiter saved = recruiterRepository.save(recruiter);
        return mapToDTO(saved);
    }

    public RecruiterDTO getByEmail(String email) {
        Recruiter recruiter = recruiterRepository.findRecruiterByEmail(email)
                .orElseThrow(() -> new RuntimeException("Recruiter not found with email: " + email));
        return mapToDTO(recruiter);
    }

    public RecruiterDTO getByFullName(String firstName, String middleName, String lastName) {
        Recruiter recruiter = recruiterRepository
                .findRecruiterByFirstNameAndMiddleNameAndLastName(firstName, middleName, lastName)
                .orElseThrow(() -> new RuntimeException("Recruiter not found with name: " + firstName + " " + middleName + " " + lastName));
        return mapToDTO(recruiter);
    }

    public RecruiterDTO getByDesignation(String designation) {
        Recruiter recruiter = recruiterRepository.findRecruiterByDesignation(designation)
                .orElseThrow(() -> new RuntimeException("Recruiter not found with designation: " + designation));
        return mapToDTO(recruiter);
    }

    public RecruiterDTO getByCompanyName(String companyName) {
        Recruiter recruiter = recruiterRepository.findRecruiterByCompanyName(companyName)
                .orElseThrow(() -> new RuntimeException("Recruiter not found with company name: " + companyName));
        return mapToDTO(recruiter);
    }

    public RecruiterDTO getByCompanyWebsite(String companyWebsite) {
        Recruiter recruiter = recruiterRepository.findRecruiterByCompanyWebsite(companyWebsite)
                .orElseThrow(() -> new RuntimeException("Recruiter not found with company website: " + companyWebsite));
        return mapToDTO(recruiter);
    }

    // =======================
    // DTO <-> Entity Mappers
    // =======================

    private RecruiterDTO mapToDTO(Recruiter recruiter) {
        return RecruiterDTO.builder()
                .id(recruiter.getId())
                .firstName(recruiter.getFirstName())
                .middleName(recruiter.getMiddleName())
                .lastName(recruiter.getLastName())
                .email(recruiter.getEmail())
                .phoneNumber(recruiter.getPhoneNumber())
                .companyName(recruiter.getCompanyName())
                .companyWebsite(recruiter.getCompanyWebsite())
                .companyAddress(recruiter.getCompanyAddress())
                .designation(recruiter.getDesignation())
                .linkedInProfile(recruiter.getLinkedInProfile())
                .address(recruiter.getAddress())
                .build();
    }

    private Recruiter mapToEntity(RecruiterDTO dto) {
        Recruiter recruiter = new Recruiter();
        recruiter.setId(dto.getId());
        recruiter.setFirstName(dto.getFirstName());
        recruiter.setMiddleName(dto.getMiddleName());
        recruiter.setLastName(dto.getLastName());
        recruiter.setEmail(dto.getEmail());
        recruiter.setPhoneNumber(dto.getPhoneNumber());
        recruiter.setCompanyName(dto.getCompanyName());
        recruiter.setCompanyWebsite(dto.getCompanyWebsite());
        recruiter.setCompanyAddress(dto.getCompanyAddress());
        recruiter.setDesignation(dto.getDesignation());
        recruiter.setLinkedInProfile(dto.getLinkedInProfile());
        recruiter.setAddress(dto.getAddress());
        return recruiter;
    }
}
