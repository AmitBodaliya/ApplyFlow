package com.abapp.applyflow.file

import androidx.compose.runtime.Composable




expect class PlatformFile {
    val name: String
    val bytes: ByteArray
    val mimeType: String
}






interface FilePicker {
    suspend fun pick(): PlatformFile?
}



//pdf
@Composable
expect fun rememberPdfPicker(): FilePicker


//pdf, docs
@Composable
expect fun rememberPdfDocPicker(): FilePicker


