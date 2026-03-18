package in.mk;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.mk.entity.Address;
import in.mk.entity.Customers;
import in.mk.repository.CustomerRepository;
import jakarta.validation.Valid;

@SpringBootApplication
public class Application {
	
	public static void save(CustomerRepository custRepo) {
		Customers johnCust = new Customers();
		johnCust.setId(1L);
//		johnCust.setName("John");


		List<Address> addressList = new ArrayList<>();

		Address johnAdd1 = new Address();
		johnAdd1.setId(1L);
		johnAdd1.setCity("New York");
		johnAdd1.setState("NY");
		johnAdd1.setZipCode("100001");
		johnAdd1.setCustomer(johnCust);

		Address johnAdd2 = new Address();
		johnAdd2.setId(2L);
		johnAdd2.setCity("Los Angeles");
		johnAdd2.setState("CA");
		johnAdd2.setZipCode("100002");
		johnAdd2.setCustomer(johnCust);

		addressList.addAll(Arrays.asList(johnAdd1, johnAdd2));
		johnCust.setAddresses(addressList);

		custRepo.save(johnCust);

		System.out.println("John.............Record Successfully Saved .......");

		addressList.clear();


		Customers bobCust = new Customers();
		bobCust.setId(2L);
		bobCust.setName("Bob");

		Address bobAdd1 = new Address();
		bobAdd1.setId(3L);
		bobAdd1.setCity("Chicago");
		bobAdd1.setState("IL");
		bobAdd1.setZipCode("200001");
		bobAdd1.setCustomer(bobCust);

		Address bobAdd2 = new Address();
		bobAdd2.setId(4L);
		bobAdd2.setCity("Houstan");
		bobAdd2.setState("TX");
		bobAdd2.setZipCode("200002");
		bobAdd2.setCustomer(bobCust);

		addressList.addAll(Arrays.asList(bobAdd1, bobAdd2));
		bobCust.setAddresses(addressList);

		custRepo.save(bobCust);

		System.out.println("BOB .........Record Successfully Saved .......");
		addressList.clear();
		
		Customers chanrlieCust = new Customers();
		chanrlieCust.setId(3L);
		chanrlieCust.setName("Chanrlie");

		
		Address chanrlieAdd1 = new Address();
		chanrlieAdd1.setId(5L);
		chanrlieAdd1.setCity("San Francisco");
		chanrlieAdd1.setState("CA");
		chanrlieAdd1.setZipCode("300001");
		chanrlieAdd1.setCustomer(chanrlieCust);

		Address chanrlieAdd2 = new Address();
		chanrlieAdd2.setId(6L);
		chanrlieAdd2.setCity("Miaimi");
		chanrlieAdd2.setState("FL");
		chanrlieAdd2.setZipCode("300002");
		chanrlieAdd2.setCustomer(chanrlieCust);
		
		Address chanrlieAdd3 = new Address();
		chanrlieAdd3.setId(7L);
		chanrlieAdd3.setCity("Sattle");
		chanrlieAdd3.setState("WA");
		chanrlieAdd3.setZipCode("300003");
		chanrlieAdd3.setCustomer(chanrlieCust);


		addressList.addAll(Arrays.asList(chanrlieAdd1, chanrlieAdd2,chanrlieAdd3));
		chanrlieCust.setAddresses(addressList);

		custRepo.save(chanrlieCust);

		System.out.println("chanrlie .........Record Successfully Saved .......");


	}

	public static void main(String[] args) {
		
		// working fine >>>
		//In One Query execute and result return ..
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);

		CustomerRepository custRepo = context.getBean(CustomerRepository.class);

//		save(custRepo);
		
//		List<Customers> custList =  custRepo.findAll();
		
//		List<Customers> cust =  custRepo.fetchCustomerWithAddress();

//		custList.forEach(c->System.out.println(c.getId()));
//		custList.forEach(c->System.out.println(c.getAddresses()));
		


	}

}
