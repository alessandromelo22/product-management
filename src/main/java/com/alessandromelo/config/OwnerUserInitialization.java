package com.alessandromelo.config;

import com.alessandromelo.entity.User;
import com.alessandromelo.enums.UserRole;
import com.alessandromelo.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class OwnerUserInitialization implements ApplicationRunner {

    @Value("${OWNER_EMAIL}")
    private String ownerEmail;
    @Value("${OWNER_PASSWORD}")
    private String ownerPassword;

    private static final Logger log = LoggerFactory.getLogger(OwnerUserInitialization.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public OwnerUserInitialization(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {

        if (this.userRepository.existsByRole(UserRole.OWNER)){
            return;
        }

        if(this.ownerEmail.isBlank() || this.ownerPassword.isBlank()){

            log.warn("Seed ignored: OWNER_EMAIL and OWNER_PASSWORD must be defined and non-empty. "
                    + "No OWNER user was created. Set the variables and restart the application.");

            return;
        }

        User owner = new User();
        owner.setuName("OWNER_USER");
        owner.setEmail(ownerEmail);
        owner.setPassword(this.passwordEncoder.encode(ownerPassword));
        owner.setRole(UserRole.OWNER);

        this.userRepository.save(owner);
        log.info("Seed: OWNER_USER created successfully!");
    }
}
