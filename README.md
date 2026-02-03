# Demo Async - Spring Boot

Aplicación de demostración de procesamiento asincrónico con Spring Boot.

## Descripción

Este proyecto ilustra cómo usar `@Async` en Spring Boot para ejecutar tareas de larga duración sin bloquear las peticiones HTTP. El endpoint responde inmediatamente mientras la tarea se ejecuta en background.

## Características

- **Endpoint asincrónico**: `/async` - Responde inmediatamente mientras procesa una tarea en background
- **Tarea simulada**: Demora 5 segundos para simular una operación pesada
- **Logging**: Imprime mensajes en consola para visualizar el hilo de ejecución

## Estructura del Proyecto

```
src/main/java/com/emmpresa/demo_async/
├── DemoAsyncApplication.java      # Aplicación principal con @EnableAsync
├── DemoController.java            # Controlador REST
└── TareaAsyncService.java         # Servicio con método @Async
```

## Requisitos

- Java 21+
- Maven 3.6+

## Instalación y Ejecución

1. **Compilar el proyecto**:
   ```bash
   ./mvnw clean compile
   ```

2. **Ejecutar la aplicación**:
   ```bash
   ./mvnw spring-boot:run
   ```

   La aplicación estará disponible en `http://localhost:8080`

## Uso

### Llamar al endpoint asincrónico

```bash
curl http://localhost:8080/async
```

**Respuesta inmediata**:
```
Request respondida inmediatamente
```

**Logs en consola** (después de ~5 segundos):
```
Inicio tarea async - hilo (demora 5 segundos): task-1
Fin tarea async
```

## Cómo Funciona

1. El cliente hace una petición GET a `/async`
2. El controlador llama a `service.tareaLenta()` (método marcado con `@Async`)
3. El método se ejecuta en un hilo separado (thread pool)
4. El controlador retorna inmediatamente sin esperar
5. La tarea continúa ejecutándose en background

## Configuración

- **Puerto**: 8080 (por defecto)
- **Timeout de tarea**: 5 segundos
- **Thread pool**: Configurado automáticamente por Spring Boot

## Notas

- La anotación `@EnableAsync` en `DemoAsyncApplication` habilita el procesamiento asincrónico
- La anotación `@Async` en el método `tareaLenta()` indica que debe ejecutarse en un hilo separado
- Los logs de la tarea aparecen en la terminal donde se ejecuta la aplicación
