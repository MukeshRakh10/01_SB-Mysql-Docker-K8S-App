package in.mk;

import java.io.File;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProduersRestController {

	// produces + accept

	@GetMapping(value = "/get", produces = { "application/xml", "application/json" })
//	@GetMapping( value = "/get"	)
	public Book getData() {

		System.out.println("Book ... get()");

		Book b = new Book();
		b.setBookId(101);
		b.setBookName("Maths");
		b.setBookPrice(500);

		return b;

	}

	@PostMapping(value="/save",consumes={"application/xml"})
	public ResponseEntity<String> addBook(@RequestBody Book b) throws JAXBException {
		
		System.out.println("Book is "+b.getBookName());
		
		return new ResponseEntity<>("Record Saved ...",HttpStatus.CREATED);
		

	}

}
