package in.mk.entity;

import jakarta.persistence.CascadeType;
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
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "address_One_To_Many_Interview")
public class Address {

	@Id
//	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private Long id;
	private String city;
	private String state;
	private String zipCode;

	
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "customer_pk_fk",referencedColumnName = "id")
	private Customers customer;

}
