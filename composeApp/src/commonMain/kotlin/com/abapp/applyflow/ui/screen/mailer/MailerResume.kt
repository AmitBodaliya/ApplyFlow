package com.abapp.applyflow.ui.screen.mailer

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.abapp.applyflow.LogD
import com.abapp.applyflow.file.PlatformFile
import com.abapp.applyflow.file.rememberPdfDocPicker
import com.abapp.applyflow.file.rememberPdfPicker
import com.abapp.applyflow.ui.composable.DocumentView
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.launch



@OptIn(FlowPreview::class)
@Composable
fun MailerResume(
    resume: PlatformFile?,
    onResumeSelect: (PlatformFile) -> Unit,
    onNext: () -> Unit
) {

    //scope
    val scope = rememberCoroutineScope()
    val pickPDF = rememberPdfDocPicker()

    

    //enable
    var isEnable by remember { mutableStateOf(false) }
    var fileName by remember { mutableStateOf("") }


    LaunchedEffect(resume) {
        isEnable = resume != null
    }




    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {


        //title
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Select Resume",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(Modifier.weight(1f))

            TextButton(
                onClick = onNext
            ){
                Text(
                    text = "Skip",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }


        Spacer(Modifier.height(8.dp))

        Text(
            text = "Choose a resume to attach",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(Modifier.weight(1f))


        if (resume == null) {
            OutlinedButton(
                onClick = {
                    //select file or docs
                    scope.launch {
                        pickPDF.pick()?.let {
                            fileName = it.name
                            LogD("TAG", "File picked: ${it.name}, size: ${it.bytes.size}")
                            onResumeSelect(it)
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.UploadFile, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Pick from device")
                Spacer(Modifier.width(8.dp))
                Text(fileName)
            }
        }
        else{
            DocumentView(
                file = resume
            )
        }


        Spacer(Modifier.weight(1f))


        Button(
            enabled = isEnable,
            onClick = {
                onNext()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(30.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 1f),
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Text(
                text = "Next",
                style = MaterialTheme.typography.titleMedium,
            )
        }

    }
}

