package com.jcoding.kwatch.screens.home.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.jcoding.kwatch.R
import com.jcoding.kwatch.core.util.Resource
import com.jcoding.kwatch.screens.sign_up.state.User
import com.skydoves.landscapist.coil.CoilImage


@Composable
fun CustomAppBar(
    user: User,
    onProfileClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    onSearchClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .padding(
                vertical = 10.dp,
                horizontal = 20.dp
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .wrapContentHeight()
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {

            ProfileImage(
                imageSource = R.drawable.profile_image,
                modifier= Modifier
                    .size(55.dp),
                onClick = onProfileClick
            )
            Column(
                Modifier
                    .weight(1f)
                    .padding(start = 12.dp, end = 8.dp)

            ){
                Text(
                    text="Hello, ${user.fullName}",
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text="Let's stream your favorite movie",
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.labelMedium
                )
            }

            IconButton(
                onClick = onFavoriteClick ,
                modifier = Modifier
                    .wrapContentSize(Alignment.CenterEnd)
                    .clip(CircleShape)
                    .background(Color.DarkGray)


            ) {
                Icon(
                    Icons.Filled.Favorite,
                    contentDescription = null,
                    tint = Color.Red
                )
            }
        }
        SearchBar(onClick = {onSearchClick()})
    }
}

@Composable
fun ProfileImage(
    imageSource: Any,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
) {
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .border(
                width = 1.dp,
                color = Color.LightGray,
                shape = CircleShape
            )
            .padding(1.dp)
            .clip(CircleShape)
            .background(Color.White)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        when (imageSource) {
//            is Resource<*> -> {
//                when (imageSource) {
//                    is Resource.Loading -> CircularProgressIndicator(modifier = Modifier.size(24.dp))
//                    is Resource.Success -> LoadImage(imageSource.data?.toString() ?: "")
//                    is Resource.Error -> DefaultProfileIcon()
//                }
//            }
            is String -> LoadImage(imageSource)
            is Int -> Image(
                painter = painterResource(imageSource),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            else -> DefaultProfileIcon()
        }
    }
}




@Composable
private fun LoadImage(url: String) {
    CoilImage(
        imageModel = url,
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = Modifier.fillMaxSize(),
        failure = { DefaultProfileIcon() },
        loading = { CircularProgressIndicator(modifier = Modifier.fillMaxSize()) }
    )
}

@Composable
private fun DefaultProfileIcon() {
    Icon(
        imageVector = Icons.Default.Person,
        contentDescription = null,
        tint = Color.Gray,
        modifier = Modifier.fillMaxSize()
    )
}