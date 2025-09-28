package com.applykaro.zidio_internship.dtos;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AnalyticsResponseDTO {

    public Long totalStudents;
    public Long totalRecruiters;
    public Long totalJobPosts;
    public Long totalApplications;
    public Long Auth;
    public Long totalAdmins;
    public Long totalFileupload;
    public Long totalEmails;
}
