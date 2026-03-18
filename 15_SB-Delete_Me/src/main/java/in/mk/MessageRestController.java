package in.mk;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageRestController {
	
	@Autowired
	private MyComponent myComp;
	
	@Autowired
	private MessageService msgService;
	
	
	@GetMapping("/msg")
	public String message() {
		String name = myComp.getName();
		String message = msgService.message();
		return "<h1>"+message+" "+name+ "</h1>";
	}
	

}
