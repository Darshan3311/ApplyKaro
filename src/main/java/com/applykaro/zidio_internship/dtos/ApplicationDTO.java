package com.applykaro.zidio_internship.dtos;


import com.applykaro.zidio_internship.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ApplicationDTO {
    public Long id;
    public Long studentId;
    public String resumeUrl;
    public Status status;
    public Date appliedDate;


}

