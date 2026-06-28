package com.example.demo;
@RestController
public class helloController {
     @RequestMapping("/")
    public String niceDay(){
        return "niceDay";
    }
    @RequestMapping("/hello")
    public String hello(){
        return "Hello World";
    }
      @RequestMapping("/uuu")
    public String uuu(){
        return "uuu";
    }
    

}
