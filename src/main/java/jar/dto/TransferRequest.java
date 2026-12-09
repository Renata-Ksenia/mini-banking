package jar.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TransferRequest {
	
	@NotNull
	private Long fromAccountId;
	
	@NotNull
	private Long toAccountId;
	
	@NotNull
	@Positive(message = "Amount must be positive")
	private BigDecimal amount;
	
}
