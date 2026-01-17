package com.abapp.applyflow.ui.screen.mailer

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.abapp.applyflow.data.StaticData
import com.abapp.applyflow.model.EmailTemplate
import com.abapp.applyflow.ui.composable.EmailTemplateItem
import kotlinx.coroutines.FlowPreview


@OptIn(FlowPreview::class)
@Composable
fun MailerTemplate(
    mailTemplate: EmailTemplate?,
    onMailTemplateChange: (EmailTemplate) -> Unit,
    onNext: () -> Unit
) {


    //enable
    var isEnable by remember { mutableStateOf(false) }


    LaunchedEffect(mailTemplate) {
        isEnable = mailTemplate != null
    }




    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {

        Text(
            text = "Select Email Template",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = "Choose how you want to introduce yourself",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )


        Spacer(Modifier.height(16.dp))


        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(StaticData.sampleEmailTemplates()) { template ->
                EmailTemplateItem(
                    template = template,
                    selected = template == mailTemplate,
                    onClick = { onMailTemplateChange(template) }
                )
            }
        }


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

        Spacer(Modifier.height(8.dp))
    }
}


