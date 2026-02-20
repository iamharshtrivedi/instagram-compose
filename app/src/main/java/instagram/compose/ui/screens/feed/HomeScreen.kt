package instagram.compose.ui.screens.feed

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import instagram.compose.ui.screens.post.Post
import instagram.compose.ui.screens.feed.reels_suggestions.ReelSuggestion
import instagram.compose.ui.screens.feed.story.StoriesBar
import com.example.instagramclone.ui.screens.feed.threads_suggestions.ThreadsBlock
import instagram.compose.data.Dummy

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(modifier: Modifier, pagerState: PagerState, navController: NavHostController) {
    LazyColumn(modifier = modifier) {
        stickyHeader {
            TopBar(pagerState)
        }
        item {
            StoriesBar()
        }
        item{
            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp), thickness = 0.5.dp)
        }
        items(Dummy.postsGroup1, key = {it.id}){
            Post(it)
        }
        item{
            ThreadsBlock()
        }
        items(Dummy.postsGroup2, key = {it.id}){
            Post(it)
        }
        item {
            ReelSuggestion(navController = navController)
        }
        items(Dummy.postsGroup3, key = {it.id}){
            Post(it)
        }

    }
}

@OptIn(ExperimentalFoundationApi::class)
@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    val navController = rememberNavController()
    // Use rememberPagerState instead of PagerState constructor
    val pagerState = rememberPagerState(initialPage = 0, pageCount = { Dummy.postsGroup1.size + Dummy.postsGroup2.size + Dummy.postsGroup3.size + 3 }) // Adjust pageCount as needed
    HomeScreen(
        modifier = Modifier,
        pagerState = pagerState,
        navController = navController
    )
}