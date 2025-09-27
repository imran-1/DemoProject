package com.demo.demoProject;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

	@GetMapping("/hello")
	public String getMessage() {
		return "Hello, How Are you.. welcome to the git repo";
	}
}
