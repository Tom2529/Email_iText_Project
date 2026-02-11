package com.synergistics.emailpdf.repository;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import org.springframework.stereotype.Repository;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.synergistics.emailpdf.entity.Ticket;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;

import com.itextpdf.text.Phrase;

@Repository
public class EmailPdfRepository {
	
	 private final JavaMailSender emailSender;
	 
	 public EmailPdfRepository(JavaMailSender emailSender) {
		 this.emailSender = emailSender;
	 }
	
	public String generateAndSavePdf(String content, String path) throws IOException{
		//Create the PDf and open it to enter content
		Document document = new Document();		
		try(FileOutputStream fos = new FileOutputStream(path)) {
			PdfWriter.getInstance(document, fos);
			document.open();
			//adding content		
			document.add(new Paragraph("Dynamic PDF content --- Isaac"));
			document.add(new Paragraph(content));
			//Needed otherwise document shows up as blank
			document.close();
		} catch (DocumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return path;		
	}
	
	/*
	//This method saves to "download" folder
	public byte[] generatePdf(Ticket ticket) {
		//Create the PDf and open it to enter content
		Document document = new Document();		
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		try {
			float[] columnWidths = {1,3,2};
			
			//Creating a custom table
			Font font = new Font(Font.FontFamily.TIMES_ROMAN,12,Font.BOLD,BaseColor.BLUE);
			PdfPTable table = new PdfPTable(columnWidths);
			table.addCell(new Phrase("Header1"));
			table.addCell(new Phrase("Header2"));
			table.addCell(new Phrase("Header3"));
			
			//Create the Pdf file
			PdfWriter.getInstance(document, bos);
			document.open();
			//adding content		
			document.add(new Paragraph("Dynamic PDF content --- Isaac"));
			document.add(new Paragraph(content));
			document.add(table);
			//Needed otherwise document shows up as blank
			document.close();
			
			
		} catch (DocumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//Retrun the byte array
		return bos.toByteArray();
		
	}
	*/
	
	public byte[] generatePdf(Ticket ticket) {
	    Document document = new Document();
	    ByteArrayOutputStream bos = new ByteArrayOutputStream();

	    try {
	        PdfWriter.getInstance(document, bos);
	        document.open();

	        // Title
	        Font titleFont = new Font(Font.FontFamily.TIMES_ROMAN, 16, Font.BOLD, BaseColor.BLUE);
	        Paragraph title = new Paragraph("Ticket Details", titleFont);
	        title.setAlignment(Element.ALIGN_CENTER);
	        title.setSpacingAfter(20);
	        document.add(title);

	        // Create table with 2 columns: Field | Value
	        PdfPTable table = new PdfPTable(2); // 2 columns
	        table.setWidthPercentage(100); // full width
	        table.setSpacingBefore(10f);
	        table.setSpacingAfter(10f);

	        // Optional: set column widths
	        float[] columnWidths = {2f, 4f};
	        table.setWidths(columnWidths);

	        // Font for table header
	        Font headerFont = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD, BaseColor.WHITE);
	        BaseColor headerColor = BaseColor.GRAY;

	        // Helper function to add table rows
	        addTableRow(table, "Ticket ID", ticket.getId() != null ? ticket.getId().toString() : "");
	        addTableRow(table, "Title", ticket.getTitle());
	        addTableRow(table, "Description", ticket.getDescription());
	        addTableRow(table, "Created By (User ID)", ticket.getCreatedBy() != null ? ticket.getCreatedBy().toString() : "");
	        addTableRow(table, "Assignee (User ID)", ticket.getAssignee() != null ? ticket.getAssignee().toString() : "");
	        addTableRow(table, "Priority", ticket.getPriority());
	        addTableRow(table, "Status", ticket.getStatus());
	        addTableRow(table, "Creation Date", ticket.getCreationDate());
	        addTableRow(table, "Category", ticket.getCategory());
	        addTableRow(table, "File Attachment", ticket.getFileAttachmentPath());

	        document.add(table);

	        document.close();
	    } catch (DocumentException e) {
	        e.printStackTrace();
	    }

	    return bos.toByteArray();
	}

	// Helper method to add a row with field name and value
	private void addTableRow(PdfPTable table, String fieldName, String value) {
	    Font fieldFont = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);
	    Font valueFont = new Font(Font.FontFamily.TIMES_ROMAN, 12);

	    PdfPCell cell1 = new PdfPCell(new Phrase(fieldName, fieldFont));
	    cell1.setBackgroundColor(new BaseColor(230, 230, 230)); // light gray for field names
	    cell1.setPadding(5f);

	    PdfPCell cell2 = new PdfPCell(new Phrase(value != null ? value : "", valueFont));
	    cell2.setPadding(5f);

	    table.addCell(cell1);
	    table.addCell(cell2);
	}
	
	public String generateAndSavePdf(Ticket ticket, String path) throws IOException {
	    // Create the PDF document and open it to enter content
	    Document document = new Document();
	    
	    try (FileOutputStream fos = new FileOutputStream(path)) {
	        // Create a PdfWriter instance to write the document to the given file output stream
	        PdfWriter.getInstance(document, fos);
	        
	        // Open the document to begin adding content
	        document.open();

	        // Title (header for the PDF)
	        Font titleFont = new Font(Font.FontFamily.TIMES_ROMAN, 16, Font.BOLD, BaseColor.BLUE);
	        Paragraph title = new Paragraph("Ticket Details", titleFont);
	        title.setAlignment(Element.ALIGN_CENTER);
	        title.setSpacingAfter(20);
	        document.add(title);

	        // Create the table with 2 columns: Field and Value
	        PdfPTable table = new PdfPTable(2); // Two columns: Field, Value
	        table.setWidthPercentage(100); // Full width
	        table.setSpacingBefore(10f);
	        table.setSpacingAfter(10f);

	        // Column widths
	        float[] columnWidths = {2f, 4f}; // Field | Value
	        table.setWidths(columnWidths);

	        // Font for table header (optional)
	        Font headerFont = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD, BaseColor.WHITE);
	        BaseColor headerColor = BaseColor.GRAY;

	        // Helper method to add each row
	        addTableRow(table, "Ticket ID", ticket.getId() != null ? ticket.getId().toString() : "");
	        addTableRow(table, "Title", ticket.getTitle());
	        addTableRow(table, "Description", ticket.getDescription());
	        addTableRow(table, "Created By (User ID)", ticket.getCreatedBy() != null ? ticket.getCreatedBy().toString() : "");
	        addTableRow(table, "Assignee (User ID)", ticket.getAssignee() != null ? ticket.getAssignee().toString() : "");
	        addTableRow(table, "Priority", ticket.getPriority());
	        addTableRow(table, "Status", ticket.getStatus());
	        addTableRow(table, "Creation Date", ticket.getCreationDate());
	        addTableRow(table, "Category", ticket.getCategory());
	        addTableRow(table, "File Attachment", ticket.getFileAttachmentPath());

	        // Add the table to the document
	        document.add(table);

	        // Close the document
	        document.close();

	    } catch (DocumentException e) {
	        e.printStackTrace();
	    }

	    return path; // Return the path where the PDF was saved
	}

		
	public void sendEmailWithAttachment(Ticket ticket, String pdfSavePath) throws IOException,MessagingException {
		
		//File to upload
		//Prepare details for email
		String email = ticket.getUserEmail();
		System.out.println("UserEmail is .... " + email);
		Long id = ticket.getId();
		String description = ticket.getDescription();
		String path = pdfSavePath + "/" + description + id + ".pdf";		
		System.out.println("Attachment name is ... " + path);
		//Calling method to create pdf
		generateAndSavePdf(ticket, path);
		
		//Email process
		try {
			MimeMessage message = emailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(message,true);
			helper.setTo(email);
			helper.setSubject(id + " --- " + description);
			helper.setText("Please review attachment file for details");
			File pdf = new File(path);
			helper.addAttachment(pdf.getName(), pdf);
			emailSender.send(message);	
		}catch(Exception ex) {
			ex.printStackTrace();
		}
			
	}
	
	

}
