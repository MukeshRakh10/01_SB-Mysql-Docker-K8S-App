package in.mk.security;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MsgRestController {

	@GetMapping("/loginCheck")
	public String loginPage() {
		return "<h1>Login Page Loaded.....</h1>";
	}

	@GetMapping("/contact")
	public String contact() {
		return "Call Us : 8767982683";
	}
	
	@GetMapping("/hi")
	public String sayHi() {
		return "Hi, How are you ?";
	}
	
	@GetMapping("/hello")
	public String sayHello() {
		return "Hello, How are you ?";
	}


}
