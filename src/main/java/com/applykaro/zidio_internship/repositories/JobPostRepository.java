package com.applykaro.zidio_internship.repositories;

import com.applykaro.zidio_internship.entities.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobPostRepository extends JpaRepository<JobPost, Integer> {
    List<JobPost> findByJobDescription(String jobDescription);
    List<JobPost> findByJobLocation(String jobLocation);
    List<JobPost> findByJobType(String jobType);
    List<JobPost> findByCompanyName(String companyName);
    List<JobPost> findByPostedByEmail(String postedByEmail);
    List<JobPost> findByJobTitle(String jobTitle);
    List<JobPost> findByJobDescriptionAndJobLocation(String jobDescription, String jobLocation);
    List<JobPost> findByJobDescriptionAndJobType(String jobDescription, String jobType);


}
