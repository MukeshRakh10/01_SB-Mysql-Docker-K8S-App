package in.mk;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.format.annotation.DateTimeFormat;

import in.mk.entity.Employee;
import in.mk.repository.EmployeeRepository;

@SpringBootApplication
public class SbJpa01Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(SbJpa01Application.class, args);
		EmployeeRepository repo = context.getBean(EmployeeRepository.class);

		System.out.println("repo :: " + repo.getClass().getName());

		LocalDate todayDate = LocalDate.now();
		System.out.println("Before Format Today Date is " + todayDate);

		DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-YYYY");
		String todayDateWithFormat = todayDate.format(format);
		System.out.println("After Format Today Date is " + todayDateWithFormat);

		/*
		 * Employee emp = new Employee(); emp.setEmp_id(10001);
		 * emp.setEmp_name("Radhesham"); emp.setEmp_location("Mumbai");
		 * emp.setEmp_joining_date(todayDateWithFormat);
		 * 
		 * repo.save(emp);
		 * 
		 * System.out.println("Record Saved Successfully !!!!");
		 */

		/*
		 * System.out.println("Find Record By Name :::::::::"); List<Employee> list =
		 * repo.findByEmpName("Mukesh"); list.forEach(l->System.out.println(l));
		 * 
		 * 
		 * System.out.println("Find Record By Id :::::::::"); List<Employee> list2 =
		 * repo.findByEmpIdGreaterThanEqual(105);
		 * list2.forEach(l->System.out.println(l));
		 */

		System.out.println("==============Custom Query ==================");
		List<Employee> hqlGetAllEmp = repo.hqlGetAllEmployee();
		System.out.println("HQL ::: Get All Employee");
		hqlGetAllEmp.forEach(l -> System.out.println(l));
		

		System.out.println("SQL  ::: Get All Employee");
		List<Employee> getAllData = repo.searchEmployeesByEmpName();
		getAllData.forEach(l -> System.out.println(l));

		
	}

}
