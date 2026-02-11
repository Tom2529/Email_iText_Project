package com.synergistics.emailpdf.entity;

public class Ticket {

    private Long id;
    private String title;
    private String description;
    private Long createdBy;
    private Long assignee;
    private String priority;
    private String status;
    private String creationDate;
    private String category;
    private String fileAttachmentPath;
    private String userEmail;

    public String getUserEmail() {
		return userEmail;
	}

	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}

	// Default constructor (needed for JSON deserialization)
    public Ticket() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Long getCreatedBy() { return createdBy; }
    public void setCreatedBy(Long createdBy) { this.createdBy = createdBy; }

    public Long getAssignee() { return assignee; }
    public void setAssignee(Long assignee) { this.assignee = assignee; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getCreationDate() { return creationDate; }
    public void setCreationDate(String creationDate) { this.creationDate = creationDate; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getFileAttachmentPath() { return fileAttachmentPath; }
    public void setFileAttachmentPath(String fileAttachmentPath) { this.fileAttachmentPath = fileAttachmentPath; }
}
