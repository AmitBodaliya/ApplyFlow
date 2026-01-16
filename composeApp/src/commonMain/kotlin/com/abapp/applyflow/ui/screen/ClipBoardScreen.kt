package com.abapp.applyflow.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection




@Composable
fun ClipBoardScreen(
    paddingValues: PaddingValues,
) {


    LaunchedEffect(Unit) {
    }



    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(
                start = paddingValues.calculateLeftPadding(LocalLayoutDirection.current),
                end = paddingValues.calculateRightPadding(LocalLayoutDirection.current),
                bottom = paddingValues.calculateBottomPadding(),
            )
            .background(MaterialTheme.colorScheme.background),

    ) {





    }
}