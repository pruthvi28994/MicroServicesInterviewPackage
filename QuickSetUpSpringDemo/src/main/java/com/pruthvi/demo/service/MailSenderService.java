package com.pruthvi.demo.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MailSenderService {
	
	private final JavaMailSender mailSender;

	@Value("spring.mail.username")
	private String email;
	
	@Async
	public void sendEmail(String to,String subject,String body) {
		try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);
            message.setFrom(email);
            mailSender.send(message);
            System.out.println("Email sent to " + to + " on thread: " + Thread.currentThread().getName());
        } catch (Exception e) {
            System.err.println("Failed to send email: " + e.getMessage());
        }

	}
	
	
}
