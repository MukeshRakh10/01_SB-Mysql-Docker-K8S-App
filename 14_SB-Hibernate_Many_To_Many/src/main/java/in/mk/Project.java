package in.mk;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "many_to_many_project")
public class Project {

	@Id
	private Integer pId;
	private String name;

	@ManyToMany(mappedBy = "projects")
	private List<Employee> employees;

}
