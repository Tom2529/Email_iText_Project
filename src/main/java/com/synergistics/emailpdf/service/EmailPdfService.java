package com.synergistics.emailpdf.service;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.synergistics.emailpdf.entity.Ticket;
import com.synergistics.emailpdf.repository.EmailPdfRepository;

import jakarta.mail.MessagingException;

@Service
public class EmailPdfService {
	
	@Autowired
	EmailPdfRepository emailPdfRepository;
	
	//Method to save file to custom directory
	public String generateAndSavePdf(String content, String path) throws IOException{
		return emailPdfRepository.generateAndSavePdf(content,path);
	}
	
	public byte[] generatePdf(Ticket ticket) throws IOException{
		return emailPdfRepository.generatePdf(ticket);
	}
	
	//Create PDF and send email functionality
	public void generatePdfAndSendEmail(Ticket ticket,String pdfSavePath) throws IOException,MessagingException{
		
		emailPdfRepository.sendEmailWithAttachment(ticket,pdfSavePath);
		
	}
	
	
	
	

}
