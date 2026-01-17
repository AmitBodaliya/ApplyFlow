@file:OptIn(ExperimentalForeignApi::class)
package com.abapp.applyflow.file


import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import kotlinx.coroutines.suspendCancellableCoroutine
import platform.Foundation.*
import platform.UIKit.*
import kotlinx.cinterop.*
import kotlin.coroutines.resume
import platform.darwin.NSObject
import platform.UniformTypeIdentifiers.UTType
import platform.UIKit.UIDocumentPickerViewController



actual class PlatformFile(
    actual val name: String = "",
    actual val bytes: ByteArray = ByteArray(0),
    actual val mimeType: String = ""
)




/////////  PDF ////////

@Composable
actual fun rememberPdfPicker(): FilePicker =
    remember {
        object : FilePicker {
            override suspend fun pick(): PlatformFile?{
                val pdfType = UTType.typeWithIdentifier("com.adobe.pdf")!!
                return iosPickFile(listOf(pdfType) )
            }
        }
    }



@Composable
actual fun rememberPdfDocPicker(): FilePicker =
    remember {
        object : FilePicker {
            override suspend fun pick(): PlatformFile?{

                val pdfType = UTType.typeWithIdentifier("com.adobe.pdf")!!
                val docType = UTType.typeWithIdentifier("com.microsoft.word.doc")!!
                val docxType = UTType.typeWithIdentifier("org.openxmlformats.wordprocessingml.document")!!

                return iosPickFile(listOf( pdfType, docType, docxType ) )
            }
        }
    }




private suspend fun iosPickFile(types: List<UTType>): PlatformFile? =
    suspendCancellableCoroutine { cont ->

        val picker = UIDocumentPickerViewController(
            forOpeningContentTypes = types
        )

        val delegate = object : NSObject(),
            UIDocumentPickerDelegateProtocol {

            override fun documentPicker(
                controller: UIDocumentPickerViewController,
                didPickDocumentsAtURLs: List<*>
            ) {
                val url = didPickDocumentsAtURLs.firstOrNull() as? NSURL
                val data = url?.let { NSData.dataWithContentsOfURL(it) }

                cont.resume(
                    data?.let {
                        PlatformFile(
                            name = url.lastPathComponent ?: "file",
                            bytes = it.readBytes(),
                            mimeType = "application/octet-stream"
                        )
                    }
                )
            }

            override fun documentPickerWasCancelled(
                controller: UIDocumentPickerViewController
            ) {
                cont.resume(null)
            }
        }

        picker.delegate = delegate
        UIApplication.sharedApplication
            .keyWindow
            ?.rootViewController
            ?.presentViewController(picker, true, null)
    }













//data

private fun NSData.readBytes(): ByteArray {
    val bytes = ByteArray(length.toInt())
    bytes.usePinned {
        getBytes(it.addressOf(0), length)
    }
    return bytes
}