package com.example.onlinelawsystem.model;

public class CaseRequest {
    private final String id;
    private final String title;
    private final String category;
    private final String description;
    private final String clientName;
    private final String clientPhone;
    private String status; // Pending, In Review, Scheduled, Resolved
    private final String date;
    private String assignedLawyer;

    public CaseRequest(String id, String title, String category, String description,
                       String clientName, String clientPhone, String status,
                       String date, String assignedLawyer) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.description = description;
        this.clientName = clientName;
        this.clientPhone = clientPhone;
        this.status = status;
        this.date = date;
        this.assignedLawyer = assignedLawyer;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public String getClientName() { return clientName; }
    public String getClientPhone() { return clientPhone; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getDate() { return date; }
    public String getAssignedLawyer() { return assignedLawyer; }
    public void setAssignedLawyer(String assignedLawyer) { this.assignedLawyer = assignedLawyer; }
}
