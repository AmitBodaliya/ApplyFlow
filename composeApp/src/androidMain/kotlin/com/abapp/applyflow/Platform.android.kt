package com.abapp.applyflow


import android.annotation.SuppressLint
import android.content.Context
import android.os.Build
import android.util.Log
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import android.content.Intent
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.core.view.WindowInsetsCompat
import com.russhwolf.settings.Settings
import com.russhwolf.settings.SharedPreferencesSettings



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




@Composable
actual fun NetworkImage(
    url: String,
    modifier: Modifier,
    contentScale: ContentScale
) {
    val painter = coil.compose.rememberAsyncImagePainter(model = url)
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
            is coil.compose.AsyncImagePainter.State.Loading -> {
                CircularProgressIndicator()
            }

            is coil.compose.AsyncImagePainter.State.Error -> {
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
