package in.mk.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import in.mk.entity.Employee;
import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

	// findBy
	List<Employee> findByEmpName(String emp_name);

	List<Employee> findByEmpIdGreaterThanEqual(Integer id);

	// Custom Query :: Jpa should used my own query.
	// HQL Query :
	// Native HQL Query :
	
	@Query(value = "from Employee ")
	public List<Employee> hqlGetAllEmployee();
	
	
	@Query(value = "select * from Employee ",nativeQuery = true)
	public List<Employee> getAllEmployeeData();
	
	@Query(value = "select * from Employee where emp_name ='Radhesham' ",nativeQuery = true)
	public List<Employee> searchEmployeesByEmpName();


}
