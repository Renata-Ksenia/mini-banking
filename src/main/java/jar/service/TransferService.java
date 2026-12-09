package jar.service;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jar.domain.Account;
import jar.domain.Transaction;
import jar.domain.TransactionStatus;
import jar.dto.TransactionResponse;
import jar.dto.TransferRequest;
import jar.dto.TransferResponse;
import jar.exception.InsufficientFundsException;
import jar.exception.NotFoundException;
import jar.repository.IAccountRepository;
import jar.repository.ITransactionRepository;
import lombok.RequiredArgsConstructor;
import jar.mapper.TransactionMapper;

@Service
@RequiredArgsConstructor
public class TransferService {

    private final IAccountRepository accountRepository;
    private final ITransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;
    
    @Transactional
    public TransferResponse transfer(TransferRequest request) {
        
        if (request.getFromAccountId().equals(request.getToAccountId())) {
            throw new NotFoundException("Cannot transfer to the same account");
        }
        
        Account fromAccount = accountRepository.findById(request.getFromAccountId())
                .orElseThrow(() -> new NotFoundException("Sender account not found"));

        Account toAccount = accountRepository.findById(request.getToAccountId())
                .orElseThrow(() -> new NotFoundException("Receiver account not found"));

       
        if (fromAccount.getBalance().compareTo(request.getAmount()) < 0) {
            throw new InsufficientFundsException("Insufficient funds");
        }

  
        fromAccount.setBalance(fromAccount.getBalance().subtract(request.getAmount()));
        toAccount.setBalance(toAccount.getBalance().add(request.getAmount()));

    
        Transaction transaction = new Transaction();
        transaction.setFromAccount(fromAccount);
        transaction.setToAccount(toAccount);
        transaction.setAmount(request.getAmount());
        transaction.setStatus(TransactionStatus.COMPLETED);

     
        Transaction savedTransaction = transactionRepository.save(transaction);

   
        TransferResponse response = new TransferResponse();
        response.setTransactionId(savedTransaction.getId());
        response.setStatus(savedTransaction.getStatus().name());
        response.setCreatedAt(savedTransaction.getCreatedAt());

        return response;
    }
    
    @Transactional(readOnly = true)
    public List<TransactionResponse> getHistory(Long accountId) {
   
        if (!accountRepository.existsById(accountId)) {
            throw new InsufficientFundsException("Account not found with id: " + accountId);
        }

        List<Transaction> transactions = transactionRepository
                .findByFromAccountIdOrToAccountIdOrderByCreatedAtDesc(accountId, accountId);

        return transactions.stream()
                .map(transactionMapper::toResponse)
                .collect(Collectors.toList());
    }
}