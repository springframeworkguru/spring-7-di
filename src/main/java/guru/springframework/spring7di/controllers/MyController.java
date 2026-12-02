package guru.springframework.spring7di.controllers;

import org.springframework.stereotype.Controller;

@Controller
public class MyController {

    public String sayHello(){
        System.out.println("im in thr Controller");

        return  "hello everyone!!!";
    }
}
