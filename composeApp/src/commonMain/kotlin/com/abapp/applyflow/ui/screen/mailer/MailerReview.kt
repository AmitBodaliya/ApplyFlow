package com.abapp.applyflow.ui.screen.mailer

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp
import com.abapp.applyflow.file.PlatformFile
import com.abapp.applyflow.model.EmailTemplate
import kotlinx.coroutines.FlowPreview




@OptIn(FlowPreview::class)
@Composable
fun MailerReview(
    fromMail: String,
    toMail: String,
    mailTemplate: EmailTemplate?,
    resume: PlatformFile?,
    onEdit: () -> Unit,
    onSend: () -> Unit
) {

    //enable
    var isEnable by remember { mutableStateOf(false) }


    LaunchedEffect(fromMail, toMail, mailTemplate, resume) {
        isEnable =  fromMail.isNotEmpty() && toMail.isNotEmpty() && isValidEmail(toMail)
                && mailTemplate != null
    }





    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {

        //title
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Review",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(Modifier.weight(1f))

            TextButton(
                onClick = onEdit
            ){
                Text(
                    text = "Edit",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }


        //review
        Spacer(Modifier.height(8.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {

                ReviewRow("From", fromMail)
                ReviewRow("To", toMail)
                ReviewRow("Subject", mailTemplate?.subject ?: "Empty")

                Spacer(Modifier.height(12.dp))

                Text(
                    text = "Email Body",
                    style = MaterialTheme.typography.titleSmall
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    text = mailTemplate?.body ?: "Empty",
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(Modifier.height(12.dp))

                Divider()

                Spacer(Modifier.height(12.dp))

                ReviewRow("Attachment", resume?.name ?: "Not Selected")
            }
        }

        Spacer(Modifier.height(24.dp))



        //next
        Button(
            enabled = isEnable,
            onClick = {
                onSend()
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
                text = "Send Mail",
                style = MaterialTheme.typography.titleMedium,
            )
        }
    }

}






@Composable
fun ReviewRow(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}