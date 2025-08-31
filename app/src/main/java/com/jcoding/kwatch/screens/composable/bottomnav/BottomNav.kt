package com.jcoding.kwatch.screens.composable.bottomnav

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.jcoding.kwatch.navigation.MainGraph
import com.jcoding.kwatch.navigation.Screens
import com.jcoding.kwatch.ui.theme.Purple500
import com.jcoding.kwatch.ui.theme.Soft


@Composable
fun BottomBar(
    screens: List<Screens>,
    currentDestination: NavDestination?,
    onItemClicked: (String) -> Unit
) {

    Surface(
        shape = MaterialTheme.shapes.small,
        color = Soft,
//        elevation = 8.dp,
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(vertical = 16.dp, horizontal = 16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            screens.forEachIndexed {index, screen ->
                val selected =
                    currentDestination?.hierarchy?.any { it.route == screen.route } == true
                AddItem(
                    key = index,
                    icon = {screen.icon!!},
                    title = {screen.title!!},
                    selected = selected,
                    onItemClicked = {onItemClicked(screen.route)}

                )
            }
        }
    }


}

@Composable
fun RowScope.AddItem(
    key: Int,
    icon: () -> Int,
    title: () -> String,
    selected: Boolean,
    onItemClicked: ()-> Unit
) {

    val background =
        if (selected) Purple500.copy(alpha = 0.6f) else Color.Transparent

    val contentColor =
        if (selected) Color.White else Color.Black

    Box(
        modifier = Modifier
            .height(40.dp)
            .clip(CircleShape)
            .background(background)
            .clickable(onClick = onItemClicked )
    ) {
        Row(
            modifier = Modifier
                .padding(start = 10.dp, end = 10.dp, top = 8.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(id = icon()),
                contentDescription = "icon",
                tint = contentColor
            )
            AnimatedVisibility(visible = selected) {
                Text(
                    text = title(),
                    color = contentColor,
                    style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp)
                )
            }
        }
    }
}


