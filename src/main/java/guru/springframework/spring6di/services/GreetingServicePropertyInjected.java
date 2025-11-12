package guru.springframework.spring6di.services;

import org.springframework.stereotype.Service;

/**
 * Criado por, João Wilian
 * Data: 11/11/2025
 */
@Service("propertyGreetingService")
public class GreetingServicePropertyInjected implements GreetingService {

    @Override
    public String sayGreeting() {
        return "Friends don't let friends do property injection!!!!";
    }
}
