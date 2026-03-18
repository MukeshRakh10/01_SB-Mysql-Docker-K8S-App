package in.mk;

import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);

		EmployeeRepository empRepo = context.getBean(EmployeeRepository.class);
		ProjectRepository proRepo = context.getBean(ProjectRepository.class);
		
		List<Employee> empList = new ArrayList<>();
		Employee emp1 = new  Employee();
		emp1.setId(1);
		emp1.setEmpName("Himani Didi");
		emp1.setEmpSalary(20000L);
		empList.add(emp1);
		
		
//		Employee emp2 = new  Employee();
//		emp2.setId(2);
//		emp2.setEmpName("Mukesh");
//		emp2.setEmpSalary(90000L);
//		empList.add(emp2);

		List<Project> proList = new ArrayList<>();
		
		Project p1 = new Project();
		p1.setPId(101);
		p1.setName("Java-App");
		proList.add(p1);
	
//		Project p2 = new Project();
//		p2.setPId(102);
//		p2.setName("Spark-App");
//		proList.add(p2);
		
		emp1.setProjects(proList);
//		emp2.setProjects(proList);
		
		p1.setEmployees(empList);
//		p2.setEmployees(empList);
		empRepo.save(emp1);
//		empRepo.save(emp2);

		proRepo.save(p1);
//		proRepo.save(p2);
		
		System.out.println("Record Saved Successfully !!!!!!!!!!!");
		
		
		
		
		
		
		
		

	}

}
