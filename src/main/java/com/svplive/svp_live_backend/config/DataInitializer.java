package com.svplive.svp_live_backend.config;

import com.svplive.svp_live_backend.entity.EntryLockSetting;
import com.svplive.svp_live_backend.entity.Role;
import com.svplive.svp_live_backend.entity.User;
import com.svplive.svp_live_backend.repository.EntryLockSettingRepository;
import com.svplive.svp_live_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final EntryLockSettingRepository lockRepo;

    @Override
    public void run(String... args) {

        if (userRepository.findByUsername("admin").isEmpty()) {

            User admin = User.builder()
                    .name("System Admin")
                    .username("admin")
                    .password(passwordEncoder.encode("admin123"))
                    .role(Role.ADMIN)
                    .build();

            userRepository.save(admin);
        }
        if (lockRepo.findByFormName("ZIPPER_PRODUCTION").isEmpty()) {
            lockRepo.save(
                    EntryLockSetting.builder()
                            .formName("ZIPPER_PRODUCTION")
                            .lockMinutes(600)
                            .build()
            );
        }

    }
}
