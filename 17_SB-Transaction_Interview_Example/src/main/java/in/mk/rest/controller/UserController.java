package in.mk.rest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import in.mk.entity.User;
import in.mk.service.WalletService;

@RestController
public class UserController {
	
	@Autowired
	private WalletService walletService;

	@PostMapping("/save")
	public ResponseEntity<String> bank(@RequestBody List<User> user) {
		System.out.println(user);
		walletService.save(user);
		ResponseEntity<String> response = new ResponseEntity<String>("Record Saved Sucessfully !!!",
				HttpStatus.CREATED);
		return response;
	}
	
	@GetMapping("/transfer")
	public ResponseEntity<String> transfter(@RequestParam("creditUserId") Integer creditUserId,
											@RequestParam("userId") Integer debitUserId,
											@RequestParam("balance") Double balance) {
		System.out.println("creditUserId "+creditUserId +" debitUserId "+debitUserId +" balance "+balance);
		walletService.transfer(creditUserId,debitUserId,balance);
		ResponseEntity<String> response = new ResponseEntity<String>("Balance Transfer Successfully !!!!",
				HttpStatus.CREATED);
		return response;
	}


}
