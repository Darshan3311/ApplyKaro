package com.applykaro.zidio_internship.services;
import com.applykaro.zidio_internship.dtos.JobPostDTO;
import com.applykaro.zidio_internship.entities.JobPost;
import com.applykaro.zidio_internship.repositories.JobPostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobPostService {

    @Autowired
    private JobPostRepository jobPostRepository;

    public JobPostDTO postJob(JobPostDTO jobPostDTO) {
        JobPost jobPost = new JobPost(
                jobPostDTO.id,
                jobPostDTO.Title,
                jobPostDTO.jobDescription,
                jobPostDTO.jobLocation,
                jobPostDTO.jobType,
                jobPostDTO.companyName,
                jobPostDTO.postedByEmail,
                jobPostDTO.postedDate

        );

        JobPost saved = jobPostRepository.save(jobPost);
        return mapToDTO(saved);

    }


    public List<JobPostDTO> getByPostedByEmail(String email) {
        return jobPostRepository.findByPostedByEmail(email).stream().map(this::mapToDTO).collect(Collectors.toList());
    }


    public List<JobPostDTO> getJobByTitle(String jobTitle) {
        return jobPostRepository.findByJobTitle(jobTitle).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public List<JobPostDTO> getJobByJobDescription(String jobDescription) {
        return jobPostRepository.findByJobDescription(jobDescription).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public List<JobPostDTO> getJobByJobLocation(String jobLocation) {
        return jobPostRepository.findByJobLocation(jobLocation).stream().map(this::mapToDTO).collect(Collectors.toList());
    }
    public List<JobPostDTO> getJobByJobType(String jobType) {
        return jobPostRepository.findByJobType(jobType).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public List<JobPostDTO> getJobByCompanyName(String companyName) {
        return jobPostRepository.findByCompanyName(companyName).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public List<JobPostDTO> getJobByJobDescriptionAndJobType(String jobDescription, String jobType) {
        return jobPostRepository.findByJobDescriptionAndJobType(jobDescription, jobType).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public List<JobPostDTO> getJobByJobDescriptionAndJobLocation(String jobDescription, String jobLocation) {
        return jobPostRepository.findByJobDescriptionAndJobLocation(jobDescription, jobLocation).stream().map(this::mapToDTO).collect(Collectors.toList());

    }




    private JobPostDTO mapToDTO(JobPost jobPost) {
        return new JobPostDTO(
                jobPost.getId(),
                jobPost.getJobTitle(),
                jobPost.getJobDescription(),
                jobPost.getJobLocation(),
                jobPost.getJobType(),
                jobPost.getCompanyName(),
                jobPost.getPostedByEmail(),
                jobPost.getPostedDate()

        );
    }


}
