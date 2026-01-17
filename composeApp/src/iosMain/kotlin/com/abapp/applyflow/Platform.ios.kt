package com.abapp.applyflow

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.viewinterop.UIKitView
import com.abapp.applyflow.file.PlatformFile
import com.russhwolf.settings.NSUserDefaultsSettings
import com.russhwolf.settings.Settings
import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.*
import platform.darwin.*
import platform.PDFKit.*
import platform.UIKit.UIApplication
import platform.UIKit.UIDevice
import platform.UIKit.UIImage
import platform.UIKit.UIImageView
import platform.UIKit.UIKeyboardWillHideNotification
import platform.UIKit.UIKeyboardWillShowNotification
import platform.UIKit.UIPasteboard
import platform.UIKit.UIViewContentMode
import platform.darwin.dispatch_async
import platform.darwin.dispatch_get_main_queue
import platform.Foundation.NSData
import platform.Foundation.create
import kotlinx.cinterop.*
import platform.UIKit.*
import platform.Foundation.NSCharacterSet
import platform.Foundation.stringByAddingPercentEncodingWithAllowedCharacters
import platform.CoreGraphics.CGRectMake
import platform.UIKit.*



class IOSPlatform: Platform {
    override val name: String = UIDevice.currentDevice.systemName() + " " + UIDevice.currentDevice.systemVersion
}

actual fun getPlatform(): Platform = IOSPlatform()



actual fun LogD(tag: String, message: String) {
    NSLog("[$tag] $message")
}
actual fun LogE(tag: String, message: String) {
    NSLog("[$tag] $message")
}



@Composable
actual fun KmpBackHandler(enabled: Boolean, onBack: () -> Unit) {
}



actual fun openLink(url: String) {
    val url = NSURL.URLWithString(url) ?: return

    dispatch_async(dispatch_get_main_queue()) {
        UIApplication.sharedApplication.openURL(
            url,
            options = emptyMap<Any?, Any?>(),
            completionHandler = null
        )
    }
}


actual fun provideSettings(): Settings {
    val factory = NSUserDefaultsSettings.Factory()
    return factory.create("main_settings")
}


actual fun deviceType(): String {
    return "IOS"
}



@Composable
actual fun isKeyboardVisible(): Boolean {
    val visible = remember { mutableStateOf(false) }

    DisposableEffect(Unit) {

        val center = NSNotificationCenter.defaultCenter

        val showObserver = center.addObserverForName(
            name = UIKeyboardWillShowNotification,
            `object` = null,
            queue = NSOperationQueue.mainQueue()
        ) {
            visible.value = true
        }

        val hideObserver = center.addObserverForName(
            name = UIKeyboardWillHideNotification,
            `object` = null,
            queue = NSOperationQueue.mainQueue()
        ) {
            visible.value = false
        }

        onDispose {
            center.removeObserver(showObserver)
            center.removeObserver(hideObserver)
        }
    }

    return visible.value
}


actual fun getClipboardText(): String {
    return UIPasteboard.generalPasteboard.string ?: ""
}




actual fun openEmailApp(
    to: String,
    subject: String,
    body: String
) {
    val encodedSubject = "subject.encodeURLQueryComponent()"
    val encodedBody = "body.encodeURLQueryComponent()"

    val mailUrlString =
        "mailto:$to?subject=$encodedSubject&body=$encodedBody"

    val mailUrl = NSURL.URLWithString(mailUrlString)
    val app = UIApplication.sharedApplication

    if (mailUrl != null && app.canOpenURL(mailUrl)) {
        app.openURL(mailUrl)
    }
}


actual fun String.encodeUrl(): String {
    return (this as NSString)
        .stringByAddingPercentEncodingWithAllowedCharacters(
            NSCharacterSet.URLQueryAllowedCharacterSet
        ) ?: this
}




@OptIn(ExperimentalForeignApi::class)
actual fun shareText(text: String) {
    val activityItems = listOf(text)
    val activityViewController = UIActivityViewController(activityItems, null)

    (UIApplication.sharedApplication.windows().first() as UIWindow?)?.rootViewController?.presentViewController(
        activityViewController as UIViewController,
        animated = true,
        completion = null,
    )

}


//fun getRootViewController(): UIViewController? {
//    val appDelegate = UIApplication.sharedApplication.delegate
//    return appDelegate?.window?.rootViewController
//}




//actual fun openLink(url: String) {
//    val url = NSURL.URLWithString(url) ?: return
//
//    dispatch_async(dispatch_get_main_queue()) {
//        UIApplication.sharedApplication.openURL(
//            url,
//            options = emptyMap<Any?, Any?>(),
//            completionHandler = null
//        )
//    }
//}




@OptIn(ExperimentalForeignApi::class)
actual fun sendMailWithAttachment(
    to: String,
    subject: String,
    body: String,
    filePath: String
) {
    val fileUrl = NSURL.fileURLWithPath(filePath)


    dispatch_async(dispatch_get_main_queue()) {

        val items = listOf(
            "To: $to\nSubject: $subject\n\n$body",
            fileUrl
        )

        val controller = UIActivityViewController(
            activityItems = items,
            applicationActivities = null
        )

        // iPad fix
        controller.popoverPresentationController?.apply {
            sourceView = UIApplication.sharedApplication.keyWindow
            sourceRect = CGRectMake(0.0, 0.0, 1.0, 1.0)
        }

        UIApplication.sharedApplication.keyWindow
            ?.rootViewController
            ?.presentViewController(controller, true, null)
    }
}







@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun NetworkImage(
    url: String,
    modifier: Modifier,
    contentScale: ContentScale
) {
    var uiImage by remember(url) { mutableStateOf<UIImage?>(null) }
    var isLoading by remember(url) { mutableStateOf(true) }

    LaunchedEffect(url) {
        isLoading = true

        val nsUrl = NSURL(string = url)
        NSURLSession.sharedSession.dataTaskWithURL(nsUrl) { data, _, _ ->
            val image = data?.let { UIImage(data = it) }
            dispatch_async(dispatch_get_main_queue()) {
                uiImage = image
                isLoading = false
            }
        }.resume()
    }

    UIKitView(
        modifier = modifier,
        factory = {
            UIImageView().apply {
                contentMode = UIViewContentMode.UIViewContentModeScaleAspectFill
                clipsToBounds = true
            }
        },
        update = { imageView ->
            when {
                isLoading -> {
                    imageView.image = UIImage.imageNamed("placeholder")
                }
                uiImage != null -> {
                    imageView.image = uiImage
                }
                else -> {
                    imageView.image = UIImage.imageNamed("error")
                }
            }
        }
    )
}


@Composable
actual fun PdfPreview(
    file: PlatformFile,
    modifier: Modifier
) {
    UIKitView(
        modifier = modifier,
        factory = {
            val data = file.bytes.toNSData()
            val document = PDFDocument(data)
            val pdfView = PDFView()

            pdfView.document = document
            pdfView.autoScales = true

            pdfView
        }
    )
}



@OptIn(ExperimentalForeignApi::class)
fun ByteArray.toNSData(): NSData =
    memScoped {
        NSData.create(
            bytes = allocArrayOf(this@toNSData),
            length = this@toNSData.size.toULong()
        )
    }
