package in.mk.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.mk.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {

}
