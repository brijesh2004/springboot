package com.leanspringboot.lerningSpringBoot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorld {

    @GetMapping("/")
    public String helloWorld(){
        return "Hello From Spring Brijesh Singh";
    }
}
