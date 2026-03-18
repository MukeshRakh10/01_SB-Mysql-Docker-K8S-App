package in.mk;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);

		CustomerRepositoryBI custRepo = context.getBean(CustomerRepositoryBI.class);
		LoansRepositoryBI loanRepo = context.getBean(LoansRepositoryBI.class);

		
		
		
//		System.out.println("Custmer List Records Saved ..........");
		
		
		List<LoansEntity> himaniDidiLoanList = new ArrayList<LoansEntity>();
	
		LoansEntity carLoan = new LoansEntity();
		CustomerEntity himaniDidiCustomer  = new CustomerEntity();
		
		carLoan.setId(50002);
		carLoan.setType("Car Loan");
		carLoan.setAmount(70000l);
		carLoan.setCust(himaniDidiCustomer);	

		LoansEntity landLoan = new LoansEntity();

		landLoan.setId(50001);
		landLoan.setType("Land Loan");
		landLoan.setAmount(50000l);
		landLoan.setCust(himaniDidiCustomer);
		
		himaniDidiLoanList.add(landLoan);
		himaniDidiLoanList.add(carLoan);
		
		
		himaniDidiCustomer.setCustId(2003);
		himaniDidiCustomer.setCustName("Himani Didi");
		himaniDidiCustomer.setLoans(himaniDidiLoanList);
		
		
		custRepo.save(himaniDidiCustomer);

		System.out.println("Record Saved Successfully.... Himani DIDI ....One Customer Many Loan ============");


		
		List<LoansEntity> mukeshLoanList = new ArrayList<LoansEntity>(); 
		
		CustomerEntity mukesh = new CustomerEntity();		
		mukesh.setCustId(2001);
		mukesh.setCustName("Mukesh");
		

		LoansEntity morgageLoan = new LoansEntity();
		morgageLoan.setAmount(22222222222l);
		morgageLoan.setCust(mukesh);
		morgageLoan.setId(20003);
		morgageLoan.setType("Morgage Loan");

		LoansEntity goldLoan = new LoansEntity();
		goldLoan.setId(20004);
		goldLoan.setAmount(77777777777l);
		goldLoan.setCust(mukesh);
		goldLoan.setType("Gold Loan");

		
		mukeshLoanList.addAll(Arrays.asList(morgageLoan,goldLoan));
		mukesh.setLoans(mukeshLoanList);
		
		loanRepo.save(morgageLoan);
		
		System.out.println("Record Saved Successfully ....Mukesh ........ Many Loan One Customer ============");
		
		


		
		
	}

}
