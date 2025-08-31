package com.jcoding.kwatch.screens.sign_in

import android.util.Log
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jcoding.kwatch.R


@Composable
fun SignInSignUpScreen(
    onSignUpButtonClicked: () -> Unit,
    onLoginButtonClicked: () -> Unit,
    onBackClicked: () -> Unit,
//    setLoading: (Boolean) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Icon(
            painter = painterResource(id = R.drawable.cinamax),
            contentDescription = "Cinema",
            modifier = Modifier
                .size(140.dp),
            tint = MaterialTheme.colorScheme.primary
        )

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Enter your registered\n Phone Number to Sign up",
            modifier = Modifier.width(250.dp),
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center,
            color = Color.LightGray
        )

        Spacer(Modifier.height(32.dp))

        Button(
            onClick = onSignUpButtonClicked,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
            shape = CircleShape
        ) {
            Text(
                text = "Sign Up",
                modifier = Modifier.padding(vertical = 6.dp),
                fontSize = 22.sp,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
            )
        }


        Row(
            verticalAlignment = Alignment.CenterVertically
        ){
            Text(
                text = "I already have an account?",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.LightGray
            )

            TextButton(onClick = onLoginButtonClicked) {
                Text(
                    text = "Login",
                    textDecoration = TextDecoration.Underline,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.LightGray
                )
            }
        }

        Row(
            modifier = Modifier
                .padding(vertical = 32.dp)

        ) {
            Text(
                text = "Or Sign up with",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                color = Color.LightGray
            )
        }

        Spacer(Modifier.height(8.dp))

        Row(
            modifier = Modifier
                .padding(5.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {

            IconButton(
                onClick = {onBackClicked },
                modifier = Modifier
                    .padding(8.dp)
                    .clip(CircleShape)
                    .background(Color.White)
                    .padding(5.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.google),
                    contentDescription =null,
                    modifier = Modifier
                        .size(24.dp)
                )
            }



            IconButton(
                onClick = { /*TODO*/ },
                modifier = Modifier
                    .padding(8.dp)
                    .clip(CircleShape)
                    .background(Color.DarkGray)
                    .padding(5.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.apple),
                    contentDescription = "Cinema",
                    modifier = Modifier
                        .size(24.dp),
                    tint = Color.White
                )
            }


            IconButton(
                onClick = { /*TODO*/ },
                modifier = Modifier
                    .padding(8.dp)
                    .clip(CircleShape)
                    .background(Color.Blue.copy(alpha = 0.5f))
                    .padding(5.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.facebook),
                    contentDescription = "Cinema",
                    modifier = Modifier
                        .size(24.dp),
                    tint = Color.White
                )
            }
        }
    }
}




@Preview(showSystemUi =true)
@Composable
fun PreviewSignIn() {
//    SignInSignUpScreen(onSignUpButtonClicked = {}, onLoginButtonClicked = {})
}