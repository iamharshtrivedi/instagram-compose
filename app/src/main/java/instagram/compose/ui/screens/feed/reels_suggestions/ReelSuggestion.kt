package instagram.compose.ui.screens.feed.reels_suggestions

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import instagram.compose.utils.clickableNoEffect
import instagram.compose.data.Dummy
import instagram.compose.data.Media
import instagram.compose.ui.screens.Screen

@Composable
fun ReelSuggestion(navController: NavHostController){
    Column(Modifier.padding(vertical = 10.dp)) {
        Text("Suggested reels", modifier = Modifier.padding(horizontal = 10.dp).padding(bottom = 5.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {

            item{
                Spacer(Modifier)
            }
            items(Dummy.reels){ reel->
                val media = reel.media.first()
                val drawable = if (media is Media.Image) media.resId else (media as Media.Video).thumbnailResId
                Image(
                    painter = painterResource(drawable),
                    null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.width(162.dp).height(254.dp).clip(RoundedCornerShape(10.dp)).clickableNoEffect {
                        navController.navigate(Screen.Reels.route)
                    }
                )
            }
            item{
                Spacer(Modifier)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ReelSuggestionPreview() {
    val navController = rememberNavController()
    ReelSuggestion(navController = navController)
}