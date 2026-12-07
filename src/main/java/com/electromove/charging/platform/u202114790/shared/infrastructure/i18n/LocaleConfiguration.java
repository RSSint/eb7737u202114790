package com.electromove.charging.platform.u202114790.shared.infrastructure.i18n;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.i18n.AcceptHeaderLocaleResolver;

import java.util.List;
import java.util.Locale;

/**
 * Configures English and Spanish locales supported by the API.
 *
 * @author RSSint
 */
@Configuration
public class LocaleConfiguration {
    @Bean
    public LocaleResolver localeResolver() {
        AcceptHeaderLocaleResolver resolver = new AcceptHeaderLocaleResolver();
        resolver.setDefaultLocale(Locale.ENGLISH);
        resolver.setSupportedLocales(List.of(Locale.ENGLISH, Locale.US,
                Locale.forLanguageTag("es"), Locale.forLanguageTag("es-PE")));
        return resolver;
    }
}
