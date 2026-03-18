package in.mk.rest.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.mk.dto.CustomerDTO;
import jakarta.validation.Valid;

@RestController
public class CustomerRestController {

	@PostMapping("/save")
	public String getCustomerDetails(@Valid @RequestBody CustomerDTO cust) {
		System.out.println("RequestBody is " + cust);
		return "Saved Record";
	}
}
