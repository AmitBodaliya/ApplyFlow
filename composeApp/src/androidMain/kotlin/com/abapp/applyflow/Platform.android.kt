package com.abapp.applyflow


import android.annotation.SuppressLint
import android.content.Context
import android.os.Build
import android.util.Log
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.pdf.PdfRenderer
import android.os.ParcelFileDescriptor
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BrokenImage
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.core.view.WindowInsetsCompat
import com.russhwolf.settings.Settings
import com.russhwolf.settings.SharedPreferencesSettings
import java.io.File
import androidx.compose.runtime.*
import coil.compose.AsyncImagePainter
import coil.compose.rememberAsyncImagePainter
import com.abapp.applyflow.file.PlatformFile
import androidx.core.graphics.createBitmap
import android.content.ClipboardManager
import android.net.Uri
import androidx.core.content.FileProvider
import io.kamel.core.applicationContext
import java.net.URLEncoder


class AndroidPlatform : Platform {
    override val name: String = "Android ${Build.VERSION.SDK_INT}"
}

actual fun getPlatform(): Platform = AndroidPlatform()


@SuppressLint("StaticFieldLeak")
lateinit var androidContext: Context

fun initContext(context: Context) {
    androidContext = context
}


actual fun LogD(tag: String, message: String) {
    Log.d(tag, message)
}


actual fun LogE(tag: String, message: String) {
    Log.e(tag, message)
}


@Composable
actual fun KmpBackHandler(enabled: Boolean, onBack: () -> Unit) {
    BackHandler(enabled = enabled) { onBack() }
}



actual fun openLink(url: String) {
    val intent = Intent(Intent.ACTION_VIEW, url.toUri()).apply {
        flags = Intent.FLAG_ACTIVITY_NEW_TASK
    }
    androidContext.startActivity(intent)
}


actual fun provideSettings(): Settings {
    val factory = SharedPreferencesSettings.Factory(androidContext)
    return factory.create("main_settings")
}


actual fun deviceType(): String {
    return "ANDROID"
}


@Composable
actual fun isKeyboardVisible(): Boolean {
    val view = LocalView.current
    val ime = WindowInsetsCompat.toWindowInsetsCompat(view.rootWindowInsets)
        .isVisible(WindowInsetsCompat.Type.ime())

    return ime
}




actual fun getClipboardText(): String {
    val clipboard = androidContext.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager

    val clip = clipboard.primaryClip
    return clip?.getItemAt(0)?.text?.toString().orEmpty()
}



actual fun openEmailApp(
    to: String,
    subject: String,
    body: String
) {
    val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = "mailto:".toUri()
        putExtra(Intent.EXTRA_EMAIL, arrayOf(to))
        putExtra(Intent.EXTRA_SUBJECT, subject)
        putExtra(Intent.EXTRA_TEXT, body)
        setPackage("com.google.android.gm")
    }

    try {
        applicationContext?.startActivity(intent)
    } catch (e: Exception) {
        val fallbackIntent = Intent(Intent.ACTION_SENDTO).apply {
            data = "mailto:$to?subject=${Uri.encode(subject)}&body=${Uri.encode(body)}".toUri()
        }
        applicationContext?.startActivity(fallbackIntent)
    }
}


actual fun String.encodeUrl(): String {
    return URLEncoder.encode(this, "UTF-8")
}

actual fun shareText(text: String) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, text)
    }

    val chooser = Intent.createChooser(intent, "Share via")
    chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

    androidContext.startActivity(chooser)
}



actual fun sendMailWithAttachment(
    to: String,
    subject: String,
    body: String,
    filePath: String
) {
    val file = File(filePath)
    val uri = FileProvider.getUriForFile(androidContext, "${androidContext.packageName}.fileprovider", file)


    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "*/*"
        putExtra(Intent.EXTRA_EMAIL, arrayOf(to))
        putExtra(Intent.EXTRA_SUBJECT, subject)
        putExtra(Intent.EXTRA_TEXT, body)
        putExtra(Intent.EXTRA_STREAM, uri)
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }

    val chooser = Intent.createChooser(intent, "Send email")
    chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    androidContext.startActivity(chooser)
}





@Composable
actual fun NetworkImage(
    url: String,
    modifier: Modifier,
    contentScale: ContentScale
) {
    val painter = rememberAsyncImagePainter(model = url)
    val state = painter.state

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {

        Image(
            painter = painter,
            contentDescription = null,
            contentScale = contentScale,
            modifier = Modifier.matchParentSize()
        )

        when (state) {
            is AsyncImagePainter.State.Loading -> {
                CircularProgressIndicator()
            }

            is AsyncImagePainter.State.Error -> {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.BrokenImage,
                        contentDescription = "Image load failed",
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier.size(40.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Failed to load image",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            else -> Unit
        }
    }
}



@Composable
actual fun PdfPreview(
    file: PlatformFile,
    modifier: Modifier
) {
    val bitmap by produceState<Bitmap?>(null) {
        val tempFile = File.createTempFile("preview", ".pdf")
        tempFile.writeBytes(file.bytes)

        val renderer = PdfRenderer(
            ParcelFileDescriptor.open(tempFile, ParcelFileDescriptor.MODE_READ_ONLY)
        )

        val page = renderer.openPage(0)
        val bmp = createBitmap(page.width, page.height)
        page.render(bmp, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
        page.close()
        renderer.close()

        value = bmp
    }

    bitmap?.let {
        Image(
            bitmap = it.asImageBitmap(),
            contentDescription = "PDF Preview",
            modifier = modifier
        )
    }
}


//actual fun renderPdfFirstPage(bytes: ByteArray): ImageBitmap {
//    val renderer = PdfRenderer(
//        ParcelFileDescriptor.open(
//            tempFileFromBytes(androidContext, bytes),
//            ParcelFileDescriptor.MODE_READ_ONLY
//        )
//    )
//    val page = renderer.openPage(0)
//    val bitmap = createBitmap(page.width, page.height)
//    page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
//    page.close()
//    renderer.close()
//    return bitmap.asImageBitmap()
//}
//
//
//
//
//fun tempFileFromBytes(
//    context: Context,
//    bytes: ByteArray
//): File {
//    val file = File.createTempFile("preview", ".pdf", context.cacheDir )
//    FileOutputStream(file).use {
//        it.write(bytes)
//    }
//    return file
//}