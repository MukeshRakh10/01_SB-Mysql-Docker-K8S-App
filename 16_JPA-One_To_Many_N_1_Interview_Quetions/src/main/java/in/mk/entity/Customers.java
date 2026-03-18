package in.mk.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="customer_One_To_Many_Interview")
//@ToString(exclude = "addresses")
public class Customers {
	
	@Id
	private Long id;
	
	@NotEmpty
	@Size(min = 4, message = "Customer name must contain at list 4 character !!!")
	private String name;
	
	@OneToMany(cascade = CascadeType.ALL, mappedBy = "customer",fetch = FetchType.EAGER)	
	private List<Address> addresses; 
	

}
