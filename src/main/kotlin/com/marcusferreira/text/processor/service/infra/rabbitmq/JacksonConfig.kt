package com.marcusferreira.text.processor.service.infra.rabbitmq

import org.springframework.amqp.support.converter.JacksonJsonMessageConverter
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import tools.jackson.databind.json.JsonMapper

@Configuration
class JacksonConfig {

    @Bean
    fun jsonMapper(): JsonMapper {
        return JsonMapper()
    }

    @Bean
    fun jacksonJsonMessageConverter(mapper: JsonMapper): JacksonJsonMessageConverter {
        return JacksonJsonMessageConverter(mapper)
    }

}