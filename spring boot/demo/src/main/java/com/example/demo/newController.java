package com.example.demo;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class newController {
    @GetMapping("/mmm")
    public String mmm(){
        return "mmm";
    }
     @GetMapping("/nnn")
    public String nnn(){
        return "nnn";
    }
}
