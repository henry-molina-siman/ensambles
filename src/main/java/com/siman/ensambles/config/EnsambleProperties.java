package com.siman.ensambles.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Binding de todo el namespace ensamble.* de application.yaml (SPEC.md §5).
 */
@ConfigurationProperties(prefix = "ensamble")
public record EnsambleProperties(Adapter adapter, Origenes origenes) {

    public record Adapter(String modo, SolutionOne solutionone, Stub stub) {

        public record SolutionOne(
                String baseUrl,
                String tokenPath,
                String uploadPath,
                String usuario,
                String password,
                String rutaBase,
                Reintentos reintentos) {

            public record Reintentos(Integer maxIntentos, Long backoffInicialMs, Integer backoffMultiplicador) {
            }
        }

        public record Stub(String directorioSalida) {
        }
    }

    public record Origenes(Wms wms, Guias guias) {

        public record Wms(String mecanismo, Polling polling) {

            public record Polling(Boolean habilitado, Integer intervaloSegundos) {
            }
        }

        public record Guias(Auth auth) {

            public record Auth(String tipo, String apiKey) {
            }
        }
    }
}
