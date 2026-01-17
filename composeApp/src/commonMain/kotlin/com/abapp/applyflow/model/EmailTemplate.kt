package com.abapp.applyflow.model


data class MailData(
    var from: String,
    var to: String,
    var template: EmailTemplate,
    var resumeName: String
)


data class EmailTemplate(
    val id: Int,
    val title: String,
    val subject: String,
    val body: String
)

