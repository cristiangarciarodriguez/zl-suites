package com.zl.zlsuitesapi.config;

import net.datafaker.Faker;

import java.util.Locale;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FakerConfig {

    @Bean
    public Faker faker() {
        return new Faker(Locale.forLanguageTag("es"));
    }
}
