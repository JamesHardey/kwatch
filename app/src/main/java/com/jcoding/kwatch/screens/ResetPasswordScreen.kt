package com.jcoding.kwatch.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.jcoding.kwatch.screens.download.TopBarHeader
import com.jcoding.kwatch.ui.theme.TextColorGrey


@Composable
fun ResetPasswordScreen(
    modifier: Modifier = Modifier,
    onBackClicked: () -> Unit,
    onNextButtonClicked: () -> Unit
) {

    var email by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){

        TopBarHeader(
            title = "",
            onBackClicked = onBackClicked
        )

        Text(
            text = "Reset Password",
            modifier = Modifier
                .padding(top = 24.dp),
            style = MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.SemiBold)
        )

        Text(
            text = "Recover your account password",
            modifier = Modifier
                .padding(top = 4.dp, bottom = 16.dp),
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Medium),
            color = TextColorGrey
        )


        OutlinedTextField(
            value = email,
            onValueChange ={email = it},
            label = {
                Box(Modifier.fillMaxWidth()){
                    Text(
                        text = "Email Address",
                    )
                }
            },
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 32.dp)
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            shape = CircleShape,
        )

        Button(
            onClick = onNextButtonClicked,
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 16.dp)
                .fillMaxWidth(),
            shape = CircleShape
        ) {
            Text(
                text = "Next",
                modifier = Modifier
                    .padding(vertical = 8.dp)
            )
        }
    }
}