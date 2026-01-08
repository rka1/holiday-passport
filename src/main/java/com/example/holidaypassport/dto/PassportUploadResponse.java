package com.example.holidaypassport.dto;

public class PassportUploadResponse {
    
    private String message;
    private String fileName;
    private String filePath;
    private String userName;

    public PassportUploadResponse() {}

    public PassportUploadResponse(String message, String fileName, String filePath,String userName) {
        this.message = message;
        this.fileName = fileName;
        this.filePath = filePath;
        this.userName=userName;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
    public void setUserName(String userName)
    {
        this.userName=userName;	
    }
    public String getUserName()
    {
    	return userName;
    }
}