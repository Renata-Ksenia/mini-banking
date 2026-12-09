package jar.dto;

import java.math.BigDecimal;
import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AccountResponse {
	private Long id;
	private String accountNumber;
	private BigDecimal balance;
	private Long userId;
	private Instant createdAt;
	private Long version;
}
