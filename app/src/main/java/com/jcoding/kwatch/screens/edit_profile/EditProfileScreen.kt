package com.jcoding.kwatch.screens.edit_profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.jcoding.kwatch.R
import com.jcoding.kwatch.screens.download.TopBarHeader
import com.jcoding.kwatch.screens.edit_profile.viewmodel.EditProfileViewModel
import com.jcoding.kwatch.screens.edit_profile.viewmodel.UpdateResult
import com.jcoding.kwatch.screens.home.component.ProfileImage
import com.jcoding.kwatch.screens.profile.ProfileDetails


@Composable
fun EditProfileScreen(
    navController: NavController,
    paddingValues: PaddingValues,
    editProfileViewModel: EditProfileViewModel = hiltViewModel()
) {
    val userState by editProfileViewModel.user.collectAsState()
    val isSaving by editProfileViewModel.isSavingChanges.collectAsState()
    val updateResult by editProfileViewModel.updateResult.collectAsState()

//    val scaffoldState = rememberScaffoldState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(updateResult) {
        when (updateResult) {
            is UpdateResult.Success -> {
                snackbarHostState.showSnackbar("Profile updated successfully")
            }
            is UpdateResult.Error -> {
                snackbarHostState.showSnackbar((updateResult as UpdateResult.Error).message)
            }
            else -> {}
        }
    }

    Scaffold(
//        scaffoldState = scaffoldState,
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = paddingValues)
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            TopBarHeader(title = "Edit Profile") { navController.navigateUp() }

            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
            ) {
                ProfileImageDetails(
                    profileDetail = ProfileDetails(
                        name = userState.fullName,
                        image = R.drawable.profile_image,
                        email = userState.email,
                        phone = userState.phoneNumber,
                        password = ""
                    ),
                    isSavingChanges = isSaving,
                    updateEmail = editProfileViewModel::updateEmail,
                    updateFullName = editProfileViewModel::updateFullName,
                    updatePhoneNumber = editProfileViewModel::updatePhoneNumber,
                    saveChanges = editProfileViewModel::saveChanges
                )
            }
        }
    }
}


@Composable
fun ProfileImageDetails(
    profileDetail: ProfileDetails,
    isSavingChanges: Boolean,
    updateEmail: (String) -> Unit,
    updatePhoneNumber: (String) -> Unit,
    updateFullName: (String) -> Unit,
    saveChanges: () -> Unit
) {
    val myProfileDetail by remember{
        mutableStateOf(profileDetail)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Box(
            modifier = Modifier.padding(top= 20.dp)
        ){
            ProfileImage(
                imageSource = myProfileDetail.image,
                modifier = Modifier
                    .size(80.dp),
                onClick = {}
            )

            Icon(
                Icons.Default.Edit,
                contentDescription = null,
                modifier = Modifier
                    .padding(end = 8.dp, bottom = 8.dp)
                    .align(Alignment.BottomEnd),
                tint = MaterialTheme.colorScheme.onPrimary
            )
        }

        Spacer(Modifier.height(10.dp))

        Text(
             text = myProfileDetail.name,
            style = MaterialTheme.typography.displaySmall.copy(
                fontSize = 17.sp
            )
        )

        Spacer(Modifier.height(5.dp))

        Text(
            text = myProfileDetail.email,
            style = MaterialTheme.typography.bodySmall
        )

        Spacer(Modifier.height(20.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(15.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 30.dp)
        ){
            OutlinedTextField(
                value = myProfileDetail.name,
                onValueChange = updateFullName,
                label = {
                    Text(text = "Full Name")
                },
                singleLine = true
            )


            OutlinedTextField(
                value = myProfileDetail.email,
                onValueChange = updateEmail,
                enabled = false,
                label = {
                    Text(text = "Email")
                },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
            )

            OutlinedTextField(
                value = myProfileDetail.password,
                enabled = false,
                onValueChange = {},
                label = {
                    Text(text = "Password")
                },
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
            )

            OutlinedTextField(
                value = myProfileDetail.phone,
                onValueChange = updatePhoneNumber,
                label = {
                    Text(text = "Phone number")
                },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                shape = MaterialTheme.shapes.medium
            )

            Spacer(Modifier.height(20.dp))

            Button(
                onClick = saveChanges,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp, horizontal = 10.dp),
                shape = RoundedCornerShape(20.dp)
            ) {
                if(isSavingChanges){
                    CircularProgressIndicator(Modifier.size(20.dp))
                }
                else{
                    Text(
                        text ="Save Changes",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }

        }



    }
}


