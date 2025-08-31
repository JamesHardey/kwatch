package com.jcoding.kwatch.screens.sign_in

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.jcoding.kwatch.R
import com.jcoding.kwatch.screens.download.TopBarHeader
import com.jcoding.kwatch.ui.theme.TextColorGrey



@Composable
fun CreateNewPasswordScreen(
    modifier: Modifier = Modifier,
    onBackClicked: () -> Unit,
    onResetButtonClicked: () -> Unit
) {

    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TopBarHeader(
            title = "",
            onBackClicked = onBackClicked
        )

        Text(
            text = "Create New password",
            modifier = Modifier
                .padding(top = 24.dp),
            style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.SemiBold)
        )

        Text(
            text = "Enter new password",
            modifier = Modifier
                .padding(top = 4.dp, bottom = 16.dp),
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Medium),
            color = TextColorGrey
        )

        Spacer(Modifier.height(48.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Go
            ),
            trailingIcon = {
                IconButton(onClick = {
                    showPassword = !showPassword
                }){
                    Icon(
                        painter = painterResource(id = if(showPassword) R.drawable.visibility
                        else R.drawable.off),
                        contentDescription = if(showPassword) "Show Password"
                        else "Hide Password"
                    )
                }
            },
            leadingIcon = {
                IconButton(onClick = { /*TODO*/ }) {
                    Icon(
                        Icons.Outlined.Lock,
                        contentDescription = "Lock Icon"
                    )
                }
            },
            maxLines = 1,
            singleLine = true,
            placeholder = {
                Text(text = "New Password")
            },
            visualTransformation = if(showPassword) VisualTransformation.None
            else PasswordVisualTransformation(),
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(10.dp)
        )

        Spacer(Modifier.height(20.dp))

        OutlinedTextField(
            value = confirmPassword,
            onValueChange = {
                confirmPassword = it
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Go
            ),
            trailingIcon = {
                IconButton(onClick = {
                    showPassword = !showPassword
                }){
                    Icon(
                        painter = painterResource(id = if(showPassword) R.drawable.visibility
                        else R.drawable.off),
                        contentDescription = if(showPassword) "Show Password"
                        else "Hide Password"
                    )
                }
            },
            leadingIcon = {
                IconButton(onClick = { /*TODO*/ }) {
                    Icon(
                        Icons.Outlined.Lock,
                        contentDescription = "Lock Icon"
                    )
                }
            },
            maxLines = 1,
            singleLine = true,
            placeholder = {
                Text(text = "Confirm Password")
            },
            visualTransformation = if(showPassword) VisualTransformation.None
            else PasswordVisualTransformation(),
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(10.dp)
        )

        Spacer(Modifier.height(48.dp))


        Button(
            onClick = onResetButtonClicked,
            modifier = Modifier
                .fillMaxWidth(),
//            enabled = !state.value.isLoading,
            shape = CircleShape
        ) {
            Text(
                text = "Reset",
                modifier = Modifier
                    .padding(vertical = 4.dp)
            )
            /*if(state.value.isLoading){
                CircularProgressIndicator(
                    Modifier.size(20.dp)
                )
            }
            else{

            }*/
        }

    }
}
