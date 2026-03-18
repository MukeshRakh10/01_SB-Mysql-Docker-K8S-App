package in.mk.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;
import lombok.NonNull;

@Data
@Entity
@Table(name ="employee")
public class Employee {
	
	@Id
	@Column(name = "emp_id")
	private Integer empId;
	
	
	@Column(name = "emp_name")
	private String empName;
	
	@Column(name = "emp_location")
	private String empLocation;
	
	@Column(name = "emp_joining_date")
	private String empJoiningDate;
	
	@Column(name = "EMP_DATE_OF_BIRTH")
	private String empDateOfBirth;

}
