package com.emmpresa.demo_async;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    private final TareaAsyncService service;

    public DemoController(TareaAsyncService service) {
        this.service = service;
    }

    @GetMapping("/async")
    public String ejecutarAsync() throws InterruptedException {
        service.tareaLenta();
        return "Request respondida inmediatamente";
    }
}
