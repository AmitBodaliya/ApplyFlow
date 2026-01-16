package com.abapp.applyflow.model

data class ClipboardItem(
    val id: String,
    val title: String,
    val url: String,
    val iconUrl: String?,
    val isPinned: Boolean,
    val createdAt: Long
)
