package com.rober.operacion.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration  // Anotación que indica que esta clase es de configuración
public class ModelMapperConfig {

    @Bean  // Define el bean para que esté disponible en toda la aplicación
    public ModelMapper modelMapper() {
        return new ModelMapper();  // Retorna una nueva instancia de ModelMapper
    }
}
