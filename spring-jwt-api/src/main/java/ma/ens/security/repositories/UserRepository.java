package ma.ens.security.repositories;

import ma.ens.security.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional; // <--- Import important

public interface UserRepository extends JpaRepository<User, Long> {
  // Changez "User" par "Optional<User>" ici :
  Optional<User> findByUsername(String username);
}