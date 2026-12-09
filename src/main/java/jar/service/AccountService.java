package jar.service;

import java.math.BigDecimal;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import jar.domain.Account;
import jar.domain.User;
import jar.dto.AccountCreateRequest;
import jar.dto.AccountResponse;
import jar.dto.BalanceResponse;
import jar.exception.NotFoundException;
import jar.mapper.AccountMapper;
import jar.repository.IAccountRepository;
import jar.repository.IUserRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final IAccountRepository accountRepository;
    private final IUserRepository userRepository; 
    private final AccountMapper accountMapper;

    @Transactional
    public AccountResponse createAccount(AccountCreateRequest request) {
    	//find user
    	User user = userRepository.findById(request.getUserId())
    	        .orElseThrow(() -> new NotFoundException("User not found"));

    	Account account = accountMapper.toEntity(user); 
        account.setBalance(BigDecimal.ZERO); 
        account.setAccountNumber(generateAccountNumber());
        Account savedAccount = accountRepository.save(account);

        return accountMapper.toResponse(savedAccount);
    }

    private String generateAccountNumber() {
        return "ACC-" + java.util.UUID.randomUUID().toString().substring(0, 8);
    }
    
    public BalanceResponse getBalance(Long accountId) {
    	 Account account = accountRepository.findById(accountId)
    	            .orElseThrow(() -> new NotFoundException("Account not found with id: " + accountId));
  
    	 BalanceResponse response = new BalanceResponse();
    	    response.setAccountId(account.getId());
    	    response.setBalance(account.getBalance());
    	    
    	 return response;
    }
    
    @Transactional
    public AccountResponse deposit(Long accountId, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Deposit amount must be greater than zero");
        }

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new NotFoundException("Account not found with id: " + accountId));

        account.setBalance(account.getBalance().add(amount));
        
        // Hibernate сам сделает UPDATE благодаря @Transactional (Dirty Checking)
        Account savedAccount = accountRepository.save(account);
        
        return accountMapper.toResponse(savedAccount);
    }
}