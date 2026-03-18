package in.mk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import in.mk.entity.Customers;

public interface CustomerRepository extends JpaRepository<Customers, Long> {
	
	@EntityGraph(attributePaths = "addresses")
	List<Customers> findAll();
	

	@Query("select c from Customers c LEFT JOIN FETCH c.addresses")
	List<Customers> fetchCustomerWithAddress();


}
