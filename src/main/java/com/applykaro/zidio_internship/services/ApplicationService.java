package com.applykaro.zidio_internship.services;


import com.applykaro.zidio_internship.dtos.ApplicationDTO;
import com.applykaro.zidio_internship.entities.Application;
import com.applykaro.zidio_internship.enums.Status;
import com.applykaro.zidio_internship.repositories.ApplicationRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    public ApplicationDTO apply(ApplicationDTO applicationDTO){
        Application application = new Application();
        application.setId(applicationDTO.id);
        application.setStudentId(applicationDTO.studentId);
        application.setResumeUrl(applicationDTO.resumeUrl);
        application.setStatus(applicationDTO.status);
        application.setAppliedDate(applicationDTO.appliedDate);

        Application savedApplication = applicationRepository.save(application);
        return new ApplicationDTO(savedApplication.getId(),savedApplication.getStudentId(),savedApplication.getResumeUrl(),savedApplication.getStatus(),savedApplication.getAppliedDate());
    }
    public List<ApplicationDTO> getApplicationsByStudentId(Long studentId){
        return applicationRepository.findApplicationByStudentId(studentId).stream().map(application -> new ApplicationDTO(application.getId(),application.getStudentId(),application
                .getResumeUrl(),application.getStatus(),application.getAppliedDate())).collect(Collectors.toList());

    }

    public List<ApplicationDTO> getApplicationsByJobId(Long jobId){
        return applicationRepository.findApplicationByJobId(jobId).stream().map(application -> new ApplicationDTO(application.getId(),application.getStudentId(),application
                .getResumeUrl(),application.getStatus(),application.getAppliedDate())).collect(Collectors.toList());
    }

    public void updateStatus(Long id, Status status){
        Application application= applicationRepository.findById(id).orElseThrow(()->new RuntimeException("Application not found"));
        application.setStatus(status);
        applicationRepository.save(application);
    }

}

