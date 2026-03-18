package in.mk;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeRestController {
	
	@Autowired
	private FeignRestCotroller feignRestController;

	@GetMapping("/welcome")
	public String welcomeMsg() {
		String welcomeMsg = feignRestController.greetMsg();
		return  welcomeMsg + " Welcome ....";
	}
	

}
