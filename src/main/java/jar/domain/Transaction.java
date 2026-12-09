package jar.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Transaction {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable=false, precision=19, scale=2)
	private BigDecimal amount;
	
	@CreationTimestamp
	private Instant createdAt;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable=false)
	private TransactionStatus status;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="from_account_id", nullable=false)
	private Account fromAccount;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="to_account_id", nullable=false)
	private Account toAccount;

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Transaction other = (Transaction) obj;
		return Objects.equals(id, other.id);
	}
	
	
	
}
