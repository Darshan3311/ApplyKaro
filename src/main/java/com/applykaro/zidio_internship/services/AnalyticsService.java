package com.applykaro.zidio_internship.services;

import com.applykaro.zidio_internship.dtos.AnalyticsResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AnalyticsService {

    private final RestTemplate restTemplate;

    public AnalyticsService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public AnalyticsResponseDTO collectData() {
        try {
            Long students = restTemplate.getForObject("http://student-service/internal/count", Long.class);
            Long recruiters = restTemplate.getForObject("http://recruiter-service/internal/count", Long.class);
            Long jobPosts = restTemplate.getForObject("http://jobPost-service/internal/count", Long.class);
            Long applications = restTemplate.getForObject("http://application-service/internal/count", Long.class); // corrected
            Long auth = restTemplate.getForObject("http://auth-service/internal/count", Long.class);
            Long admins = restTemplate.getForObject("http://admin-service/internal/count", Long.class);
            Long email = restTemplate.getForObject("http://email-service/internal/count", Long.class);
            Long fileUpload = restTemplate.getForObject("http://fileupload-service/internal/count", Long.class); // corrected if needed

            return new AnalyticsResponseDTO(students, recruiters, jobPosts, applications,auth, admins, email, fileUpload);

        } catch (Exception e) {
            // Optionally log or handle exceptions here
            throw new RuntimeException("Error while fetching analytics data: " + e.getMessage());
        }
    }
}
