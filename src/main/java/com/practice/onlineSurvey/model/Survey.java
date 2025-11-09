package com.practice.onlineSurvey.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Survey {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private double serviceRating;
    private double overallExperience;
    private String optionalFeedback;

    public Survey() {

    }

    public Survey(String name, String email, double serviceRating, double overallExperience, String optionalFeedback) {
        this.name = name;
        this.email = email;
        this.serviceRating = serviceRating;
        this.overallExperience = overallExperience;
        this.optionalFeedback = optionalFeedback;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getServiceRating() {
        return serviceRating;
    }

    public void setServiceRating(double serviceRating) {
        this.serviceRating = serviceRating;
    }

    public double getOverallExperience() {
        return overallExperience;
    }

    public void setOverallExperience(double overallExperience) {
        this.overallExperience = overallExperience;
    }

    public String getOptionalFeedback() {
        return optionalFeedback;
    }

    public void setOptionalFeedback(String optionalFeedback) {
        this.optionalFeedback = optionalFeedback;
    }

    @Override
    public String toString() {
        return "New Survey{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", serviceRating=" + serviceRating +
                ", overallExperience=" + overallExperience +
                ", optionalFeedback='" + optionalFeedback + '\'' +
                '}';
    }
}
