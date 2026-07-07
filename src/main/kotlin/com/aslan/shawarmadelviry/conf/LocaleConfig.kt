package com.aslanjavasky.shawarmadelviry.conf

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.servlet.LocaleResolver
import org.springframework.web.servlet.config.annotation.InterceptorRegistry
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor
import org.springframework.web.servlet.i18n.SessionLocaleResolver
import java.util.*

@Configuration
class LocaleConfig : WebMvcConfigurer {

    // определим локаль
    @Bean
    fun localeResolver():LocaleResolver{
        val slr=SessionLocaleResolver()
        slr.setDefaultLocale(Locale.forLanguageTag("ru-RU"))
        return slr
    }

    // реакция на изменение языка (локали)
    @Bean
    fun localeChangeInterceptor():LocaleChangeInterceptor{
        val localeChangeInterceptor=LocaleChangeInterceptor()
        localeChangeInterceptor.paramName="lang"
        return localeChangeInterceptor
    }

    // регистратор Interceptor (переопределен из WebMvcConfigurer)
    override fun addInterceptors(registry: InterceptorRegistry) {
        registry.addInterceptor(localeChangeInterceptor())
    }
}