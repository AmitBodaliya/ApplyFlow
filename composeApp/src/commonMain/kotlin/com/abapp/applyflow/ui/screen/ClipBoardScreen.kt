package com.abapp.applyflow.ui.screen

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp
import com.abapp.applyflow.NetworkImage
import com.abapp.applyflow.data.StaticData
import com.abapp.applyflow.getClipboardText
import com.abapp.applyflow.model.ClipboardItem
import com.abapp.applyflow.openLink
import com.abapp.applyflow.shareText
import com.abapp.applyflow.ui.dialog.SelectOptionDialog
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


@Composable
fun ClipBoardScreen(

) {
    //scope
    val scope = rememberCoroutineScope()


    //data items
    val items = remember {
        mutableStateListOf<ClipboardItem>().apply {
            addAll(StaticData.sampleClipboardItems())
        }
    }
    val sortedItems = items.sortedByDescending { it.isPinned }

//    fun togglePin(itemId: String) {
//        items = items.map {
//            if (it.id == itemId) it.copy(isPinned = !it.isPinned) else it
//        }.sortedByDescending { it.isPinned }
//    }




    //clipboard manager
    val clipboardManager = LocalClipboardManager.current



    //long click
    var showActionDialog by remember { mutableStateOf(false) }
    var selectedItem by remember { mutableStateOf<ClipboardItem?>(null) }




    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        LazyColumn {
            itemsIndexed(sortedItems) { index, item ->
                var copied by remember { mutableStateOf(false) }

                //copy to clipboard
                fun copyText(){
                    scope.launch {
                        //if first item
                        if (index == 0) {
                            val text = getClipboardText()
                            items[0] = ClipboardItem("0", "Clipboard", text, "", true)
                        }
                        //others
                        else {
                            copied = true
                            clipboardManager.setText(AnnotatedString(item.content))
                            delay(1200)
                            copied = false
                        }
                    }
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .clip(RoundedCornerShape(12.dp))
                ) {
                    Row(
                        modifier = Modifier
                            .combinedClickable(
                                onClick = {
                                    copyText()
                                },
                                onLongClick = {
                                    selectedItem = item
                                    showActionDialog = true
                                }
                            )
                            .padding(horizontal = 16.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (item.iconUrl?.isNotEmpty() == true){
                            NetworkImage(
                                modifier = Modifier
                                    .size(40.dp),
                                url = item.iconUrl,
                            )

                            Spacer(Modifier.width(8.dp))
                        }


                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(item.title, style = MaterialTheme.typography.titleMedium)
                            Text(item.content, style = MaterialTheme.typography.bodySmall)
                        }

                        Spacer(Modifier.width(8.dp))

                        IconButton(
                            onClick = {
                                copyText()
                            }
                        ) {
                            AnimatedContent(
                                targetState = copied,
                                transitionSpec = {
                                    scaleIn() + fadeIn() togetherWith
                                            scaleOut() + fadeOut()
                                },
                                label = "copy_anim"
                            ) { isCopied ->
                                if (isCopied) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = "Copied",
                                        tint = MaterialTheme.colorScheme.tertiary
                                    )
                                } else {
                                    Icon(
                                        imageVector = Icons.Default.ContentCopy,
                                        contentDescription = "Copy"
                                    )
                                }
                            }
                        }
                    }
                }


            }
        }


    }



    // ---------- Utils ----------
    fun String.isUrl(): Boolean {
        val regex = Regex(
            """^(https?|ftp)://[^\s/$.?#].[^\s]*$""",
            RegexOption.IGNORE_CASE
        )
        return matches(regex)
    }




    //show long click dialog
    if (showActionDialog && selectedItem != null) {

        val items = buildList {
            add("copy" to "Copy Text")

            if (selectedItem!!.content.isUrl()) {
                add("open" to "Open Link")
                add("share" to "Share Link")
            }else{
                add("share" to "Share Text")
            }
        }

        SelectOptionDialog(
            items = items,
            onSelect = { action ->
                when (action) {
                    "copy" -> {
                        clipboardManager.setText(
                            AnnotatedString(selectedItem!!.content)
                        )
                    }

                    "open" -> {
                        openLink(selectedItem!!.content)
                    }

                    "share" -> {
                        shareText(selectedItem?.content ?: "")
                    }
                }
                showActionDialog = false
            },
            onDismiss = {
                showActionDialog = false
            }
        )
    }


}