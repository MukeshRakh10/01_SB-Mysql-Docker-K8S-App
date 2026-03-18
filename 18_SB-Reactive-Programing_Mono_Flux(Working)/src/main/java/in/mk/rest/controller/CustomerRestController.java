package in.mk.rest.controller;

import java.time.Duration;
import java.util.Date;
import java.util.stream.Stream;

import javax.print.attribute.standard.Media;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.yaml.snakeyaml.util.Tuple;

import in.mk.binding.CustomerEvent;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.util.function.Tuple2;

@RestController
public class CustomerRestController {

	@GetMapping(value = "/event",produces = MediaType.APPLICATION_JSON_VALUE)
	public Mono<CustomerEvent> getEvent() {
 		CustomerEvent event = new CustomerEvent("John ",new Date());
		return Mono.justOrEmpty(event);
	}

	@GetMapping(value = "/events",produces = MediaType.TEXT_EVENT_STREAM_VALUE)
	public ResponseEntity<Flux<CustomerEvent>> getEvents() {
		CustomerEvent event = new CustomerEvent("Smith ",new Date());
		
		//Create stream object to send data
		Stream<CustomerEvent> customerStream = Stream.generate(() -> event);
	
		//Create flux object with stream
		Flux<CustomerEvent> customerFlux = Flux.fromStream(customerStream);
		
		//Setting Response Interval
		Flux<Long> interval = Flux.interval(Duration.ofSeconds(3));
		
		//Combine Flux Interval and Customer Flux 
		Flux<Tuple2<Long, CustomerEvent>> zip = Flux.zip(interval, customerFlux);
		
		//Getting Flux value from the zip
		Flux<CustomerEvent> fluxMap = zip.map(Tuple2::getT2);
		
		//Return Flux Response
		return new ResponseEntity<Flux<CustomerEvent>>(fluxMap, HttpStatus.OK);
	}

	

}
