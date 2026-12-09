package jar.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import jar.dto.AccountCreateRequest;
import jar.dto.AccountResponse;
import jar.dto.BalanceResponse;
import jar.dto.TransactionResponse;
import jar.service.AccountService;
import jar.service.TransferService;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {
	
	private final AccountService accService;
	private final TransferService transferService;

    @PostMapping
    public ResponseEntity<AccountResponse> createAccount(@Valid @RequestBody AccountCreateRequest request) {
        AccountResponse response = accService.createAccount(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @GetMapping("/{id}/balance")
    public ResponseEntity<BalanceResponse> getBalance(@PathVariable("id") Long accountId) {
        BalanceResponse response = accService.getBalance(accountId);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}/transactions")
    public ResponseEntity<List<TransactionResponse>> getHistory(@PathVariable("id") Long accountId) {
        List<TransactionResponse> history = transferService.getHistory(accountId);
        return ResponseEntity.ok(history);
    }
    
    @PostMapping("/{id}/deposit")
    public ResponseEntity<AccountResponse> deposit(
            @PathVariable("id") Long accountId, 
            @RequestParam BigDecimal amount) {
        AccountResponse response = accService.deposit(accountId, amount);
        return ResponseEntity.ok(response);
    }
}
