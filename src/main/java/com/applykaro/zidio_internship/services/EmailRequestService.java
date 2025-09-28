package com.applykaro.zidio_internship.services;

import com.applykaro.zidio_internship.dtos.EmailRequestDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailRequestService {

    private static final Logger logger= LoggerFactory.getLogger(EmailRequestService.class);

//    @Autowired
//    private JavaMailSender mailSender;

    @Autowired
    private JavaMailSender mailSender;

    public void sendEmail(EmailRequestDTO emailRequestDTO){
        try {
            SimpleMailMessage mailMessage = new SimpleMailMessage();
            mailMessage.setTo(emailRequestDTO.to);
            mailMessage.setSubject(emailRequestDTO.subject);
            mailMessage.setText(emailRequestDTO.body);

            mailSender.send(mailMessage);

            logger.info("Mail successfully sent to : {}", emailRequestDTO.to);
        }catch (MailException e){
            logger.error("Email sending failed to: {}", emailRequestDTO.to,e);
            throw new RuntimeException("Failed to send mail: "+e.getMessage());
        }
    }
}