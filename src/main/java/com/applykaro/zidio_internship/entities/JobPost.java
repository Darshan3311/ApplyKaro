package com.applykaro.zidio_internship.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Table(name = "jobposts")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobPost {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String jobTitle;
    private String jobDescription;
    private String jobLocation;
    private String jobType;
    private String companyName;
    private String postedByEmail;
    private Date postedDate;
//    private Time postedTime;




}