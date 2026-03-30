package ma.ens.security;

import ma.ens.security.entities.Role;
import ma.ens.security.entities.User;
import ma.ens.security.repositories.RoleRepository;
import ma.ens.security.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@SpringBootApplication
public class SpringJwtApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringJwtApiApplication.class, args);
	}

	@Bean
	CommandLineRunner start(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
		return args -> {
			// 1. Créer le rôle s'il n'existe pas
			if (roleRepository.findByName("ROLE_ADMIN") == null) {
				roleRepository.save(new Role(null, "ROLE_ADMIN"));
			}

			// 2. Créer l'admin s'il n'existe pas
			if (userRepository.findByUsername("admin").isEmpty()) {
				Role adminRole = roleRepository.findByName("ROLE_ADMIN");
				User admin = new User();
				admin.setUsername("admin");
				admin.setPassword(passwordEncoder.encode("1234"));
				admin.setActive(true);
				admin.setRoles(List.of(adminRole)); // Lie le rôle à l'utilisateur

				userRepository.save(admin);
				System.out.println(">>> Installation terminée : admin / 1234");
			}
		};
	}
	}


