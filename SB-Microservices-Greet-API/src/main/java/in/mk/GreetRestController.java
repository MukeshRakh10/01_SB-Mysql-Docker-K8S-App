package in.mk;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetRestController {
	
	@Autowired
	private Environment env;

	
	@GetMapping(value = "/greet")
	public String greetMsg() {
		String serverPort = env.getProperty("server.port");
		return "Good Morning !!! Mukesh .... "+serverPort;
	}

}
