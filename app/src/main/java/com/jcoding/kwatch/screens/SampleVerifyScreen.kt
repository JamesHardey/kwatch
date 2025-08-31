package com.jcoding.kwatch.screens

import android.hardware.biometrics.BiometricManager
import android.hardware.biometrics.BiometricPrompt
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.border
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat

@Composable
fun PinVerificationScreen(
    pinLength: Int = 4,
    onPinValidated: () -> Unit
) {
    // A list of references to the text fields
    val textFields = remember { List(pinLength) { FocusRequester() } }
    // A list of mutable states for the text field values
    val digits = remember { List(pinLength) { mutableStateOf("") } }
    // A mutable state for the current focused index
    val focusIndex = remember { mutableStateOf(0) }
    // A mutable state for the error message
    val errorMessage = remember { mutableStateOf("") }

    // Request focus to the first text field when the composable enters the composition
    LaunchedEffect(Unit) {
        textFields[0].requestFocus()
    }


    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Display the error message
        Text(text = errorMessage.value, color = Color.Red)

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Loop through the number of digits
            for (i in 0 until pinLength) {
                // Create a text field for each digit
                PinTextField(
                    modifier = Modifier.size(48.dp),
                    value = digits[i].value,
                    focusRequester = textFields[i],
                    onValueChanged = { value ->
                        // Check if the value is a single digit
                        if (value.length <= 1 && value.matches("\\d".toRegex())) {
                            digits[i].value = value

                            // Move focus to next field or clear focus if this is the last field
                            if (i < pinLength - 1) {
                                focusIndex.value++
                                textFields[i + 1].requestFocus()
                            } else {
                                textFields[i].freeFocus()
                            }
                        }
                    },
                    onFocusChanged = { focused ->
                        // Update the focus index state
                        if (focused) {
                            focusIndex.value = i
                        }
                    },
                    imeAction = ImeAction.Done,
                    keyboardActions = KeyboardActions(onDone = {
                        // Validate the pin when done button is pressed
                        validatePin(digits, onPinValidated, errorMessage)
                    })
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Display a button for confirming the pin
        Button(onClick = {
            // Validate the pin when button is clicked
            validatePin(digits, onPinValidated, errorMessage)
        }) {
            Text(text = "Confirm")
        }
    }

}

// A helper function to validate the pin
fun validatePin(
    digits: List<MutableState<String>>,
    onPinValidated: () -> Unit,
    errorMessage: MutableState<String>
) {
    // Concatenate all the digits to form the pin
    val pin = digits.joinToString(separator = "") { it.value }

    // Check if the pin is valid (for example, by comparing to a stored value)
    val valid = pin == "1234"

    // Update the error message or invoke the callback
    if (valid) {
        errorMessage.value = ""
        onPinValidated()
    } else {
        errorMessage.value = "Invalid pin"
    }
}

// A composable function for a single pin text field
@Composable
fun PinTextField(
    modifier: Modifier = Modifier,
    value: String,
    focusRequester: FocusRequester,
    onValueChanged: (String) -> Unit,
    onFocusChanged: (Boolean) -> Unit,
    imeAction: ImeAction = ImeAction.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default
) {
    BasicTextField(
        value = value,
        onValueChange = onValueChanged,
        modifier = modifier
            .focusRequester(focusRequester)
            .focusable()
            .onFocusChanged { onFocusChanged(it.isFocused) }
            .border(2.dp, Color.Gray, RoundedCornerShape(4.dp))
            .padding(4.dp),
        textStyle = TextStyle(
            color = Color.White,
            fontSize = 24.sp,
            textAlign = TextAlign.Center
        ),
        cursorBrush = SolidColor(Color.Transparent),
        decorationBox = { innerTextField ->
            if (value.isEmpty()) {
                // Display a placeholder if the value is empty
                Text(
                    text = "",
                    color = Color.Black,
                    modifier = Modifier.fillMaxSize(),
                    fontSize = 24.sp,
                    textAlign = TextAlign.Center)
            }
            // Display the inner text field
            innerTextField()
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number,
            imeAction = imeAction
        ),
        keyboardActions = keyboardActions
    )
}
