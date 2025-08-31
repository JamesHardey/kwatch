package com.jcoding.kwatch.screens.composable

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CustomButton(
    buttonText: String,
    modifier: Modifier = Modifier,
    onClickCustom: () -> Unit
) {
    Button(
        onClick = { onClickCustom() },
        modifier = modifier
    ){
        Text(
            text = buttonText,
            modifier = Modifier.padding(vertical = 16.dp)
        )
    }
}

