package in.mk.rest.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.mk.dto.EmployeeDTO;


@Service
public class IEmployeeImpl implements IEmployeeService{

	@Autowired
	private EmployeeRepository repo;
	
	@Override
	public List<EmployeeDTO> getAllEmployeeData() {
		return repo.findAll().stream()
	        .map(user -> new EmployeeDTO(user.getEmpId(), user.getEmpName(), user.getEmpLocation()))
	        .collect(Collectors.toList());
	}

}
