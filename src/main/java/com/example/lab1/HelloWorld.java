package com.example.lab1;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
@RestController
public class HelloWorld {

    @GetMapping("/hello")
    public String HelloWord(){
        return "Hello World hihi";
    }
}
