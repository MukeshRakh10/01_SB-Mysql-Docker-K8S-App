package in.mk;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import in.mk.entity.Employee;
import in.mk.entity.EmployeeDTO;
import in.mk.repo.EmployeeRepository;

@SpringBootApplication
public class SbJpaJpaRepositryApplication {

	public static void listDisplay(List<Employee> list) {
		list.forEach(l -> System.out.println(l));
	}

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(SbJpaJpaRepositryApplication.class, args);

		EmployeeRepository repo = context.getBean(EmployeeRepository.class);

		/*
		 * System.out.println("============== Sort By Emp Name :::::::::");
		 * 
		 * Sort aceOrder = Sort.by("empName").descending(); List<Employee>
		 * ascendingOrder = repo.findAll(aceOrder); listDisplay(ascendingOrder);
		 */
		/*
		 * // Not working pagination code.
		 * System.out.println("============== Pagination :::::::::"); int pageNo = 1;
		 * PageRequest pageRequest = PageRequest.of(pageNo-1, 3); Page<Employee>
		 * paginationEmployeeRecords = repo.findAll(pageRequest); List<Employee> emp =
		 * paginationEmployeeRecords.getContent(); listDisplay(emp);
		 */

		/*
		 * System.out.println("============== QBE (Query By Example ) :::::::::"); int
		 * pageNo = 1; Employee emp = new Employee(); emp.setEmpName("Mukesh");
		 * 
		 * Example<Employee> exm = Example.of(emp); List<Employee> empExampleResult =
		 * repo.findAll(exm); listDisplay(empExampleResult);
		 */

		System.out.println("============== Timestamp :::::::::");

		Employee emp = new Employee();
		emp.setEmpId(10003);
		emp.setEmpName("Sita");
		emp.setEmpLocation("Pune-Mumbai");
		repo.save(emp);
		
		
		Employee emp2 = new Employee();
		emp2.setEmpId(10004);
		emp2.setEmpName("Ram");
		emp2.setEmpLocation("Mumbai");
		repo.save(emp2);
		
		
		System.out.println("Recored Saved Successfully !!!");
		
		List<EmployeeDTO> threeColumn = repo.getThreeEmpColumn();
		threeColumn.forEach(e->System.out.println(e));
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
