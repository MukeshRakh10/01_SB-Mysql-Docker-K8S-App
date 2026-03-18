package in.mk.jackson.api;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JavaToJson {

	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
		
		Address address = new Address("Pune","MH","India");
		
		Customer cust1 = new Customer(101, "Mukesh", 8767982683L, "mukesh10.rakh@gmail.com",address);
		Customer cust2 = new Customer(102, "Ramesh", 8767982684L, "ramesh@gmail.com",address);
		Customer cust3 = new Customer(103, "Rajest", 8767982685L, "rajesh10@gmail.com",address);
		Customer cust4 = new Customer(104, "Satish", 8767982686L, "sathish07.rakh@gmail.com",address);
		Customer cust5 = new Customer(105, "Gorakh", 8767982687L, "gorakh@gmail.com",address);

		ObjectMapper mapper = new ObjectMapper();
		mapper.writeValue(new File("customer.json"), Arrays.asList(cust1,cust2,cust3,cust4,cust5));
		System.out.println("Java ===> JSOn :: Conversion Completed .....");
		
		
		

	}

}
