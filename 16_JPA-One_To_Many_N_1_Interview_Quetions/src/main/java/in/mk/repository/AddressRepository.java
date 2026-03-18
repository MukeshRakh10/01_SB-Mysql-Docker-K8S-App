package in.mk.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.mk.entity.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {

}
