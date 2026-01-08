package com.example.holidaypassport.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "passport")
public class Passport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userName;

    private String passportNumber;

    private String fileName;

    private String filePath;

    public Passport() {}

    public Passport(String userName, String passportNumber, String fileName, String filePath) {
        this.userName = userName;
        this.passportNumber = passportNumber;
        this.fileName = fileName;
        this.filePath = filePath;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public String getUserName() { return userName; }
    public String getPassportNumber() { return passportNumber; }
    public String getFileName() { return fileName; }
    public String getFilePath() { return filePath; }

    public void setId(Long id) { this.id = id; }
    public void setUserName(String userName) { this.userName = userName; }
    public void setPassportNumber(String passportNumber) { this.passportNumber = passportNumber; }
    public void setFileName(String fileName) { this.fileName = fileName; }
    public void setFilePath(String filePath) { this.filePath = filePath; }
}
