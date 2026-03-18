package in.mk.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmployeeDTO {

	private Integer empId;
	private String empName;
	private String empLocation;
	
}
