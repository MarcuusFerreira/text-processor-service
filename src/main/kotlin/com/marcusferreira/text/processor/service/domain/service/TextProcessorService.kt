package com.marcusferreira.text.processor.service.domain.service

import com.marcusferreira.text.processor.service.domain.message.PostProcessingMessage
import com.marcusferreira.text.processor.service.domain.message.PostProcessingResultMessage
import com.marcusferreira.text.processor.service.infra.rabbitmq.RabbitMQExchangeConfig.Companion.EXCHANGE_NAME
import org.springframework.amqp.rabbit.core.RabbitTemplate
import org.springframework.stereotype.Service

@Service
class TextProcessorService(
    private val rabbitTemplate: RabbitTemplate
) {

    companion object {
        const val RK_POST_RESULT = "post-result"
    }

    fun processText(message: PostProcessingMessage) {
        val wordsNumber = message.postBody.split(' ').count()
        val calculatedValue = wordsNumber * 0.1
        val postResult = PostProcessingResultMessage(
            postId = message.postId,
            wordCount = wordsNumber,
            calculatedValue = calculatedValue,
        )
        rabbitTemplate.convertAndSend(
            EXCHANGE_NAME,
            RK_POST_RESULT,
            postResult
        )
    }

}