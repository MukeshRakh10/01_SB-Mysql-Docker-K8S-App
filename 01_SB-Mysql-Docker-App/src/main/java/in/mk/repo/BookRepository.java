package in.mk.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.mk.entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer>{

}
