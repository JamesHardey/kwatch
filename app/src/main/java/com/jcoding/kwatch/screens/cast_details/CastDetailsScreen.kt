@file:OptIn(ExperimentalMaterialApi::class)

package com.jcoding.kwatch.screens.cast_details

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ChipColors
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Cake
import androidx.compose.material.icons.rounded.Error
import androidx.compose.material.icons.rounded.Place
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.jcoding.kwatch.core.util.Constant
import com.jcoding.kwatch.domain.model.Person
import com.jcoding.kwatch.screens.home.component.ProfileImage
import com.jcoding.kwatch.ui.theme.PrimaryDark
import com.jcoding.kwatch.ui.theme.PrimaryDarkLighter1
import com.jcoding.kwatch.ui.theme.PrimarySoft
import com.jcoding.kwatch.ui.theme.Purple200
import com.jcoding.kwatch.ui.theme.Rubik
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CastDetailsScreen(
    paddingValues: PaddingValues,
    viewModel: CastDetailsViewModel = hiltViewModel(),
    onBackPress: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Cast Details",
                        style = MaterialTheme.typography.titleLarge,
                        textAlign = TextAlign.Center,
//                        modifier = Modifier.fillMaxWidth()
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackPress,
                        ) {
                        Icon(
                            Icons.AutoMirrored.Default.KeyboardArrowLeft,
                            contentDescription = null,
                            modifier = Modifier
                                .background(Color.DarkGray, shape = RoundedCornerShape(7.dp))
                                .padding(4.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.largeTopAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                ),
                actions = {
                    IconButton(
                        onClick = { /*TODO*/ },
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.3f))
                    ) {
                        Icon(
                            Icons.Filled.Favorite,
                            contentDescription = null,
                            tint = Color.Red,
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
//                .background(PrimaryDark)
                .padding(paddingValues)
                .padding(innerPadding)
        ) {
            when (val currentState = state) {
                is CastDetailsState.Loading -> LoadingScreen()
                is CastDetailsState.Error -> ErrorScreen(currentState.message, onRetry = viewModel::onRetry)
                is CastDetailsState.Success -> CastDetailsContent(
                    personDetails = currentState.personDetails
                )
            }
        }
    }
}

@Composable
fun LoadingScreen() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(color = Purple200)
    }
}

@Composable
fun ErrorScreen(message: String, onRetry: () -> Unit) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        delay(100)
        visible = true
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn() + expandVertically(),
            exit = fadeOut() + shrinkVertically()
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Rounded.Error,
                    contentDescription = "Error",
                    tint = MaterialTheme.colorScheme.error,
                    modifier = Modifier.size(64.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = message,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyLarge,
                    fontFamily = Rubik
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = onRetry,
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Refresh,
                        contentDescription = "Retry"
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Retry",
                        fontFamily = Rubik
                    )
                }
            }
        }
    }
}

@Composable
fun CastDetailsContent(personDetails: Person) {
    val scrollState = rememberScrollState()

    Box(modifier = Modifier.fillMaxSize()) {
        ProfileImage(
            imageSource = "${Constant.IMAGE_PATH}${personDetails.profilePath}",
            modifier = Modifier
                .size(200.dp)
                .align(Alignment.TopCenter)
                .padding(top = 32.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
        ) {
            Spacer(modifier = Modifier.height(250.dp))

            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .animateContentSize(),
//                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.9f),
                color = PrimaryDarkLighter1.copy(alpha = 0.9f),
                shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp),
                tonalElevation = 16.dp
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    ProfileHeader(personDetails)
                    Spacer(modifier = Modifier.height(16.dp))
                    BiographySection(personDetails.biography)
                    Spacer(modifier = Modifier.height(16.dp))
                    PersonalInfoSection(personDetails)
                    Spacer(modifier = Modifier.height(16.dp))
                    AlsoKnownAsSection(personDetails.alsoKnownAs)
                }
            }
        }
    }
}

@Composable
fun ProfileHeader(personDetails: Person) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        delay(300)
        visible = true
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn() + expandVertically(),
        exit = fadeOut() + shrinkVertically()
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = personDetails.name,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                fontFamily = Rubik,
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Known for: ${personDetails.knownForDepartment}",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.secondary,
                fontFamily = Rubik
            )
        }
    }
}

@Composable
fun BiographySection(biography: String?) {
    var expanded by remember { mutableStateOf(false) }
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        delay(500)
        visible = true
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn() + expandVertically(),
        exit = fadeOut() + shrinkVertically()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .animateContentSize()
        ) {
            Text(
                text = "Biography",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = Purple200,
                fontFamily = Rubik
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = biography ?: "No biography available.",
                style = MaterialTheme.typography.bodyLarge,
                maxLines = if (expanded) Int.MAX_VALUE else 3,
                fontFamily = Rubik
            )
            if ((biography?.length ?: 0) > 100) {
                TextButton(onClick = { expanded = !expanded }) {
                    Text(
                        if (expanded) "Show Less" else "Show More",
                        fontFamily = Rubik
                    )
                }
            }
        }
    }
}

@Composable
fun PersonalInfoSection(personDetails: Person) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        delay(700)
        visible = true
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn() + expandVertically(),
        exit = fadeOut() + shrinkVertically()
    ) {
        Column {
            Text(
                text = "Personal Info",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = Purple200,
                fontFamily = Rubik
            )
            Spacer(modifier = Modifier.height(8.dp))
            PersonalInfoItem("Birthday", personDetails.birthday, Icons.Rounded.Cake)
            PersonalInfoItem("Place of Birth", personDetails.placeOfBirth, Icons.Rounded.Place)
            PersonalInfoItem("Popularity", "${personDetails.popularity * 100}", Icons.Rounded.Star)
        }
    }
}

@Composable
fun PersonalInfoItem(label: String, value: String?, icon: ImageVector) {
    if (value != null) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(text = label, style = MaterialTheme.typography.labelMedium,
                    fontFamily = Rubik
                )
                Text(text = value, style = MaterialTheme.typography.bodyLarge,
                    fontFamily = Rubik
                )
            }
        }
    }
}

@Composable
fun AlsoKnownAsSection(alsoKnownAs: List<String>) {
    if (alsoKnownAs.isNotEmpty()) {
        var visible by remember { mutableStateOf(false) }
        LaunchedEffect(Unit) {
            delay(900)
            visible = true
        }

        AnimatedVisibility(
            visible = visible,
            enter = fadeIn() + expandVertically(),
            exit = fadeOut() + shrinkVertically()
        ) {
            Column {
                Text(
                    text = "Also Known As",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Purple200,
                    fontFamily = Rubik
                )
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp)
                ) {
                    items(alsoKnownAs) { alias ->
                        SuggestionChip(
                            onClick = { },
                            label = { Text(
                                text = alias,
                                style = MaterialTheme.typography.labelSmall
                            ) },
                            colors = SuggestionChipDefaults.suggestionChipColors
                                (
                                labelColor = Color.White.copy(alpha = 0.9f)
                            ),
                            border = SuggestionChipDefaults.suggestionChipBorder(
                                borderColor =  Color.White.copy(alpha = 0.9f)
                            )
                        )
                    }
                }
            }
        }
    }
}