package in.mk.many_to_one;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LoansRepository extends JpaRepository<LoanEntity, Integer> {

}
