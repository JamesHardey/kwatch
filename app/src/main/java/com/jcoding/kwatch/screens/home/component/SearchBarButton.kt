package com.jcoding.kwatch.screens.home.component

import android.widget.Button
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults

import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun SearchBar(
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {

    Box(modifier = Modifier
        .padding(top = 20.dp, bottom = 8.dp)
        .clip(CircleShape)
        .clickable(onClick = onClick)
    ){
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ){
            Icon(Icons.Default.Search,contentDescription = null)
            Spacer(Modifier.padding(horizontal = 8.dp))
            Text(text="Search", fontSize = 14.sp)
        }

//        TextField(
//            value = "",
//            onValueChange = {},
//            leadingIcon = { Icon(Icons.Default.Search,contentDescription = null) },
////            trailingIcon = {Icon(painter = painterResource(id = R.drawable.filter),contentDescription = null)},
//            placeholder = {
//                Text(text="Search", fontSize = 14.sp)
//            },
//            modifier = Modifier
//                .fillMaxWidth()
//                .height(50.dp)
//            ,
//            colors = TextFieldDefaults.textFieldColors(
//                focusedIndicatorColor = Color.Transparent,
//                unfocusedIndicatorColor = Color.Transparent,
//                cursorColor = Color.DarkGray
//            ),
//        )
    }
}

@Preview
@Composable
fun Display() {
    SearchBar {

    }
}