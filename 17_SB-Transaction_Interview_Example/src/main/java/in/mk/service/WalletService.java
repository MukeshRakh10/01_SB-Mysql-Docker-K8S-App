package in.mk.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import in.mk.entity.User;

@Service
public class WalletService {

	@Autowired
	UserService userService;

	public void save(List<User> user) {
		userService.save(user);
	}

//	@Transactional
	public void transfer(Integer creditUserId, Integer debitUserId, Double balance) {
		userService.debitCard(debitUserId,  balance) ;
		userService.creditCard(creditUserId,  balance) ;
	}
	
	
}
