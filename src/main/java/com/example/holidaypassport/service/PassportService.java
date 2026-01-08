package com.example.holidaypassport.service;

import org.springframework.web.multipart.MultipartFile;
import com.example.holidaypassport.entity.Passport;

public interface PassportService {
    Passport uploadPassport(String userName, String passportNumber, MultipartFile file);
}