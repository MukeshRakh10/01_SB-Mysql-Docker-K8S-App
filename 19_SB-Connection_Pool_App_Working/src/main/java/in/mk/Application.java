package in.mk;

import java.util.List;

import javax.sql.DataSource;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import in.mk.entity.Employee;
import in.mk.rest.controller.EmployeeRepository;

/*@SpringBootApplication(exclude = {
	    org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration.class,
	    org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration.class,
//	    com.zaxxer.hikari.HikariDataSource.class
	})
*/

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
	ConfigurableApplicationContext context =	SpringApplication.run(Application.class, args);
	
	EmployeeRepository empRepo = context.getBean(EmployeeRepository.class);
	
		List<Employee> empList = empRepo.findAll();
		empList.forEach(emp -> System.out.println(emp));
	
	}
	
	@Bean
    CommandLineRunner logDataSourceInfo(DataSource dataSource) {
        return args -> {
            System.out.println("========================================");
            System.out.println("DataSource Implementation: " + dataSource.getClass().getName());
            if (dataSource instanceof org.apache.commons.dbcp2.BasicDataSource ds) {
                System.out.println("URL: " + ds.getUrl());
                System.out.println("Max Total Connections: " + ds.getMaxTotal());
                System.out.println("Initial Size: " + ds.getInitialSize());
                System.out.println("Min Idle: " + ds.getMinIdle());
                System.out.println("Max Idle: " + ds.getMaxIdle());
            }
            System.out.println("========================================");
        };
    }

}
