package in.mk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.mk.many_to_one.CustomerEntity;
import in.mk.many_to_one.LoanEntity;
import in.mk.many_to_one.LoansRepository;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);

		LoansRepository repo = context.getBean(LoansRepository.class);
		
		CustomerEntity cust  = new CustomerEntity();
		cust.setCustId(1);
		cust.setCustName("Himani Didi");
		
		LoanEntity loan1 = new LoanEntity(101,"PERSONAL LOAN",50000l,cust);
		LoanEntity loan2 = new LoanEntity(102,"CAR LOAN",20000l,cust);
		LoanEntity loan3 = new LoanEntity(103,"HOME LOAN",2100000L,cust);
		
		repo.save(loan1);
		repo.save(loan2);
		repo.save(loan3);
		
		System.out.println("Record Successfully Saved....");
		

	}

}
