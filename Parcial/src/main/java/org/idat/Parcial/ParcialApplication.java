package org.idat.Parcial;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ParcialApplication {
    public static void main(String[] args) {
        var ctx = SpringApplication.run(ParcialApplication.class, args);
        System.out.println("✅ API activa en: http://localhost:8287/solicitudes");
        System.out.println("✅ Documentacion de endpoint en Swagger:http://localhost:8287/swagger-ui/index.html#/");

        Runtime.getRuntime().addShutdownHook(new Thread(() ->
                System.out.println("🚫 API cerrada correctamente.")));
    }
}
