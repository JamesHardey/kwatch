package com.jcoding.kwatch.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.jcoding.kwatch.ui.theme.Soft
import com.jcoding.kwatch.R
import com.jcoding.kwatch.navigation.Screens
import com.jcoding.kwatch.screens.home.component.HeaderText
import com.jcoding.kwatch.screens.home.component.ProfileImage
import com.jcoding.kwatch.screens.profile.viewmodel.ProfileScreenViewModel
import kotlinx.coroutines.delay

@Composable
fun ProfileScreen(
    navController: NavController,
    paddingValues: PaddingValues,
    onLogout: () -> Unit,
    profileScreenViewModel: ProfileScreenViewModel = hiltViewModel()
) {

    val profileState by profileScreenViewModel.profileState.collectAsState()
    var showLogoutConfirmation by remember { mutableStateOf(false) }


    LaunchedEffect(profileState){
        if(profileState.isSignedOut){
            profileScreenViewModel.updateAfterSignOut()
            onLogout()
        }
    }

    if (showLogoutConfirmation) {
        AlertDialog(
            onDismissRequest = { showLogoutConfirmation = false },
            title = { Text("Confirm Logout") },
            text = { Text("Are you sure you want to log out?") },
            confirmButton = {
                TextButton(onClick = {
                    showLogoutConfirmation = false
                    profileScreenViewModel.logOut()
                }) {
                    Text("Yes")
                }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutConfirmation = false }) {
                    Text("No")
                }
            }
        )
    }


    if (profileState.isSigningOut) {
        CustomLoadingDialog()
    }

    Column(
        modifier = Modifier
            .background(Soft)
            .fillMaxSize()
            .padding(paddingValues = paddingValues),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if(profileState.user == null){
            Column(
                Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CircularProgressIndicator(Modifier.size(30.dp))
            }
        }

        else{
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Text(
                    text = "Profile",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier
                        .padding(top = 20.dp, bottom = 20.dp)
                )

                val profile = profileState.user?.let {
                     ProfileDetails(
                        name = it.userName,
                        image = R.drawable.profile_image,
                        email = it.email,
                        password = "jamessy007",
                        phone = it.phoneNumber?:"",
                    )
                }!!

                ProfileHead(profile = profile, navController = navController)
                Spacer(Modifier.padding(16.dp))
                Account()
                Spacer(Modifier.padding(16.dp))
                General()
                Spacer(Modifier.height(16.dp))
                Button(
                    onClick = { showLogoutConfirmation = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 10.dp, horizontal = 10.dp),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text(
                        text = "Log Out",
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            }
        }
    }
}



@Composable
fun CustomLoadingDialog() {
    Dialog(
        onDismissRequest = { },
        properties = DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false
        )
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 250.dp)
                .background(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(8.dp)
                )
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(30.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Logging out...",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}



data class ProfileDetails(
    var name: String,
    var password: String,
    var phone: String,
    var image: Int,
    var email: String
)

@Composable
fun ProfileHead(
    modifier:Modifier = Modifier,
    profile: ProfileDetails,
    navController: NavController
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = Color.DarkGray,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ){
        ProfileImage(
            imageSource = profile.image,
            modifier=Modifier
                .size(50.dp),
            onClick = {}
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 12.dp),
            verticalArrangement = Arrangement.SpaceAround
        ){
            Text(
                text = profile.name,
                style = MaterialTheme.typography.titleMedium,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1
            )

            Text(
                text = profile.email,
                style = MaterialTheme.typography.bodySmall.copy(color = Color.LightGray),
                overflow = TextOverflow.Ellipsis,
                maxLines = 1
            )
        }

        IconButton(
            onClick = { navController.navigate(Screens.ProfileEdit.route) },
            ){
            Icon(Icons.Default.Edit, contentDescription = null)
        }

    }
}


@Composable
fun Account() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = Color.DarkGray,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ){
        HeaderText(text = "Account")
        ProfileDetailItem(title = "Member", imageVector = Icons.Filled.Person)
        ProfileDetailItem(title = "Change password", imageVector = Icons.Filled.Lock)
    }
}



@Composable
fun General() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = Color.DarkGray,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ){
        HeaderText(text = "General")
        ProfileDetailItem(title = "Notification", imageVector = Icons.Filled.Notifications)
        LineSeparator()
        ProfileDetailItem(title = "Language", imageVector = Icons.Filled.Place)
    }
}



@Composable
fun ProfileDetailItem(
    title: String,
    imageVector: ImageVector
) {
    
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ){


        Icon(
            imageVector = imageVector,
            contentDescription = title,
            modifier = Modifier
                .padding(end = 8.dp)
                .clip(CircleShape)
                .background(Color.DarkGray)
                .size(30.dp)
                .padding(8.dp)

        )

        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall.copy(fontSize = 15.sp),
            overflow = TextOverflow.Ellipsis,
            maxLines = 1,
            modifier = Modifier
                .weight(1f)
        )
        
        IconButton(onClick = { /*TODO*/ }) {
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
        }
    }
}


@Composable
fun LineSeparator() {
    Spacer(
        modifier = Modifier
            .border(
                width = 1.dp,
                color = Color.DarkGray,
                shape = RectangleShape
            )
    )
}