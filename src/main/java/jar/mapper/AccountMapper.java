package jar.mapper;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import jar.domain.Account;
import jar.domain.User;

import jar.dto.AccountResponse;

@Component
public class AccountMapper {
	public Account toEntity(User user) {
	    Account account = new Account();
	    account.setUser(user);
	    account.setBalance(BigDecimal.ZERO);
	    return account;
	}
	public AccountResponse toResponse(Account account) {
        AccountResponse response = new AccountResponse();
        response.setId(account.getId());
        response.setAccountNumber(account.getAccountNumber());
        response.setBalance(account.getBalance());
        response.setCreatedAt(account.getCreatedAt());
        response.setVersion(account.getVersion());
        response.setUserId(account.getUser().getId());
        return response;
    }
}
