package guru.springframework.spring6di.services;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

/**
 * Criado por, João Wilian
 * Data: 15/11/2025
 */
@Profile({"DEV", "default"})
@Service
public class DevEnvironment implements EnvironmentService {

    @Override
    public String getEnv() {
        return "DEV";
    }
}
