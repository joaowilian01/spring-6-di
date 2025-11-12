package guru.springframework.spring6di.services;

/**
 * Criado por, João Wilian
 * Data: 11/11/2025
 */
public class GreetingServiceImpl implements GreetingService {

    @Override
    public String sayGreeting() {
        return "Hello Everyone From Base Service!!!";
    }
}
