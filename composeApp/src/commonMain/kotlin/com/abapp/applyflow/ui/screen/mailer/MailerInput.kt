package com.abapp.applyflow.ui.screen.mailer

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentPaste
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import applyflow.composeapp.generated.resources.Res
import applyflow.composeapp.generated.resources.ic_email
import com.abapp.applyflow.getClipboardText
import com.abapp.applyflow.ui.composable.FormInputField
import com.abapp.applyflow.ui.composable.SelectDropdown
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.debounce
import org.jetbrains.compose.resources.painterResource


fun isValidEmail(email: String): Boolean {
    val emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$".toRegex()
    return email.matches(emailRegex)
}






@OptIn(FlowPreview::class)
@Composable
fun MailerInput(
    fromMail: String,
    fromMailList: List<Pair<String, String>>,
    toMail: String,
    onFromMailChange: (String) -> Unit,
    onToMailChange: (String) -> Unit,
    onNext: () -> Unit,
) {
    //enable
    var isEnable by remember { mutableStateOf(false) }


    //error
    var toMailError by remember { mutableStateOf("") }


    //focus
    val toMailFocus = remember { FocusRequester() }


    LaunchedEffect(fromMail, toMail) {
        isEnable = fromMail.isNotEmpty() && toMail.isNotEmpty() && isValidEmail(toMail)
    }



    LaunchedEffect(toMail) {
        snapshotFlow { toMail }
            .debounce(1000L)
            .collect { latest ->
                toMailError = if (latest.isNotEmpty()) {
                    if (isValidEmail(latest)) "" else "Invalid email"
                } else ""
            }
    }




    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Spacer(Modifier.weight(1f))

        //from mail
        SelectDropdown(
            modifier = Modifier
                .fillMaxWidth(),
            loading = false,
            hint = "Select From Mail",
            items = fromMailList,
            selectedItem = fromMailList.firstOrNull { it.first == fromMail }?.second ?: "",
            onItemSelected = { onFromMailChange(it) }
        )


        Spacer(Modifier.height(16.dp))

        // to mail + Paste Button
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            FormInputField(
                value = toMail,
                title = "",
                hint = "To",
                startIcon = {
                    Icon(
                        painter = painterResource(Res.drawable.ic_email),
                        contentDescription = "Email Icon",
                        modifier = Modifier.size(20.dp)
                    )
                },
                trailingContent = {
                    // Paste icon
                    IconButton(
                        modifier = Modifier
                            .size(35.dp),
                        onClick = {
                            val text = getClipboardText()
                            if (text.isNotEmpty()) onToMailChange(text)
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.ContentPaste,
                            contentDescription = "Paste",
                            modifier = Modifier
                                .size(20.dp)
                        )
                    }
                },
                onValueChange = { onToMailChange(it) },
                keyboardType = KeyboardType.Text,
                modifier = Modifier.focusRequester(toMailFocus),
                onNext = {

                },
                readOnly = false,
                error = toMailError,
                imeAction = ImeAction.Done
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


        Spacer(Modifier.height(8.dp))

    }
}
