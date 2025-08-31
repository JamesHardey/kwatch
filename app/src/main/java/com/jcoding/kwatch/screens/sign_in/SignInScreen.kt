package com.jcoding.kwatch.screens.sign_in

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.jcoding.kwatch.R
import com.jcoding.kwatch.screens.download.TopBarHeader
import com.jcoding.kwatch.screens.sign_in.state.SignInUserState
import com.jcoding.kwatch.screens.sign_in.viewmodel.SignInViewModel
import kotlinx.coroutines.delay


@Composable
fun SignInScreen(
    viewModel: SignInViewModel = hiltViewModel(),
    onBackClicked: () -> Unit,
    onForgetPasswordClicked: () -> Unit,
    loginAction: () -> Unit
) {
    Log.d("Login", "Signin Screen Entered")

    val state by viewModel.signInState.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(state.error) {
        if (state.error.isNotBlank()) {
            Toast.makeText(context, state.error, Toast.LENGTH_LONG).show()
            viewModel.clearError()
        }
    }

    LaunchedEffect(state.user) {
        if (state.user != null) {
            Toast.makeText(context, "You have successfully logged in", Toast.LENGTH_LONG).show()
            loginAction()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 24.dp, horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TopBarHeader(
            title = "Login",
            onBackClicked = onBackClicked
        )

        SignInContent(
            state = state,
            onEmailChange = viewModel::updateEmail,
            onPasswordChange = viewModel::updatePassword,
            onSignInClick = viewModel::signIn,
            onForgetPasswordClicked = onForgetPasswordClicked
        )
    }
}


@Composable
fun SignInContent(
    state: SignInUserState,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onSignInClick: () -> Unit,
    onForgetPasswordClicked: () -> Unit
) {
    var showPassword by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Spacer(modifier = Modifier.height(64.dp))

        EmailField(
            email = state.email,
            onEmailChange = onEmailChange,
            isLoading = state.isLoading,
            isError = state.isError
        )

        Spacer(Modifier.height(24.dp))

        PasswordField(
            password = state.password,
            onPasswordChange = onPasswordChange,
            showPassword = showPassword,
            onTogglePassword = { showPassword = !showPassword },
            isLoading = state.isLoading,
            isError = state.isError
        )

        ForgetPasswordButton(
            onForgetPasswordClicked = onForgetPasswordClicked,
            isLoading = state.isLoading
        )

        Spacer(Modifier.height(64.dp))

        SignInButton(
            onSignInClick = onSignInClick,
            isLoading = state.isLoading
        )
    }
}



@Composable
fun EmailField(
    email: String,
    onEmailChange: (String) -> Unit,
    isLoading: Boolean,
    isError: Boolean
) {
    OutlinedTextField(
        value = email,
        onValueChange = onEmailChange,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Email,
            imeAction = ImeAction.Next
        ),
        enabled = !isLoading,
        isError = isError,
        maxLines = 1,
        singleLine = true,
        placeholder = { Text(text = "Email") },
        leadingIcon = {
            Icon(Icons.Outlined.Email, contentDescription = "Email Icon")
        },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp)
    )
}


@Composable
fun PasswordField(
    password: String,
    onPasswordChange: (String) -> Unit,
    showPassword: Boolean,
    onTogglePassword: () -> Unit,
    isLoading: Boolean,
    isError: Boolean
) {
    OutlinedTextField(
        value = password,
        onValueChange = onPasswordChange,
        isError = isError,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password,
            imeAction = ImeAction.Go
        ),
        enabled = !isLoading,
        trailingIcon = {
            IconButton(onClick = onTogglePassword) {
                Icon(
                    imageVector = ImageVector.vectorResource(
                        id = if (showPassword) R.drawable.visibility else R.drawable.off
                    ),
                    contentDescription = if (showPassword) "Hide Password" else "Show Password"
                )
            }
        },
        leadingIcon = {
            Icon(Icons.Outlined.Lock, contentDescription = "Lock Icon")
        },
        maxLines = 1,
        singleLine = true,
        placeholder = { Text(text = "Password") },
        visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp)
    )
}


@Composable
fun ForgetPasswordButton(
    onForgetPasswordClicked: () -> Unit,
    isLoading: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End
    ) {
        TextButton(
            onClick = onForgetPasswordClicked,
            modifier = Modifier
                .padding(vertical = 4.dp)
                .clip(CircleShape),
            enabled = !isLoading
        ) {
            Text(text = "Forget Password ?")
        }
    }
}


@Composable
fun SignInButton(
    onSignInClick: () -> Unit,
    isLoading: Boolean
) {
    Button(
        onClick = onSignInClick,
        modifier = Modifier.fillMaxWidth(),
        enabled = !isLoading,
        shape = CircleShape
    ) {
        if (isLoading) {
            CircularProgressIndicator(Modifier.size(20.dp))
        } else {
            Text(
                text = "SignIn",
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }
    }
}
