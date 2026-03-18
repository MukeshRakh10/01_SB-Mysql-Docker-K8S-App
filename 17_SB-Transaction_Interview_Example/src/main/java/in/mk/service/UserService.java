package in.mk.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import in.mk.entity.User;
import in.mk.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	UserRepository repo;

	public void save(List<User> user) {
		repo.saveAll(user);

	}
	/*
	 * REQUIRED Join existing or create new REQUIRES_NEW Always create new, suspend
	 * current SUPPORTS Join if exists, else run without MANDATORY Must have
	 * existing transaction, else fail NOT_SUPPORTED Always suspend, run
	 * non-transactionally NEVER Must not run in a transaction NESTED Run inside a
	 * nested transaction with savepoints
	 */

	/*
	 * 1) Propagation.REQUIRED(0) :
	 * 
	 * @Transactional(propagation = Propagation.REQUIRED) : Definition : Join
	 * existing transaction if present nor create new transaction. --- New
	 * Transaction not created because already transaction has created.. --- In this
	 * case new transaction already started in
	 * 
	 * @Transactional public void transfer(Integer creditUserId, Integer
	 * debitUserId, Double balance) {} . in WalletService.java class.
	 */

	/*
	 * 2) Propagation.SUPPORT(1) :
	 * 
	 * @Transactional(propagation = Propagation.SUPPORT) : Definition : New
	 * Transaction will not created but if existing transaction is there then it
	 * join. It create Query level transaction .. -- Txn Logger ----> New
	 * Transaction Started (Propagation = 0 ) (name =
	 * )org.springframework.data.jpa.repository.support.SimpleJpaRepository.
	 * findById)
	 * 
	 * @Transactional public void transfer(Integer creditUserId, Integer
	 * debitUserId, Double balance) {} . In WalletService.java class. also there.
	 * ---- Work both transaction individually example debitCard() success then
	 * commit. but creditCard() failed then debitCard() transaction will not
	 * rollback. --- effect or each other commit or rolled back individually . ----
	 * Debit card --- success or credit card failed ... in this case debit card
	 * record commited..
	 * 
	 * Best Choice : Non Transaction work : select(),findBy . Print Logger not
	 * transaction work. Work Like NOrmal Transaction. If transaction is not there.
	 */

	/*
	 * 3) Propagation.Mandetory(2) :
	 * 
	 * @Transactional(propagation = Propagation.MANDATORY) : Definition : -- It will
	 * not create new session only join existing transaction. -- If transaction not
	 * found then it will raise error like below :
	 * org.springframework.transaction.IllegalTransactionStateException: No existing
	 * transaction found for transaction marked with propagation 'mandatory' --
	 * Other Transaction will not work..
	 */

	/*
	 * 4) Propagation.REQUIRES_NEW(3) :
	 * 
	 * @Transactional(propagation = Propagation.REQUIRES_NEW) : Definition : New
	 * Transaction Created if existing transaction also there.
	 * 
	 * @Transactional public void transfer(Integer creditUserId, Integer
	 * debitUserId, Double balance) {} . In WalletService.java class. also there.
	 * ---- Separate two transaction has created any transaction failed it does'nt
	 * effect or each other commit or rolled back individually . ---- Debit card
	 * success or credit card failed ... in this case debit card record commited..
	 * and credit card record rolled back.
	 */

	/*
	 * 4) Propagation.NOT_SUPPORTED(4) :
	 * 
	 * @Transactional(propagation = Propagation.NOT_SUPPORTED) : Definition : If new
	 * transaction is present then also it will not join and also not create new
	 * transaction. Query level transaction create and used.
	 * 
	 * @Transactional public void transfer(Integer creditUserId, Integer
	 * debitUserId, Double balance) {} . In WalletService.java class. also there.
	 * 
	 * Not effect or each other commit or rolled back individually . ---- Debit card
	 * success or credit card failed ... in this case debitCard record commited..
	 * 
	 */

	/*
	 * 4) Propagation.NEVER(5) :
	 * 
	 * @Transactional(propagation = Propagation.NEVER) : Definition : Must not have
	 * any existing transaction, else throws exception.
	 * 
	 * -- org.springframework.transaction.IllegalTransactionStateException: Existing
	 * transaction found for transaction marked with propagation 'never' It create
	 * Query level transaction. -- Txn Logger ----> New Transaction Started
	 * (Propagation = 0 ) (name =
	 * )org.springframework.data.jpa.repository.support.SimpleJpaRepository.
	 * findById)
	 * 
	 * 
	 * @Transactional public void transfer(Integer creditUserId, Integer
	 * debitUserId, Double balance) {} . Each Trasaction work independently,
	 * creditCard() , debitCard() etc. If debitCard() success then it commit , if
	 * creditCard() failed then it not rolledback. Not effect or each other commit
	 * or rolled back individually . ---- Debit card success or credit card failed
	 * ... in this case debitCard record commited..
	 * 
	 */

	@Transactional(propagation = Propagation.NEVER)
	public void debitCard(Integer debitUserId, Double balance) {
		System.out.println("================ [UserService] :: debitCard ... Start ================ ");
		User user = repo.findById(debitUserId)
				.orElseThrow(() -> new RuntimeException("User not found with id: " + debitUserId));

		System.out.println("debitCard :: " + user);
		user.setBalance(user.getBalance() - balance);
		repo.save(user);
		System.out.println("Amount Debited Successfully !!!!!!!!");
		System.out.println("================ [UserService] :: debitCard ... End ================ ");
	}

	public void creditCard(Integer creditUserId, Double balance) {
		System.out.println("================ [UserService] :: creditCard ... Start ================ ");
		User user = repo.findById(creditUserId)
				.orElseThrow(() -> new RuntimeException("User not found with id: " + creditUserId));
		System.out.println("CreditCard :: " + user);
		user.setBalance(user.getBalance() + balance);
		repo.save(user);
		System.out.println("Amount Credited Successfully !!!!!!!!");
		System.out.println("================ [UserService] :: creditCard ... End ================ ");
	}

}
