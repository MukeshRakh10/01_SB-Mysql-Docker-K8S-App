package in.mk.jackson.api;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
	private Integer custId;
	private String custName;
	private Long   custPhNo;
	private String email;
	
	private Address address;
}
