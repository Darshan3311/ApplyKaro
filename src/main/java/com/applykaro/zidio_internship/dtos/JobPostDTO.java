package com.applykaro.zidio_internship.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobPostDTO {
    public Long id;
    public String Title;
    public String jobDescription;
    public String jobLocation;
    public String jobType;
    public String companyName;
    public String postedByEmail;
    public Date postedDate;
}
