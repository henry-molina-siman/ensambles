package com.siman.ensambles;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// SPEC.md §2 usa el paquete base "com.siman.ensamble" (singular); esta
// implementación usa "com.siman.ensambles" (plural) para coincidir con el
// artifactId/groupId/application.name ya fijados por el skeleton inicial de
// Spring Initializr. Recomendado corregir SPEC.md para que coincida.
@SpringBootApplication
public class EnsamblesApplication {

    public static void main(String[] args) {
        SpringApplication.run(EnsamblesApplication.class, args);
    }

}
