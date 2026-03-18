package in.mk.jackson.api;

import java.io.File;
import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonToJava {

	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
		
		System.out.println("JSON ====> Java  Convertions ::");

		ObjectMapper mapper = new ObjectMapper();
		List<Customer> customers = mapper.readValue(new File("customer.json"), new TypeReference<List<Customer>>() {});
		customers.forEach(e->System.out.println(e));
		
		
		

	}
}
