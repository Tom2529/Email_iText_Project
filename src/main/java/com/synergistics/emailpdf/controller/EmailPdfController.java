package com.synergistics.emailpdf.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.synergistics.emailpdf.entity.Ticket;
import com.synergistics.emailpdf.service.EmailPdfService;

@RestController
public class EmailPdfController {
	
	@Value("${pdf.save.path}")
	private String pdfSavePath;
	
	@Autowired
	private EmailPdfService emailPdfService;
	
	@GetMapping("/generateAndSave/{content}")
	public ResponseEntity<String> generateAndSavePdf(@PathVariable String content){
		try {
			System.out.println(content);
			String response = emailPdfService.generateAndSavePdf(content,pdfSavePath + "/demo.pdf");
			//Setting headers for response
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.TEXT_PLAIN);
			return ResponseEntity.ok().headers(headers).body("OK");
		}catch(Exception ex) {
			//Handling exception
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
		
	}
	
		
	@PostMapping("/generateAndDownloadPdf")
	public ResponseEntity<byte[]> generatePdf(@RequestBody Ticket ticket) {
	    try {
	        System.out.println("Generating PDF for ticket: " + ticket);
	        
	        // Call your service with the full ticket object
	        byte[] pdfBytes = emailPdfService.generatePdf(ticket);

	        // Set headers for PDF response
	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_PDF);
	        headers.setContentDispositionFormData("inline", "ticket_" + ticket.getId() + ".pdf");

	        return ResponseEntity.ok()
	                             .headers(headers)
	                             .body(pdfBytes);
	    } catch(Exception ex) {
	        ex.printStackTrace();
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	    }
	}
	
	@PostMapping("/generatePdfAndSendEmail")
	public ResponseEntity<String> generatePdfAndSendEmail(@RequestBody Ticket ticket) {
		try {
			//Path to save the generated PDF file
			String pdfSavePath = "C:/STS/TicketingGateway/EmailSavePDF";
			emailPdfService.generatePdfAndSendEmail(ticket,pdfSavePath);
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.TEXT_PLAIN);
			return ResponseEntity.ok().headers(headers).body("OK");
		}catch(Exception ex) {
			//Handling exception
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
		
	}

	/*
	@GetMapping("/generatePdfAndSendEmail/{content}")
	public ResponseEntity<String> generatePdfAndSendEmail(@PathVariable String content){
		try {
			//Set path
			
			//Calling service to send email
			emailPdfService.generatePdfAndSendEmail(content,"xyz",pdfSavePath);
			//Setting headers for response
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.TEXT_PLAIN);
			return ResponseEntity.ok().headers(headers).body("OK");
			
		}catch(Exception ex) {
			//Handling exception
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}
	*/
	
	

}
