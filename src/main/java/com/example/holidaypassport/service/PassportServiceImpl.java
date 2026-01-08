package com.example.holidaypassport.service;

import java.io.File;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.holidaypassport.entity.Passport;
import com.example.holidaypassport.repository.PassportRepository;

@Service
public class PassportServiceImpl implements PassportService {

    private static final Logger logger = LoggerFactory.getLogger(PassportServiceImpl.class);

    @Value("${passport.upload.dir}")
    private String uploadDir;

    private final PassportRepository repository;

    public PassportServiceImpl(PassportRepository repository) {
        this.repository = repository;
    }

//    @Override
//    public Passport uploadPassport(String userName, String passportNumber, MultipartFile file) {
//
//        try {
//            File dir = new File(uploadDir);
//            if (!dir.exists()) {
//                dir.mkdirs();
//            }
//
//            String filePath = uploadDir + "/" + file.getOriginalFilename();
//            file.transferTo(new File(filePath));
//
//            Passport passport = new Passport(
//                    userName,
//                    passportNumber,
//                    file.getOriginalFilename(),
//                    filePath
//            );
//
//            logger.info("Passport uploaded successfully for user: {}", userName);
//
//            return repository.save(passport);
//
//        } catch (Exception e) {
//            logger.error("Error uploading passport", e);
//            throw new RuntimeException("Passport upload failed");
//        }
//    }
    @Override
    public Passport uploadPassport(String userName, String passportNumber, MultipartFile file) {
        try {
            File folder = new File(uploadDir);
            if (!folder.exists()) {
                folder.mkdirs();
            }

            String fullPath = uploadDir + File.separator + file.getOriginalFilename();
            file.transferTo(new File(fullPath));

            Passport passport = new Passport(
                    userName,
                    passportNumber,
                    file.getOriginalFilename(),
                    fullPath
            );

            return repository.save(passport);

        } catch (Exception e) {
            throw new RuntimeException("Passport upload failed");
        }
    }
}