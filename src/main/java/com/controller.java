package com;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class controller {
	@GetMapping(value="/get")
	public String gethello() {
		return "hello world";
	}

		@GetMapping(value="/get1/{a}")
		public String gethello1(@PathVariable String a) {
			return "hello"+a;
		}
		
	@GetMapping(value="/get2")
	public String gethello2(@RequestParam String a,@RequestParam String b) {
		return "hello"+a+" "+b;			
		
	}
		
	
	@GetMapping(value="/get3")
	public Employe gethello2(@RequestBody Employe a) {
		return a;
	}
	@GetMapping(value="/get4")
	public List<Employe>gethello2(@RequestBody List<Employe>a){
		return a;
	}
	@GetMapping(value="/get5/{c}/{d}")
	public Integer gethello2(@PathVariable int c,@PathVariable int d) {
		if(c>d) {
			return c;
		}
		else {
			return d;
			
		}
		
		
	}
		
	
	
}


	

