package instagram.compose.ui.screens.post

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import instagram.compose.R
import instagram.compose.data.Media
import instagram.compose.data.Post
import instagram.compose.data.date
import instagram.compose.ui.screens.profile.ProfilePhoto

@Composable
fun Post(post: Post) {
    Column {
        val modifier = Modifier.padding(horizontal = 10.dp).padding(bottom = 5.dp)
        PostHeader(modifier = modifier, post = post)
        if (post.media.isNotEmpty()) {
            PostCarousel(post.media)
        }
        PostFooter(post)
        Spacer(Modifier.height(15.dp))
    }
}

@Composable
fun PostCarousel(media: List<Media>) {
    val pagerState = rememberPagerState(pageCount = { media.size })

    Box(contentAlignment = Alignment.BottomCenter) {
        HorizontalPager(state = pagerState, modifier = Modifier.fillMaxWidth().height(400.dp)) {
            page ->
            when (val item = media[page]) {
                is Media.Image -> {
                    Image(
                        painterResource(item.resId),
                        null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                is Media.Video -> {
                    VideoPlayer(
                        videoUri = Uri.parse("android.resource://instagram.compose/" + item.resId),
                        thumbnailResId = item.thumbnailResId,
                        modifier = Modifier.fillMaxWidth(),
                        playWhenReady = pagerState.currentPage == page
                    )
                }
            }
        }
        if (media.size > 1) {
            Row(
                Modifier
                    .padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                repeat(media.size) { iteration ->
                    val color = if (pagerState.currentPage == iteration) Color.White else Color.LightGray.copy(alpha = 0.5f)
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(color)
                            .size(6.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun PostHeader(
    extraMessageLeft: String? = null,
    extraMessageRight: String? = null,
    modifier: Modifier = Modifier,
    post: Post
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
        ) {
            ProfilePhoto(0, 45.dp, post.profilePhoto)
            Spacer(Modifier.width(5.dp))
            Text(post.username)
            if (!extraMessageLeft.isNullOrEmpty()) {
                Spacer(Modifier.width(8.dp))
                Text(extraMessageLeft)
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (!extraMessageRight.isNullOrEmpty()) {
                Text(extraMessageRight)
                Spacer(Modifier.width(8.dp))
            }
            Icon(
                painterResource(R.drawable.ic_more_vert_24),
                contentDescription = null
            )

        }
    }
}

@Composable
fun PostFooter(post: Post) {
    Column {
        PostFooterIconRow(post)
        Text(
            buildAnnotatedString {
                withStyle(style = SpanStyle(fontWeight = FontWeight.Normal, fontSize = 15.sp)) {
                    append(post.username)
                }
                withStyle(style = SpanStyle(fontWeight = FontWeight.Light, fontSize = 14.sp)) {
                    append(" " + post.description)
                }
            },
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(horizontal = 10.dp)
        )
        Text(
            post.date(),
            modifier = Modifier.padding(horizontal = 10.dp),
            fontWeight = FontWeight.Thin,
            fontSize = 10.sp,
            color = Color.Gray
        )
    }
}


@Composable
fun PostFooterIconRow(post: Post) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(10.dp),
        horizontalArrangement = Arrangement.spacedBy(3.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(Modifier.size(0.dp))
        SelectableIcon(R.drawable.ic_heart_24, R.drawable.ic_heart_filled_24, Color.Red)
        Spacer(Modifier.size(0.dp))

        Text(post.likes.toString())
        Spacer(Modifier.size(7.dp))

        Icon(painterResource(R.drawable.ic_comment_24), null)
        Spacer(Modifier.size(0.dp))

        Text(post.comments.toString())
        Spacer(Modifier.size(7.dp))

        Icon(painterResource(R.drawable.ic_share_24), null)
        Spacer(modifier = Modifier.weight(1f))
        SelectableIcon(R.drawable.ic_save_24, R.drawable.ic_save_filled_24)
    }
}

@Preview(showBackground = true)
@Composable
fun PostPreview() {
    val samplePost = Post(
        profilePhoto = R.drawable.profile_photo_01, // Using a dummy drawable
        media = listOf(Media.Image(R.drawable.post_01)), // Using a dummy drawable
        username = "sample_user",
        description = "This is a sample post description for preview purposes.",
        likes = 123,
        comments = 45,
        shares = 67,
        year = 2024,
        month = 7,
        day = 17
    )
    Post(post = samplePost)
}
