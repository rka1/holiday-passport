package com.example.holidaypassport.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.holidaypassport.dto.PassportUploadResponse;
import com.example.holidaypassport.entity.Passport;
import com.example.holidaypassport.service.PassportService;

@RestController
@RequestMapping("/api/passport")
public class PassportController {

    private final PassportService service;

    public PassportController(PassportService service) {
        this.service = service;
    }

//    @PostMapping("/upload")
//    public ResponseEntity<Passport> uploadPassport(
//            @RequestParam String userName,
//            @RequestParam String passportNumber,
//            @RequestParam MultipartFile file) {
//
//        Passport passport = service.uploadPassport(userName, passportNumber, file);
//        return ResponseEntity.ok(passport);
//    }
    @PostMapping("/upload")
    public ResponseEntity<PassportUploadResponse> uploadPassport(
            @RequestParam String userName,
            @RequestParam String passportNumber,
            @RequestParam MultipartFile file) {

        Passport passport = service.uploadPassport(userName, passportNumber, file);

        PassportUploadResponse response =
                new PassportUploadResponse(
                        "Passport uploaded successfully",
                        passport.getFileName(),
                        passport.getFilePath(),
                        passport.getUserName()
                );

        return ResponseEntity.ok(response);
    }
}