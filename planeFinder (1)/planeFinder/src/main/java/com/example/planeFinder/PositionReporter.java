package com.example.planeFinder;

import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Flux;

import java.io.IOException;
import java.util.List;
import java.util.function.Supplier;

@AllArgsConstructor
@Configuration
public class PositionReporter {
    private final PlaneFinderService pfService;

    @Bean
    Supplier<Flux<Aircraft>> reportPosition() {
        return () -> {
            try {
                return pfService.getAircraft();
            } catch (ExceptionInInitializerError e) {
                e.printStackTrace();
            }
            return List.of();
        };
    }

}

