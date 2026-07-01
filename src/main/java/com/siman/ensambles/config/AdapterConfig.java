package com.siman.ensambles.config;

import com.siman.ensambles.adapter.PartnerEnsambleAdapter;
import com.siman.ensambles.adapter.solutionone.SolutionOneMapper;
import com.siman.ensambles.adapter.solutionone.SolutionOneRealAdapter;
import com.siman.ensambles.adapter.solutionone.SolutionOneStubAdapter;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.ObjectMapper;

/**
 * Selector explícito vía ensamble.adapter.modo (stub|real) - no @Profile
 * directo en las clases del adapter, para que modo pueda anularse
 * independientemente del perfil activo (SPEC.md §5).
 */
@Configuration
@EnableConfigurationProperties(EnsambleProperties.class)
public class AdapterConfig {

    @Bean
    @ConditionalOnProperty(prefix = "ensamble.adapter", name = "modo", havingValue = "stub", matchIfMissing = true)
    public PartnerEnsambleAdapter solutionOneStubAdapter(EnsambleProperties props, ObjectMapper objectMapper, SolutionOneMapper mapper) {
        return new SolutionOneStubAdapter(props.adapter().stub(), objectMapper, mapper);
    }

    @Bean
    @ConditionalOnProperty(prefix = "ensamble.adapter", name = "modo", havingValue = "real")
    public PartnerEnsambleAdapter solutionOneRealAdapter(EnsambleProperties props) {
        return new SolutionOneRealAdapter(props.adapter().solutionone());
    }
}
