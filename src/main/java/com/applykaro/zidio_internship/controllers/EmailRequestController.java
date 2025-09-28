package com.applykaro.zidio_internship.controllers;


import com.applykaro.zidio_internship.dtos.EmailRequestDTO;
import com.applykaro.zidio_internship.services.EmailRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notify")
public class EmailRequestController {

    @Autowired
    private EmailRequestService emailRequestService;

    @PostMapping("/send")
    public ResponseEntity<String> sendEmail(@RequestBody EmailRequestDTO emailRequestDTO){
        emailRequestService.sendEmail(emailRequestDTO);
        return ResponseEntity.ok().body("Email sent Successfully");

    }


}
