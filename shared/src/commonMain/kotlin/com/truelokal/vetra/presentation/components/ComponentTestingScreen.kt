package com.truelokal.vetra.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil3.PlatformContext
import com.truelokal.vetra.data.manager.rememberPlatformContext
import com.truelokal.vetra.presentation.components.badge.VerifiedBadge
import com.truelokal.vetra.presentation.components.badge.VerifiedBadgeWithText
import com.truelokal.vetra.presentation.components.buttons.BackButton
import com.truelokal.vetra.presentation.components.buttons.ContinueButton
import com.truelokal.vetra.presentation.components.buttons.CustomTextButton
import com.truelokal.vetra.presentation.components.buttons.DeleteButton
import com.truelokal.vetra.presentation.components.buttons.FollowButton
import com.truelokal.vetra.presentation.components.buttons.FollowStatus
import com.truelokal.vetra.presentation.components.buttons.PassButton
import com.truelokal.vetra.presentation.components.cards.avatar.AvatarCircle
import com.truelokal.vetra.presentation.components.cards.avatar.AvatarCircleType
import com.truelokal.vetra.presentation.components.chips.ReputationChip
import com.truelokal.vetra.presentation.components.dialogues.unfollow.UnfollowDialoguePreview
import com.truelokal.vetra.presentation.components.messages.ChatPreview
import com.truelokal.vetra.presentation.components.pills.StatusPill
import com.truelokal.vetra.presentation.components.pills.UserStatus
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

@Composable
@Preview(showBackground = true)
fun ComponentTestingScreen(
    innerPaddingValues: PaddingValues = PaddingValues(0.dp),
    navController: NavController = rememberNavController()
){
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPaddingValues)
            .padding(start = 16.dp ,end = 16.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        item {
            ContinueButton()
        }
        item {
            BackButton()
        }
        item {
            DeleteButton()
        }
        item {
            CustomTextButton()
        }

        item {
            VerifiedBadge(verified = false)
        }
        item {
            VerifiedBadgeWithText( verified = true)
        }

        item {
            ReputationChip(data = "68")
        }
        item {
            ReputationChip(
                data = "92 - Top 5%"
            )
        }

        item {
            StatusPill(status = UserStatus.ACTIVE)
        }
        item {
            StatusPill(status = UserStatus.SUSPENDED)
        }
        item {
            StatusPill(status = UserStatus.IN_REVIEW)
        }
        item {
            StatusPill(status = UserStatus.NOT_STARTED)
        }
        item {
            StatusPill(status = UserStatus.DELETED)
        }
        item {
            StatusPill(status = UserStatus.DISABLED)
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AvatarCircle(
                    imageUrl = "https://example.com",
                    name = "Deepak Samal",
                    type = AvatarCircleType.Small
                )
                AvatarCircle(
                    imageUrl = "https://example.com",
                    name = "Deepak Samal",
                    type = AvatarCircleType.Medium
                )
                AvatarCircle(
                    imageUrl = "https://example.com",
                    name = "Deepak Samal",
                    type = AvatarCircleType.Large
                )
                AvatarCircle(
                    imageUrl = "https://example.com",
                    name = "Deepak Samal",
                    type = AvatarCircleType.ExtraLarge
                )
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AvatarCircle(
                    imageUrl = "",
                    name = "Deepak Samal",
                    type = AvatarCircleType.Small
                )
                AvatarCircle(
                    imageUrl = "",
                    name = "Deepak Samal",
                    type = AvatarCircleType.Medium
                )
                AvatarCircle(
                    imageUrl = "",
                    name = "Deepak Samal",
                    type = AvatarCircleType.Large
                )
                AvatarCircle(
                    imageUrl = "",
                    name = "Abhijeet Ojha Mohapatra",
                    type = AvatarCircleType.ExtraLarge
                )
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AvatarCircle(
                    imageUrl = "https://plus.unsplash.com/premium_photo-1683121366070-5ceb7e007a97?fm=jpg&q=60&w=3000&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8dXNlcnxlbnwwfHwwfHx8MA%3D%3D",
                    name = "Deepak Samal",
                    type = AvatarCircleType.Small
                )
                AvatarCircle(
                    imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTjBrbaAtYuv0DfxB2yBXxQeYJXHqno3Z0fpFdOb-vfLVAFe-YQ0z1RbF0&s=11",
                    name = "Deepak Samal",
                    type = AvatarCircleType.Medium
                )
                AvatarCircle(
                    imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTjBrbaAtYuv0DfxB2yBXxQeYJXHqno3Z0fpFdOb-vfLVAFe-YQ0z1RbF0&s=10",
                    name = "Deepak Samal",
                    type = AvatarCircleType.Large
                )
                AvatarCircle(
                    imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTjBrbaAtYuv0DfxB2yBXxQeYJXHqno3Z0fpFdOb-vfLVAFe-YQ0z1RbF0&s=10",
                    name = "Deepak Samal",
                    type = AvatarCircleType.ExtraLarge
                )
            }
        }


        item {
            var status: FollowStatus by remember { mutableStateOf(FollowStatus.Follow) }
            val scope = rememberCoroutineScope()
            FollowButton(
                status = status,
                onClick = {
                    status = FollowStatus.Requested
                    scope.launch {
                        delay(3000.milliseconds)
                        status = FollowStatus.Following
                    }
                }
            )
        }
        item {
            FollowButton(status = FollowStatus.Following)
        }
        item {
            FollowButton(status = FollowStatus.Requested)
        }

        item {
            UnfollowDialoguePreview()
        }

        item {
            PassButton()
        }

        item {
            ChatPreview()
        }
    }
}