package jar.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import jar.domain.Account;
import jar.domain.Transaction;
import jar.domain.TransactionStatus;
import jar.dto.TransferRequest;
import jar.dto.TransferResponse;
import jar.repository.IAccountRepository;
import jar.repository.ITransactionRepository;

@ExtendWith(MockitoExtension.class)
class TransferServiceTest {

    @Mock
    private IAccountRepository accountRepository;

    @Mock
    private ITransactionRepository transactionRepository;

    @InjectMocks
    private TransferService transferService;

    // Test 1: Successful transfer
    @Test
    void testTransfer_Success() {
        // Arrange (Prepare data)
        Long fromId = 1L;
        Long toId = 2L;
        BigDecimal amount = new BigDecimal("100.00");

        Account fromAccount = new Account();
        fromAccount.setId(fromId);
        fromAccount.setBalance(new BigDecimal("500.00"));

        Account toAccount = new Account();
        toAccount.setId(toId);
        toAccount.setBalance(new BigDecimal("0.00"));

        TransferRequest request = new TransferRequest();
        request.setFromAccountId(fromId);
        request.setToAccountId(toId);
        request.setAmount(amount);

        // Mock repository responses
        when(accountRepository.findById(fromId)).thenReturn(Optional.of(fromAccount));
        when(accountRepository.findById(toId)).thenReturn(Optional.of(toAccount));
        
        Transaction savedTx = new Transaction();
        savedTx.setId(10L);
        savedTx.setAmount(amount);
        savedTx.setStatus(TransactionStatus.COMPLETED);
        when(transactionRepository.save(any(Transaction.class))).thenReturn(savedTx);

        // Act (Call the method)
        TransferResponse response = transferService.transfer(request);

        // Assert (Check results)
        assertEquals(new BigDecimal("400.00"), fromAccount.getBalance(), "Sender balance should decrease");
        assertEquals(new BigDecimal("100.00"), toAccount.getBalance(), "Receiver balance should increase");
        assertEquals(10L, response.getTransactionId());
        
        // Verify that save was called exactly once
        verify(transactionRepository, times(1)).save(any(Transaction.class));
    }

    // Test 2: Insufficient funds
    @Test
    void testTransfer_InsufficientFunds() {
        // Arrange
        Long fromId = 1L;
        Long toId = 2L;
        BigDecimal amount = new BigDecimal("100.00");

        Account fromAccount = new Account();
        fromAccount.setId(fromId);
        fromAccount.setBalance(new BigDecimal("50.00")); // Not enough money

        Account toAccount = new Account();
        toAccount.setId(toId);

        TransferRequest request = new TransferRequest();
        request.setFromAccountId(fromId);
        request.setToAccountId(toId);
        request.setAmount(amount);

        when(accountRepository.findById(fromId)).thenReturn(Optional.of(fromAccount));
        when(accountRepository.findById(toId)).thenReturn(Optional.of(toAccount));

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> {
            transferService.transfer(request);
        });

        assertEquals("Insufficient funds", exception.getMessage());
        
        // Verify that transaction was NOT saved
        verify(transactionRepository, never()).save(any(Transaction.class));
    }

    // Test 3: Sender account not found
    @Test
    void testTransfer_FromAccountNotFound() {
        // Arrange
        TransferRequest request = new TransferRequest();
        request.setFromAccountId(1L);
        request.setToAccountId(2L);
        request.setAmount(new BigDecimal("100.00"));

        // Mock: Sender not found
        when(accountRepository.findById(1L)).thenReturn(Optional.empty());

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> {
            transferService.transfer(request);
        });

        assertEquals("Sender account not found", exception.getMessage());
    }
}