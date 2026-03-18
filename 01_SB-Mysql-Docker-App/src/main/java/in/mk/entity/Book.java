package in.mk.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
@Entity
@Table(name="book_table")
public class Book {

	@Id
	private Integer bookId;
	private String bookName;
	private Double price;
}
