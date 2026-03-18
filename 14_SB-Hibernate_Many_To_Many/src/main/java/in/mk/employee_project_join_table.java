package in.mk;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "employee_project_join")
public class employee_project_join_table {

	@Id
	private Integer employee_id;
	@Id
	private Integer project_id;

}
