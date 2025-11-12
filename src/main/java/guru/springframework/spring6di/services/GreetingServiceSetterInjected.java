package guru.springframework.spring6di.services;

import org.springframework.stereotype.Service;

/**
 * Criado por, João Wilian
 * Data: 11/11/2025
 */
@Service("setterGreetingService")
public class GreetingServiceSetterInjected implements GreetingService {

    @Override
    public String sayGreeting() {
        return "Hey I'm Setting a Greeting!!!";
    }
}
