package com.abapp.applyflow.model

data class ClipboardItem(
    val id: String,
    val title: String,
    val content: String,
    val iconUrl: String?,
    val isPinned: Boolean,
)