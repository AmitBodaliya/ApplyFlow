package com.abapp.applyflow.file

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import androidx.compose.runtime.*
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.CompletableDeferred




actual class PlatformFile(
    actual val name: String,
    actual val bytes: ByteArray,
    actual val mimeType: String
)




private fun Uri.toPlatformFile(context: Context): PlatformFile? {
    val resolver = context.contentResolver

    val bytes = resolver.openInputStream(this)?.use { it.readBytes() }
        ?: return null

    val mimeType = resolver.getType(this) ?: "application/octet-stream"

    val name = runCatching {
        resolver.query(this, null, null, null, null)
            ?.use { cursor ->
                val nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                if (nameIndex != -1 && cursor.moveToFirst()) {
                    cursor.getString(nameIndex)
                } else null
            }
    }.getOrNull() ?: lastPathSegment ?: "file"

    return PlatformFile(
        name = name,
        bytes = bytes,
        mimeType = mimeType
    )
}





/////// PICK PDF

@Composable
actual fun rememberPdfPicker(): FilePicker {
    val context = LocalContext.current
    val deferred = remember { CompletableDeferred<PlatformFile?>() }

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        deferred.complete(uri?.toPlatformFile(context))
    }

    return remember {
        object : FilePicker {
            override suspend fun pick(): PlatformFile? {
                launcher.launch(arrayOf("application/pdf"))
                return deferred.await()
            }
        }
    }
}




@Composable
actual fun rememberPdfDocPicker(): FilePicker {
    val context = LocalContext.current
    val deferred = remember { CompletableDeferred<PlatformFile?>() }

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        deferred.complete(uri?.toPlatformFile(context))
    }

    return remember {
        object : FilePicker {
            override suspend fun pick(): PlatformFile? {
                launcher.launch(
                    arrayOf(
                        "application/pdf",
                        "application/msword",
                        "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
                    )
                )
                return deferred.await()
            }
        }
    }
}



