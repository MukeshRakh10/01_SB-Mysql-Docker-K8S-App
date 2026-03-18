package in.mk.many_to_one;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "many_to_one_customer")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerEntity {

	@Id
	@Column(name = "cust_id")
	private Integer custId;
	@Column(name = "cust_name")
	private String custName;

}
