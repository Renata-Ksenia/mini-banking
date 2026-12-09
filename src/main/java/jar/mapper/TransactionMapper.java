package jar.mapper;

import org.springframework.stereotype.Component;

import jar.domain.Transaction;
import jar.dto.TransactionResponse;

@Component
public class TransactionMapper {

    public TransactionResponse toResponse(Transaction tx) {
        TransactionResponse response = new TransactionResponse();
        
        response.setId(tx.getId());
        response.setAmount(tx.getAmount());
        response.setStatus(tx.getStatus().name());
        response.setCreatedAt(tx.getCreatedAt());
        
        response.setFromAccountNumber(tx.getFromAccount().getAccountNumber());
        response.setToAccountNumber(tx.getToAccount().getAccountNumber());
        
        return response;
    }
}