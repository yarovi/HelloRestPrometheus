package com.inamsay.HelloRestPrometheus.controller;


import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@Slf4j
@RestController
@RequestMapping("/api")
public class GreetingController {

    private final Counter greetingCounter;

    public GreetingController(MeterRegistry registry) {
        this.greetingCounter = registry.counter("greetings_total");
    }

    @GetMapping("/greet")
    public String greet(@RequestParam(defaultValue = "Mundo") String name) {
        greetingCounter.increment();

        String message="Hola " + name + ", bienvenido 🚀";
        log.info(message);
        return message;
    }
}
