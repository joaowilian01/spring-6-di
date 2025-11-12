package guru.springframework.spring6di.controllers;

import org.springframework.stereotype.Controller;

/**
 * Criado por, João Wilian
 * Data: 11/11/2025
 */
@Controller
public class MyController {

    public String sayHello() {
        System.out.println("I'm in the controller");

        return "Hello Everyone!!!";
    }
}
