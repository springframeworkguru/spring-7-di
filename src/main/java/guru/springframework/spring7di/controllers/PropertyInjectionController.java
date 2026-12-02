package guru.springframework.spring7di.controllers;

import guru.springframework.spring7di.services.GreetingService;

public class PropertyInjectionController {

    GreetingService greetingService;

    public String sayHello(){
        return greetingService.sayGreeting();
    }
}
