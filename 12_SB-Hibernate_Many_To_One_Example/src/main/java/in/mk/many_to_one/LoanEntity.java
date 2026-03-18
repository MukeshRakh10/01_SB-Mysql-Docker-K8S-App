package in.mk.many_to_one;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "many_to_one_loan")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoanEntity {

	@Id
	@Column(name = "loan_id")
	private Integer loanId;
	@Column(name = "loan_type")
	private String loanType;
	@Column(name = "loan_amt")
	private Long loanAmt;

	@ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
	@JoinColumn(name = "cust_id_fk", referencedColumnName = "cust_id")
	private CustomerEntity customer;

}
