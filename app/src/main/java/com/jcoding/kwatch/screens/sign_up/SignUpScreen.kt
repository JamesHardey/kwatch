package com.jcoding.kwatch.screens.sign_up

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.jcoding.kwatch.R
import com.jcoding.kwatch.screens.download.TopBarHeader
import com.jcoding.kwatch.screens.sign_up.state.User
import com.jcoding.kwatch.screens.sign_up.viewmodel.SignUpViewModel
import kotlinx.coroutines.delay


@Composable
fun SignUpScreen(
    signUpViewModel: SignUpViewModel = hiltViewModel(),
    onBackClicked: () -> Unit,
    login: () -> Unit
) {

    var email by remember { mutableStateOf("") }
    var fullName by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var password2 by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var showPassword2 by remember { mutableStateOf(false) }
//    var isLoading by remember { mutableStateOf(false) }

    val signUpState = signUpViewModel.signUp.collectAsState()

    if(signUpState.value.user != null){
        val cxt = LocalContext.current
        LaunchedEffect(Unit){
            email = ""
            fullName = ""
            password = ""
            password2 = ""
            delay(400)
            Toast.makeText(cxt, "Signup successful, Please Login now", Toast.LENGTH_LONG).show()
            login()
            signUpViewModel.clear()
        }

    }

    if(signUpState.value.error.isNotBlank()){
        val cxt = LocalContext.current
//        "Error occur while trying to signup"
        Toast.makeText(cxt, signUpState.value.error, Toast.LENGTH_SHORT).show()
        signUpViewModel.clear()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 24.dp, horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ){

        TopBarHeader(
            title ="Sign Up",
            onBackClicked = onBackClicked
        )

        Spacer(Modifier.height(28.dp))

        Text(
            text = "Let's get Started",
            style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.ExtraBold)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "The latest movie and series \nare here",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(48.dp))

        OutlinedTextField(
            value = fullName,
            onValueChange = { newText ->
                fullName = newText
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next
            ),
            maxLines = 1,
            singleLine = true,
            placeholder = {
                Text(text = "Fullname")
            },

            leadingIcon = {
                IconButton(onClick = { /*TODO*/ }) {
                    Icon(
                        Icons.Outlined.Person,
                        contentDescription = "Lock Icon"
                    )
                }
            },
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(10.dp),
            enabled = !signUpState.value.isLoading,
        )

        Spacer(Modifier.height(18.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { newText ->
                email = newText
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            ),
            maxLines = 1,
            singleLine = true,
            placeholder = {
                Text(text = "Email")
            },

            leadingIcon = {
                IconButton(onClick = { /*TODO*/ }) {
                    Icon(
                        Icons.Outlined.Email,
                        contentDescription = "Email"
                    )
                }
            },
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(10.dp),
            enabled = !signUpState.value.isLoading,
        )

        Spacer(Modifier.height(18.dp))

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
                IconButton(onClick = {}) {
                    Icon(
                        Icons.Outlined.Lock,
                        contentDescription = "Lock Icon"
                    )
                }
            },
            maxLines = 1,
            singleLine = true,
            placeholder = {
                Text(text = "Password")
            },
            visualTransformation = if(showPassword) VisualTransformation.None
            else PasswordVisualTransformation(),
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(10.dp),
            enabled = !signUpState.value.isLoading,
        )


        Spacer(Modifier.height(18.dp))

        OutlinedTextField(
            value = password2,
            onValueChange = {
                password2 = it
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Go
            ),

            trailingIcon = {
                IconButton(onClick = {
                    showPassword2 = !showPassword2
                }){
                    Icon(
                        painter = painterResource(id = if(showPassword2) R.drawable.visibility
                        else R.drawable.off),
                        contentDescription = if(showPassword2) "Show Password"
                        else "Hide Password"
                    )
                }
            },
            leadingIcon = {
                IconButton(onClick = {}) {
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
            visualTransformation = if(showPassword2) VisualTransformation.None
            else PasswordVisualTransformation(),
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(10.dp),
            enabled = !signUpState.value.isLoading,
        )


        Spacer(Modifier.height(40.dp))

        Button(
            onClick = {
                val user = User(
                    fullName.trim(),
                    email.trim()
                )

                signUpViewModel.signUp(user, password)
            },
            modifier = Modifier
                .fillMaxWidth(),
            shape = CircleShape,
            enabled = !signUpState.value.isLoading,
        ) {
            if(signUpState.value.isLoading){
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp)
                )
            }
            else{
                Text(
                    text = "Sign Up",
                    modifier = Modifier
                        .padding(vertical = 4.dp)
                )
            }
        }

    }
    
}