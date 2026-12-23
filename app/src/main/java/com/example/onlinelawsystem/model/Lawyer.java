package com.example.onlinelawsystem.model;

public class Lawyer {
    private String id;
    private String name;
    private String specialization;
    private int experienceYears;
    private double rating;
    private double consultationFee;
    private String location;
    private String bio;
    private String phone;
    private String email;
    private boolean available;

    public Lawyer(String id, String name, String specialization, int experienceYears,
                  double rating, double consultationFee, String location, String bio,
                  String phone, String email, boolean available) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.experienceYears = experienceYears;
        this.rating = rating;
        this.consultationFee = consultationFee;
        this.location = location;
        this.bio = bio;
        this.phone = phone;
        this.email = email;
        this.available = available;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public int getExperienceYears() { return experienceYears; }
    public double getRating() { return rating; }
    public double getConsultationFee() { return consultationFee; }
    public String getLocation() { return location; }
    public String getBio() { return bio; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public boolean isAvailable() { return available; }
}
