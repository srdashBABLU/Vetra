package com.truelokal.vetra.presentation.screens.main.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.truelokal.vetra.data.manager.caveat_fontFamily
import com.truelokal.vetra.data.manager.dashedBorder

@Composable
@Preview(showBackground = true)
fun HomeScreenTopAppBar(
    navController: NavController = rememberNavController()
){
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Vetra",
            fontWeight = FontWeight.SemiBold,
            fontFamily = caveat_fontFamily(),
            fontSize = 34.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
        Row(
            modifier = Modifier,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Card(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable(onClick = {

                    }),
                shape = CircleShape,
                colors = CardDefaults.cardColors(Color.Transparent)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Search,
                    contentDescription = "Search Icon",
                    modifier = Modifier.padding(6.dp)
                )
            }

            Card(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable(onClick = {

                    }),
                shape = CircleShape,
                colors = CardDefaults.cardColors(Color.Transparent)
            ) {
                Icon(
                    imageVector = Icons.Rounded.NotificationsActive,
                    contentDescription = "Notification icon",
                    modifier = Modifier.padding(6.dp)
                )
            }

            Card(
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable(onClick = {

                    }),
                shape = CircleShape,
                colors = CardDefaults.cardColors(Color.Transparent)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Add,
                    contentDescription = "Add Icon",
                    modifier = Modifier.padding(6.dp)
                )
            }

        }
    }
}