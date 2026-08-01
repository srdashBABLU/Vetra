package com.truelokal.vetra.presentation.components.badge

import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.GppBad
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.size.Scale

@Composable
@Preview(showBackground = true)
fun VerifiedBadge(
    verified : Boolean = true,
    onClick : () -> Unit = {},
    scale: Float = 1f
){
    Icon(
        imageVector = if(verified) Icons.Outlined.Verified else Icons.Outlined.GppBad,
        contentDescription = if (verified) "User Verified" else "User Not Verified",
        tint = if(verified) MaterialTheme.colorScheme.primary else Color.Gray.copy(0.7f),
        modifier = Modifier
            .clip(RoundedCornerShape(4.dp))
            .clickable(onClick = onClick)
            .scale(scale)
    )
}