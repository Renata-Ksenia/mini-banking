package jar.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.stereotype.Repository;

import jakarta.persistence.LockModeType;
import jar.domain.Account;

@Repository
public interface IAccountRepository extends JpaRepository<Account, Long>{
	@Lock(LockModeType.PESSIMISTIC_WRITE)
	Optional<Account> findByUserId(Long userId);
	Optional<Account> findByAccountNumber(String accountNumber);
}
