package ma.ens.security.repositories;

import ma.ens.security.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
  // Permet de chercher un rôle par son nom (ex: ROLE_ADMIN)
  Role findByName(String name);
}