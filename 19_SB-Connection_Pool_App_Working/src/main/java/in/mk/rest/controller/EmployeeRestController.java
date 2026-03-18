package in.mk.rest.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import in.mk.dto.EmployeeDTO;

@RestController
public class EmployeeRestController {
	
	@Autowired
	 IEmployeeService empSerivce;
	
	@GetMapping("/getAllEmp")
	public ResponseEntity<List<EmployeeDTO>> getData(){
		List<EmployeeDTO> list = empSerivce.getAllEmployeeData();
		return new ResponseEntity<List<EmployeeDTO>>(list,HttpStatus.OK);
	}

}
