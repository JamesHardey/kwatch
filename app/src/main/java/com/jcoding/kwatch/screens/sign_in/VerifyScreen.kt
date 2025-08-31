@file:OptIn(ExperimentalComposeUiApi::class)

package com.jcoding.kwatch.screens.sign_in

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jcoding.kwatch.screens.download.TopBarHeader
import com.jcoding.kwatch.ui.theme.TextColorGrey

@Composable
fun VerifyScreen() {
    val value1 by remember { mutableStateOf("") }
    val value2 by remember { mutableStateOf("") }
    val value3 by remember { mutableStateOf("") }
    val value4 by remember { mutableStateOf("") }

    val email = "james@gmail.com"

    val focusRequesterA = remember { FocusRequester() }
    val focusRequesterB = remember { FocusRequester() }
    val focusRequesterC = remember { FocusRequester() }
    val focusRequesterD = remember { FocusRequester() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TopBarHeader(
            title = "Sign Up",
            onBackClicked = {}
        )

        Text(
            text = "Verifying Your Account",
            modifier = Modifier
                .padding(top = 24.dp, start = 24.dp, end = 24.dp),
            style = MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.SemiBold, fontSize = 27.sp),
            textAlign = TextAlign.Center
        )

        Text(
            text = "we have just sent you 4 digit code via your email $email",
            modifier = Modifier
                .padding(top = 24.dp, bottom = 8.dp, start = 32.dp, end = 32.dp),
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Medium),
            color = TextColorGrey,
            textAlign = TextAlign.Center
        )


        // Separate fields for email verification
        Row(
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 32.dp),
            horizontalArrangement = Arrangement.SpaceBetween,

        ) {

            EmailVerificationField(
                onValueEntered = { focusRequesterB.requestFocus() },
                text = value1,
                focusRequester = focusRequesterA
            )

            EmailVerificationField(
                onValueEntered = { focusRequesterC.requestFocus() },
                text = value2,
                focusRequester = focusRequesterB
            )

            EmailVerificationField(
                onValueEntered = { focusRequesterD.requestFocus() },
                text = value3,
                focusRequester = focusRequesterC
            )

            EmailVerificationField(
                onValueEntered = {},
                text = value4,
                focusRequester = focusRequesterD
            )
        }

        Button(
            onClick = { /*TODO*/ },
            modifier = Modifier
                .padding(top = 16.dp)
                .padding(horizontal = 16.dp, vertical = 16.dp)
                .fillMaxWidth(),
            shape = CircleShape
        ) {
            Text(
                text = "Continue",
                modifier = Modifier
                    .padding(vertical = 8.dp)
            )
        }

        TextButton(onClick = { /*TODO*/ }) {

        }


        Row(
            modifier = Modifier
                .padding(top = 16.dp)
        ){

            Text(
                text = "Didn't receive code?",
            )

            Text(
                text = "Resend",
            )
        }
    }
}





@ExperimentalComposeUiApi
@Composable
fun EmailVerificationField(
    onValueEntered: () -> Unit,
    text: String,
    focusRequester: FocusRequester = FocusRequester.Default
) {
    val focusRequesterModifier = Modifier.focusRequester(focusRequester)
    val keyboardController = LocalSoftwareKeyboardController.current

    Column(
        modifier = Modifier
            .padding(8.dp)
            .then(focusRequesterModifier)
    ) {

        OutlinedTextField(
            value = text,
            onValueChange = {
                if (it.isNotEmpty()) {
                    onValueEntered()
                    keyboardController?.hide()
                }
            },
            modifier = Modifier
                .width(52.dp)
                .align(Alignment.CenterHorizontally)
                .then(focusRequesterModifier),
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            ),
            keyboardActions = KeyboardActions(onNext = {
                onValueEntered()
                keyboardController?.hide()
            }),
            shape = RoundedCornerShape(8.dp)
        )
    }
}
