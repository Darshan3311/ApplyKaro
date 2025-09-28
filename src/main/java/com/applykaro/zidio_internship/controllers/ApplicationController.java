package com.applykaro.zidio_internship.controllers;


import com.applykaro.zidio_internship.dtos.ApplicationDTO;
import com.applykaro.zidio_internship.enums.Status;
import com.applykaro.zidio_internship.services.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @PostMapping("/apply")
    public ResponseEntity<ApplicationDTO> applyApplication(@RequestBody ApplicationDTO applicationDTO){
        return ResponseEntity.ok(applicationService.apply(applicationDTO));

    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<ApplicationDTO>> findApplicationByStudentId(@PathVariable Long studentId){
        return ResponseEntity.ok(applicationService.getApplicationsByStudentId(studentId));
    }

    @GetMapping("/job/{jobId}")
    public ResponseEntity<List<ApplicationDTO>> findApplicationsByJobId(@PathVariable Long jobId){
        return ResponseEntity.ok(applicationService.getApplicationsByJobId(jobId));
    }
    @PostMapping("/{id}/status")
    public void updateStatus(@PathVariable Long id, @RequestParam Status status){
        applicationService.updateStatus(id,status);
    }

}


