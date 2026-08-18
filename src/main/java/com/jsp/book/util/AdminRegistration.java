package com.jsp.book.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.jsp.book.entity.User;
import com.jsp.book.repository.UserRepository;

@Component
public class AdminRegistration implements CommandLineRunner {

    private static final Logger log =
            LoggerFactory.getLogger(AdminRegistration.class);

    @Value("${admin.email}")
    private String adminEmail;

    @Value("${admin.password}")
    private String adminPassword;

    private final UserRepository userRepository;

    public AdminRegistration(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) {

        if (userRepository.existsByEmail(adminEmail)) {
            log.info("Admin already exists");
            return;
        }

        User adminUser = new User(
                null,
                "ADMIN",
                adminEmail,
                0L,
                AES.encrypt(adminPassword),
                "ADMIN",
                false
        );

        userRepository.save(adminUser);

        log.info("Admin registration successful");
    }
}