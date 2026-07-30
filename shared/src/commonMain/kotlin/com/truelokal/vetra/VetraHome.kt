package com.truelokal.vetra

import androidx.compose.foundation.layout.width
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material3.Icon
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

/**
 * Direct, hardcoded light-theme colors — deliberately NOT pulled from
 * MaterialTheme.colorScheme, per request. These mirror the same palette used
 * in Theme.kt (`LightColors`) so the screen still looks consistent with the
 * rest of the app, it's just wired without the theming indirection.
 */
private object HomeColors {
    val Background      = Color(0xFFF7F8FA)  // surface-1
    val Surface         = Color(0xFFFFFFFF)  // surface-2 (cards, bars)
    val Border           = Color(0xFFE4E6EA)

    val TextPrimary      = Color(0xFF1B1E24)
    val TextSecondary    = Color(0xFF5B6270)
    val TextMuted        = Color(0xFF8B909B)

    val Accent           = Color(0xFF2F6FED)  // primary / verified blue
    val AccentContainer  = Color(0xFFE3ECFF)
    val OnAccentContainer = Color(0xFF16345C)

    val Success          = Color(0xFF1F9D64)
    val SuccessContainer = Color(0xFFDCF3E7)
    val OnSuccessContainer = Color(0xFF0D4B2E)
}

@Composable
fun HomeScreen(
    innerPaddingValues: PaddingValues,
    onSearchClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
    onCompleteProfileClick: () -> Unit = {},
    onPostClick: (String) -> Unit = {},
    onMatchClick: (String) -> Unit = {},
    onCommunityClick: (String) -> Unit = {},
) {
    Column(
        modifier = Modifier.padding(innerPaddingValues)
            .fillMaxWidth()
            .background(HomeColors.Background),
    ) {
        HomeTopBar(onSearchClick = onSearchClick, onNotificationsClick = onNotificationsClick)

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(bottom = 12.dp),
        ) {
            item { StoriesRow() }

            item {
                ProfileCompletionBanner(
                    percent = 60,
                    onClick = onCompleteProfileClick,
                )
            }

            item {
                PostCard(
                    authorName = "Dr. Ananya Rao",
                    authorRole = "Cardiologist · Verified Expert · 2h",
                    verified = true,
                    body = "Sharing takeaways from this week's cardiology research symposium — three findings worth knowing.",
                    likeCount = 128,
                    commentCount = 24,
                    onClick = { onPostClick("post-1") },
                )
            }

            item {
                PostCard(
                    authorName = "Dr. Bharadwaj Rao",
                    authorRole = "Cardiologist · Verified Expert · 2h",
                    verified = true,
                    body = "Sharing takeaways from this week's cardiology research symposium — three findings worth knowing.",
                    likeCount = 128,
                    commentCount = 24,
                    onClick = { onPostClick("post-1") },
                )
            }

            item {
                SuggestedMatchCard(
                    name = "Arjun Mehta, 30",
                    subtitle = "Software Engineer · Verified · 82% match",
                    onClick = { onMatchClick("match-1") },
                )
            }
            item {
                SuggestedMatchCard(
                    name = "Arjun Mehta, 30",
                    subtitle = "Software Engineer · Verified · 82% match",
                    onClick = { onMatchClick("match-1") },
                )
            }
            item {
                SuggestedMatchCard(
                    name = "Arjun Mehta, 30",
                    subtitle = "Software Engineer · Verified · 82% match",
                    onClick = { onMatchClick("match-1") },
                )
            }
            item {
                SuggestedMatchCard(
                    name = "Arjun Mehta, 30",
                    subtitle = "Software Engineer · Verified · 82% match",
                    onClick = { onMatchClick("match-1") },
                )
            }

            item {
                CommunityHighlightCard(
                    name = "Applied Research community",
                    subtitle = "14 new posts today",
                    onClick = { onCommunityClick("community-1") },
                )
            }

            item {
                CommunityHighlightCard(
                    name = "Applied Research community",
                    subtitle = "14 new posts today",
                    onClick = { onCommunityClick("community-1") },
                )
            }

            item {
                PostCard(
                    authorName = "Dr. Ananya Rao",
                    authorRole = "Cardiologist · Verified Expert · 2h",
                    verified = true,
                    body = "Sharing takeaways from this week's cardiology research symposium — three findings worth knowing.",
                    likeCount = 128,
                    commentCount = 24,
                    onClick = { onPostClick("post-1") },
                )
            }

            item {
                SuggestedMatchCard(
                    name = "Arjun Mehta, 30",
                    subtitle = "Software Engineer · Verified · 82% match",
                    onClick = { onMatchClick("match-1") },
                )
            }


            item {
                PostCard(
                    authorName = "Dr. Ananya Rao",
                    authorRole = "Cardiologist · Verified Expert · 2h",
                    verified = true,
                    body = "Sharing takeaways from this week's cardiology research symposium — three findings worth knowing.",
                    likeCount = 128,
                    commentCount = 24,
                    onClick = { onPostClick("post-1") },
                )
            }

            item {
                SuggestedMatchCard(
                    name = "Arjun Mehta, 30",
                    subtitle = "Software Engineer · Verified · 82% match",
                    onClick = { onMatchClick("match-1") },
                )
            }

            item {
                PostCard(
                    authorName = "Dr. Ananya Rao",
                    authorRole = "Cardiologist · Verified Expert · 2h",
                    verified = true,
                    body = "Sharing takeaways from this week's cardiology research symposium — three findings worth knowing.",
                    likeCount = 128,
                    commentCount = 24,
                    onClick = { onPostClick("post-1") },
                )
            }
            item {
                PostCard(
                    authorName = "Dr. Ananya Rao",
                    authorRole = "Cardiologist · Verified Expert · 2h",
                    verified = true,
                    body = "Sharing takeaways from this week's cardiology research symposium — three findings worth knowing.",
                    likeCount = 128,
                    commentCount = 24,
                    onClick = { onPostClick("post-1") },
                )
            }
            item {
                SuggestedMatchCard(
                    name = "Arjun Mehta, 30",
                    subtitle = "Software Engineer · Verified · 82% match",
                    onClick = { onMatchClick("match-1") },
                )
            }

            item {
                PostCard(
                    authorName = "Dr. Ananya Rao",
                    authorRole = "Cardiologist · Verified Expert · 2h",
                    verified = true,
                    body = "Sharing takeaways from this week's cardiology research symposium — three findings worth knowing.",
                    likeCount = 128,
                    commentCount = 24,
                    onClick = { onPostClick("post-1") },
                )
            }
            item {
                SuggestedMatchCard(
                    name = "Arjun Mehta, 30",
                    subtitle = "Software Engineer · Verified · 82% match",
                    onClick = { onMatchClick("match-1") },
                )
            }

            item {
                PostCard(
                    authorName = "Dr. Ananya Rao",
                    authorRole = "Cardiologist · Verified Expert · 2h",
                    verified = true,
                    body = "Sharing takeaways from this week's cardiology research symposium — three findings worth knowing.",
                    likeCount = 128,
                    commentCount = 24,
                    onClick = { onPostClick("post-1") },
                )
            }
            item {
                SuggestedMatchCard(
                    name = "Arjun Mehta, 30",
                    subtitle = "Software Engineer · Verified · 82% match",
                    onClick = { onMatchClick("match-1") },
                )
            }

            item {
                PostCard(
                    authorName = "Dr. Ananya Rao",
                    authorRole = "Cardiologist · Verified Expert · 2h",
                    verified = true,
                    body = "Sharing takeaways from this week's cardiology research symposium — three findings worth knowing.",
                    likeCount = 128,
                    commentCount = 24,
                    onClick = { onPostClick("post-1") },
                )
            }
            item {
                SuggestedMatchCard(
                    name = "Arjun Mehta, 30",
                    subtitle = "Software Engineer · Verified · 82% match",
                    onClick = { onMatchClick("match-1") },
                )
            }

            item {
                PostCard(
                    authorName = "Dr. Ananya Rao",
                    authorRole = "Cardiologist · Verified Expert · 2h",
                    verified = true,
                    body = "Sharing takeaways from this week's cardiology research symposium — three findings worth knowing.",
                    likeCount = 128,
                    commentCount = 24,
                    onClick = { onPostClick("post-1") },
                )
            }
            item {
                SuggestedMatchCard(
                    name = "Arjun Mehta, 30",
                    subtitle = "Software Engineer · Verified · 82% match",
                    onClick = { onMatchClick("match-1") },
                )
            }

            item {
                PostCard(
                    authorName = "Dr. Ananya Rao",
                    authorRole = "Cardiologist · Verified Expert · 2h",
                    verified = true,
                    body = "Sharing takeaways from this week's cardiology research symposium — three findings worth knowing.",
                    likeCount = 128,
                    commentCount = 24,
                    onClick = { onPostClick("post-1") },
                )
            }
        }

        HomeBottomNav(activeTab = HomeTab.Feed)
    }
}

// ---------- Top bar ----------

@Composable
private fun HomeTopBar(
    onSearchClick: () -> Unit,
    onNotificationsClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(HomeColors.Surface)
            .border(width = 0.5.dp, color = HomeColors.Border)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = "Vetra",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = HomeColors.TextPrimary,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Icon(
                imageVector = Icons.Filled.Search,
                contentDescription = "Search",
                tint = HomeColors.TextSecondary,
                modifier = Modifier.size(20.dp).clickable(onClick = onSearchClick),
            )
            Icon(
                imageVector = Icons.Filled.Notifications,
                contentDescription = "Notifications",
                tint = HomeColors.TextSecondary,
                modifier = Modifier.size(20.dp).clickable(onClick = onNotificationsClick),
            )
            InitialsAvatar(initials = "AK", size = 26.dp)
        }
    }
}

// ---------- Stories row ----------

private data class Story(val name: String, val isSelf: Boolean = false)

private val sampleStories = listOf(
    Story("Your story", isSelf = true),
    Story("Priya"),
    Story("Rohit"),
    Story("Meera"),
    Story("Suresh"),
    Story("Kuldeep"),
    Story("Sekhar"),
    Story("Viki"),
    Story("Sunny")
)

@Composable
private fun StoriesRow() {
    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .background(HomeColors.Surface)
            .border(width = 0.5.dp, color = HomeColors.Border)
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 14.dp),
    ) {
        items(sampleStories) { story ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(if (story.isSelf) HomeColors.AccentContainer else HomeColors.Background)
                        .then(
                            if (story.isSelf) Modifier.border(2.dp, HomeColors.Accent, CircleShape)
                            else Modifier
                        ),
                )
                Text(
                    text = story.name,
                    fontSize = 11.sp,
                    color = HomeColors.TextSecondary,
                )
            }
        }
    }
}

// ---------- Profile completion banner ----------

@Composable
private fun ProfileCompletionBanner(percent: Int, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 12.dp)
            .background(HomeColors.AccentContainer, RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "Profile $percent% complete",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = HomeColors.OnAccentContainer,
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = "Verify your education to get 3x more views",
                fontSize = 12.sp,
                color = HomeColors.OnAccentContainer,
            )
        }
        Icon(
            imageVector = Icons.Filled.ChevronRight,
            contentDescription = null,
            tint = HomeColors.OnAccentContainer,
            modifier = Modifier.size(16.dp),
        )
    }
}

// ---------- Post card ----------

@Composable
private fun PostCard(
    authorName: String,
    authorRole: String,
    verified: Boolean,
    body: String,
    likeCount: Int,
    commentCount: Int,
    onClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 12.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            InitialsAvatar(initials = authorName.take(2).uppercase(), size = 36.dp)
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(authorName, fontSize = 13.sp, fontWeight = FontWeight.Medium, color = HomeColors.TextPrimary)
                    if (verified) {
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.Filled.Verified,
                            contentDescription = "Verified",
                            tint = HomeColors.Accent,
                            modifier = Modifier.size(13.dp),
                        )
                    }
                }
                Text(authorRole, fontSize = 11.sp, color = HomeColors.TextMuted)
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(body, fontSize = 13.sp, color = HomeColors.TextPrimary, lineHeight = 19.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            IconStat(icon = Icons.Filled.Favorite, label = "$likeCount")
            IconStat(icon = Icons.Outlined.ChatBubbleOutline, label = "$commentCount")
            IconStat(icon = Icons.Filled.Share, label = "Share")
        }
    }
}

@Composable
private fun IconStat(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        Icon(icon, contentDescription = null, tint = HomeColors.TextMuted, modifier = Modifier.size(15.dp))
        Text(label, fontSize = 12.sp, color = HomeColors.TextMuted)
    }
}

// ---------- Suggested match card ----------

@Composable
private fun SuggestedMatchCard(name: String, subtitle: String, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 6.dp)
            .background(HomeColors.Background, RoundedCornerShape(12.dp))
            .padding(12.dp),
    ) {
        Text(
            text = "Suggested for you",
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = HomeColors.TextSecondary,
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(HomeColors.Surface)
                    .border(0.5.dp, HomeColors.Border, CircleShape),
            )
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(name, fontSize = 13.sp, fontWeight = FontWeight.Medium, color = HomeColors.TextPrimary)
                Text(subtitle, fontSize = 12.sp, color = HomeColors.TextMuted)
            }
            Text(
                text = "View",
                fontSize = 12.sp,
                color = HomeColors.Surface,
                modifier = Modifier
                    .background(HomeColors.Accent, RoundedCornerShape(8.dp))
                    .clickable(onClick = onClick)
                    .padding(horizontal = 12.dp, vertical = 6.dp),
            )
        }
    }
}

// ---------- Community highlight card ----------

@Composable
private fun CommunityHighlightCard(name: String, subtitle: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .background(HomeColors.SuccessContainer, RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Filled.Science,
                contentDescription = null,
                tint = HomeColors.OnSuccessContainer,
                modifier = Modifier.size(16.dp),
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(name, fontSize = 13.sp, fontWeight = FontWeight.Medium, color = HomeColors.TextPrimary)
            Text(subtitle, fontSize = 11.sp, color = HomeColors.TextMuted)
        }
    }
}

// ---------- Bottom nav ----------

private enum class HomeTab { Feed, Communities, Matrimony, Messages, Profile }

@Composable
private fun HomeBottomNav(activeTab: HomeTab) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(HomeColors.Surface)
            .border(width = 0.5.dp, color = HomeColors.Border)
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
    ) {
        NavItem("Feed", Icons.Filled.Home, activeTab == HomeTab.Feed)
        NavItem("Communities", Icons.Filled.Groups, activeTab == HomeTab.Communities)
        NavItem("Matrimony", Icons.Filled.Favorite, activeTab == HomeTab.Matrimony)
        NavItem("Messages", Icons.Filled.Message, activeTab == HomeTab.Messages)
        NavItem("Profile", Icons.Filled.Person, activeTab == HomeTab.Profile)
    }
}

@Composable
private fun NavItem(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, active: Boolean) {
    val tint = if (active) HomeColors.Accent else HomeColors.TextMuted
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Icon(icon, contentDescription = label, tint = tint, modifier = Modifier.size(20.dp))
        Text(label, fontSize = 9.sp, color = tint)
    }
}

// ---------- Shared avatar helper ----------

@Composable
private fun InitialsAvatar(initials: String, size: androidx.compose.ui.unit.Dp) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(HomeColors.AccentContainer),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = initials,
            fontSize = (size.value / 3).sp,
            fontWeight = FontWeight.Medium,
            color = HomeColors.OnAccentContainer,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    HomeScreen(innerPaddingValues = PaddingValues.Zero)
}