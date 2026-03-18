package in.mk.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import in.mk.entity.Employee;
import in.mk.entity.EmployeeDTO;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>{
	
//	@Query(value = "select empId as empId , empName as empName , empLocation as empLocation From Employee")

	@Query(value = "select emp_id as dtoEmpId,emp_name as dtoEmpName From employee e",nativeQuery = true)  

//	@Query(value = "select new in.mk.entity.EmployeeDTO(e.empId, e.empName) From Employee e")  
	List<EmployeeDTO> getThreeEmpColumn();

}
