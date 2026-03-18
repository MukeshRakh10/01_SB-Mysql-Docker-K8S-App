package in.mk;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Many_To_One_BI_Customer")
public class CustomerEntity {
	
	@Id
	private Integer custId;
	private String custName;
	
	@OneToMany(cascade = CascadeType.ALL, mappedBy = "cust",fetch = FetchType.LAZY)	
	private List<LoansEntity> loans;

}
