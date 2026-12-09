package jar.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.stereotype.Repository;

import jakarta.persistence.LockModeType;
import jar.domain.Transaction;

@Repository
public interface ITransactionRepository extends JpaRepository<Transaction, Long>{
	
	
	List<Transaction> findByFromAccountIdOrToAccountIdOrderByCreatedAtDesc
		(Long fromAccountId, Long toAccountId);
	
}
