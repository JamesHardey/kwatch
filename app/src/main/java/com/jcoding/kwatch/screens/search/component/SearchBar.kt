package com.jcoding.kwatch.screens.search.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jcoding.kwatch.screens.search.viewmodel.SearchViewModel
import com.jcoding.kwatch.ui.theme.PrimaryDark
import com.jcoding.kwatch.ui.theme.Soft
import io.grpc.internal.DnsNameResolver.SrvRecord


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchBar(
    newText: String,
    onSearchWithButtonClicked: () -> Unit,
    onSearchText: (String) -> Unit
) {
//    var text by remember { mutableStateOf(searchViewModel.searchText.value) }


    Box(modifier = Modifier
        .padding(top = 20.dp, bottom = 8.dp)
        .clip(CircleShape)
    ){
        TextField(
            value = newText,
            onValueChange = {
                onSearchText(it)
            },
            trailingIcon = {
                Icon(
                    Icons.Default.Search,
                    contentDescription = null,
                    modifier = Modifier
                        .clickable { onSearchWithButtonClicked() }
                ) },
            placeholder = {
                Text(
                    text="Search....",
                    fontSize = 16.sp,
                    modifier = Modifier.fillMaxHeight()
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                cursorColor = Soft,
                focusedTextColor = PrimaryDark,
                unfocusedTextColor = PrimaryDark,
            ),
            maxLines = 1,
            singleLine = true
        )
    }
}