package com.abapp.applyflow.ui.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.abapp.applyflow.ui.dialog.SelectOptionDialog
import kotlin.Pair


enum class InputType{
    TEXT,
    TEXTAREA
}



@Composable
fun FormInputField(
    modifier: Modifier = Modifier,
    value: String,
    title: String,
    hint: String,
    error: String = "",
    imeAction: ImeAction,
    inputType: InputType = InputType.TEXT,
    onValueChange: (String) -> Unit,
    isFocused: (Boolean) -> Unit = {},
    isDone: () -> Unit = {},
    keyboardType: KeyboardType = KeyboardType.Text,
    readOnly: Boolean = false,
    onNext: () -> Unit = {},
    startIcon: @Composable (() -> Unit)? = null,
    trailingContent: @Composable (() -> Unit)? = null,
) {

    val focusManager = LocalFocusManager.current
    var focused by remember { mutableStateOf(false) }




    LaunchedEffect(focused) {
        isFocused(focused)
    }




    Column(
        modifier = Modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.Center
    ) {

        if (title.isNotEmpty()) {
            Text(
                text = title,
                modifier = Modifier
                    .padding(horizontal = 4.dp, vertical = 5.dp),
                style = MaterialTheme.typography.titleMedium
            )
        }

        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            readOnly = readOnly,
            singleLine = inputType != InputType.TEXTAREA,
            minLines = if (inputType == InputType.TEXTAREA) 4 else 1,
            maxLines = if (inputType == InputType.TEXTAREA) 10 else 1,
            keyboardOptions = KeyboardOptions(
                keyboardType = keyboardType,
                imeAction = imeAction
            ),
            keyboardActions = KeyboardActions(
                onNext = { onNext() },
                onDone = {
                    isDone()
                    focusManager.clearFocus()
                }
            ),
            modifier = modifier
                .fillMaxWidth()
                .onFocusChanged { focused = it.isFocused }
                .background(
                    color = Color.Gray.copy(alpha = 0.1f),
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(horizontal = 16.dp, vertical = 16.dp),
            textStyle = LocalTextStyle.current.copy(
                color = MaterialTheme.colorScheme.onSurface
            ),
            decorationBox = { innerTextField ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (startIcon != null) {
                        Spacer(Modifier.width(2.dp))
                        startIcon()
                        Spacer(Modifier.width(12.dp))
                    }

                    Box(
                    ) {
                        if (value.isEmpty()) {
                            Text(
                                text = hint,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                                maxLines = 1
                            )
                        }

                        innerTextField()
                    }

                    if (trailingContent != null) {
                        Spacer(Modifier.weight(1f))
                        trailingContent()
                    }
                }
            }
        )


        if (error.isNotEmpty()) {
            Text(
                text = error,
                modifier = Modifier
                    .padding(horizontal = 4.dp, vertical = 2.dp),
                style = MaterialTheme.typography.titleSmall,
                color = Color.Red
            )
        }
    }
}

















@Composable
fun SelectDropdown(
    modifier: Modifier,
    loading: Boolean,
    hint: String = "",
    items: List<Pair<String, String>>,
    selectedItem: String,
    onItemSelected: (String) -> Unit,
    startIcon: @Composable (() -> Unit)? = null,
) {
    var expanded by remember { mutableStateOf(false) }


    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center
    ) {

        if (hint.isNotEmpty()) {
            Text(
                text = hint,
                modifier = Modifier
                    .padding(horizontal = 4.dp, vertical = 5.dp),
                style = MaterialTheme.typography.titleMedium
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = Color.Gray.copy(alpha = 0.1f),
                    shape = RoundedCornerShape(12.dp)
                )
                .clip(RoundedCornerShape(12.dp))
                .clickable{
                    expanded = true
                }
                .padding(horizontal = 16.dp, vertical = 10.dp),
        ){
            if (loading){
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .size(25.dp)
                    )
                }
            }
            else {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (startIcon != null) {
                        Spacer(Modifier.width(2.dp))
                        startIcon()
                        Spacer(Modifier.width(12.dp))
                    }

                    Box(
                    ) {
                        if (selectedItem.isEmpty()) {
                            Text(
                                text = hint,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                            )
                        }

                        Text(
                            text = selectedItem,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Normal
                            ),
                        )
                    }

                    Spacer(Modifier.weight(1f))
                    IconButton(
                        modifier = Modifier
                            .size(35.dp),
                        onClick = {
                            expanded = true
                        }
                    ) {
                        Icon(
                            Icons.Default.ArrowDropDown,
                            contentDescription = "Drop Down",
                            modifier = Modifier
                                .size(24.dp)
                        )
                    }
                }
            }
        }
    }

    if (expanded) {
        SelectOptionDialog(
            items = items,
            onSelect = {
                onItemSelected(it)
                expanded = false
            },
            onDismiss = {
                expanded = false
            }
        )
    }
}
