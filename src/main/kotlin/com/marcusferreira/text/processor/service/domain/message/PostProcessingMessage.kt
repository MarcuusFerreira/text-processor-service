package com.marcusferreira.text.processor.service.domain.message

import java.util.UUID

data class PostProcessingMessage(
    val postId: UUID,
    val postBody: String,
)
