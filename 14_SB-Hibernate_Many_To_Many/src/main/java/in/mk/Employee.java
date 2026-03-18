package in.mk;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@Entity
@Table(name = "many_to_many_employee")
@AllArgsConstructor
@NoArgsConstructor
public class Employee {

	@Id
	private Integer id;
	private String empName;
	private Long empSalary;

	@ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
        name = "employee_project_join",
        joinColumns = @JoinColumn(name = "employee_id"),
        inverseJoinColumns = @JoinColumn(name = "project_id")
    )
    private List<Project> projects;
}
