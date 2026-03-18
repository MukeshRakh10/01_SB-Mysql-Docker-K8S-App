package in.mk.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class CustomerDTO {

	private Long id;
	
	@NotEmpty(message = "Customer Field Not Blank  !!!!")
	@Size(min = 4, message = "Customer name must contain at list 4 character !!!")
	private String name;

}
