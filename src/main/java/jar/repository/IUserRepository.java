package jar.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import jar.domain.User;

@Repository
public interface IUserRepository extends JpaRepository<User, Long>{
	Optional<User> findByEmail(String email);
}
