package com.example.CICD.Arith;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/cicd")
public class Arithmetic {
@GetMapping("/arith")
public String add() {
	return "hello";
}
@GetMapping("/add/{A}/{B}")
public String add(@PathVariable("A")int a,@PathVariable("B")int b) {
	return "Addition =" +(a+b);
}
}
