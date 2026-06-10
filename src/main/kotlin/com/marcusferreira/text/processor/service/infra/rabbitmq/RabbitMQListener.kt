package com.marcusferreira.text.processor.service.infra.rabbitmq

import com.marcusferreira.text.processor.service.domain.message.PostProcessingMessage
import com.marcusferreira.text.processor.service.domain.service.TextProcessorService
import org.springframework.amqp.rabbit.annotation.RabbitListener
import org.springframework.messaging.handler.annotation.Payload
import org.springframework.stereotype.Component

@Component
class RabbitMQListener(
    private val textProcessorService: TextProcessorService
) {

    companion object {
        const val TEXT_PROCESSOR_NAME = "text-processor-service.post-processing.v1"
        const val TEXT_PROCESSOR_QUEUE = "$TEXT_PROCESSOR_NAME.q"
    }

    @RabbitListener(queues = [TEXT_PROCESSOR_QUEUE])
    fun handleTextProcessing(
        @Payload payload: PostProcessingMessage
    ) {
        textProcessorService.processText(payload)
    }

}