package in.mk;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "GREET-API")
public interface FeignRestCotroller {

	@GetMapping("/greet")
	public String greetMsg();
}
