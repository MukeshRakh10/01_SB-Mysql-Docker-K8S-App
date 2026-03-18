package in.mk;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import in.mk.entity.Book;
import in.mk.repo.BookRepository;

@SpringBootApplication
@RestController
public class SbFirstProjectApplication {

	@Autowired
	BookRepository bookRepo;
	
	public static void main(String[] args) {
	ConfigurableApplicationContext ctxt =	SpringApplication.run(SbFirstProjectApplication.class, args);
	
	BookRepository repo = ctxt.getBean(BookRepository.class);
		
	Book b1 = new Book();
	b1.setBookId(101);
	b1.setBookName("Java By Mukesh Rakh");
	b1.setPrice(500.00);
	
	repo.save(b1);
	
	System.out.println("Record Saved Successfully ::");
	
	}

	@GetMapping("/")
	public String welcom() {
		
		List<Book> list = bookRepo.findAll();

		StringBuilder sb = new StringBuilder();
		sb.append("<table border = '2'>")
		  .append("<thead>")
		  .append("<tr>")
		  .append("<th>Id</th>")
		  .append("<th>Book Name</th>")
		  .append("<th>Price</th>")
		  .append("</tr>")
		  .append("</thead>")
		  .append("<tbody>");

		for (Book book : list) {
		    sb.append("<tr>")
		      .append("<td>").append(book.getBookId()).append("</td>")
		      .append("<td>").append(book.getBookName()).append("</td>")
		      .append("<td>").append(book.getPrice()).append("</td>")
		      .append("</tr>");
		}

		sb.append("</tbody>")
		  .append("</table>")
		  .append("<marquee><h1><b>Shree Ganeshay Namah !!! .... "
		  		+ "Congratulations !!!  Java By Mukesh </b></h1></marquee>");
		return sb.toString();
  }
	
}	
