package com.abapp.applyflow

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import com.abapp.applyflow.file.PlatformFile
import com.russhwolf.settings.Settings


interface Platform {
    val name: String
}

expect fun getPlatform(): Platform


expect fun LogD(tag: String, message: String)
expect fun LogE(tag: String, message: String)

@Composable
expect fun KmpBackHandler(enabled: Boolean = true, onBack: () -> Unit)


expect fun openLink(url: String)


expect fun provideSettings(): Settings

expect fun deviceType(): String

@Composable
expect fun isKeyboardVisible(): Boolean


expect fun getClipboardText(): String


expect fun openEmailApp(
    to: String,
    subject: String,
    body: String
)


expect fun String.encodeUrl(): String

expect fun shareText(text: String)


expect fun sendMailWithAttachment(
    to: String,
    subject: String,
    body: String,
    filePath: String
)




@Composable
expect fun NetworkImage(
    url: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop
)


@Composable
expect fun PdfPreview(
    file: PlatformFile,
    modifier: Modifier = Modifier
)
