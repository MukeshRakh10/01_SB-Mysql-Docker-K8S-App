package in.mk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SbJpaCompositeKey1Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(SbJpaCompositeKey1Application.class, args);

		AccountRepository repo = context.getBean(AccountRepository.class);
		
		AccountPK accountPK = new AccountPK();
		Account account = new Account();
		accountPK.setAccount_type(12345);
		accountPK.setAccount_name("Saving");
		
		account.setBranchName("Hadapsar-Pune");
		account.setAccountPk(accountPK);
		repo.save(account);
		
		System.out.println("Record Saved Successfully !!!!");
		
		
	}

}
