package com.jcoding.kwatch.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.jcoding.kwatch.R
import com.jcoding.kwatch.screens.download.TopBarHeader
import com.jcoding.kwatch.ui.theme.TextColorGrey

@Composable
fun PrivacyScreens(
    modifier: Modifier = Modifier,
    onBackClicked: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 4.dp, vertical = 8.dp)
    ) {
          TopBarHeader(
            title = "Privacy Policy",
            onBackClicked = onBackClicked
          )

        Text(
            text ="Terms",
            modifier = Modifier
                .padding(vertical = 12.dp, horizontal = 16.dp),
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Medium),
        )

        Text(
            text = stringResource(id = R.string.terms),
            modifier = Modifier
                .padding(horizontal = 16.dp),
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Normal),
            color = TextColorGrey
        )

        Spacer(Modifier.height(16.dp))

        Text(
            text ="Changes to the Service and/or Terms:",
            modifier = Modifier
                .padding(vertical = 12.dp, horizontal = 16.dp),
            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Medium),
        )

        Text(
            text = stringResource(id = R.string.terms),
            modifier = Modifier
                .padding(horizontal = 16.dp),
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Normal),
            color = TextColorGrey
        )
    }
}