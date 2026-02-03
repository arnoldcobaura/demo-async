package com.emmpresa.demo_async;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class TareaAsyncService {

    @Async
    public void tareaLenta() throws InterruptedException {
        System.out.println("Inicio tarea async - hilo (demora 5 segundos): " + Thread.currentThread().getName());
        Thread.sleep(5000); // Simula una tarea pesada que demora 5 segundos
        System.out.println("Fin tarea async");
    }
}
