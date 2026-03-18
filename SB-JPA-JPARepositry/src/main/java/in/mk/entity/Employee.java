package in.mk.entity;


import java.sql.Date;
import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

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
	private Date empDateOfBirth;
	
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDate createdOn;
	
	@UpdateTimestamp
	@Column(insertable = false)
	private LocalDate updateOn;

	
}
