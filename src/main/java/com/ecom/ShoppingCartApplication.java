package com.ecom;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.ecom.model.UserDtls;
import com.ecom.repository.UserRepository;

@SpringBootApplication
@EntityScan(basePackages = "com.ecom.model")
public class ShoppingCartApplication {

	
	public static void main(String[] args) {
		SpringApplication.run(ShoppingCartApplication.class, args);
	}
	
	@Bean
	CommandLineRunner createAdmin(UserRepository userRepo, PasswordEncoder encoder) {
	    return args -> {
	        if(userRepo.findByEmail("admin@gmail.com") == null){
	            UserDtls admin = new UserDtls();
	            admin.setName("Admin");
	            admin.setEmail("admin@gmail.com");
	            admin.setPassword(encoder.encode("1234"));
	            admin.setRole("ROLE_ADMIN");
	            admin.setIsEnable(true);
	            admin.setAccountNonLocked(true);
	            userRepo.save(admin);
	        }
	    };
	}

}
