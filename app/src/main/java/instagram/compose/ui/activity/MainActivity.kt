package instagram.compose.ui.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalContext
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import instagram.compose.ui.screens.Screen
import instagram.compose.ui.navigation.Navigation
import instagram.compose.ui.screens.chat.ChatsScreen
import instagram.compose.ui.screens.feed.BottomBar
import instagram.compose.ui.screens.post.NewPostScreen
import instagram.compose.ui.theme.InstagramCompose

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge() // Called enableEdgeToEdge here
        super.onCreate(savedInstanceState)
        installSplashScreen()

        setContent {
            InstagramCompose {

                val navController = rememberNavController()
                val currentBackStackEntry by navController.currentBackStackEntryAsState()
                val pagerState = rememberPagerState(initialPage = 1, pageCount = { 3 })
                val scrollEnabled =
                    currentBackStackEntry?.destination?.route == Screen.Home.route || pagerState.currentPage == 0

                val context = LocalContext.current
                val window = (context as ComponentActivity).window
                // WindowCompat.setDecorFitsSystemWindows(window, false) // Removed
                // window.statusBarColor = Color.TRANSPARENT // Removed
                // window.navigationBarColor = Color.TRANSPARENT // Removed
                val useDarkIcons = MaterialTheme.colorScheme.background.luminance() > 0.5f

                WindowCompat.getInsetsController(window, window.decorView).apply {
                    isAppearanceLightStatusBars = useDarkIcons
                    isAppearanceLightNavigationBars = useDarkIcons
                }

                HorizontalPager(
                    pagerState,
                    beyondViewportPageCount = 3, userScrollEnabled = scrollEnabled,
                    modifier = Modifier.fillMaxSize().navigationBarsPadding()
                        .statusBarsPadding().background(MaterialTheme.colorScheme.background)
                )
                {
                    when (it) {
                        0 -> NewPostScreen()
                        1 -> {
                            Scaffold(
                                modifier = Modifier
                                    .fillMaxSize(),
                                bottomBar = { BottomBar(navController, pagerState) },
                            ) { innerPadding ->
                                Navigation(navController, innerPadding, pagerState)
                            }
                        }

                        2 -> ChatsScreen(pagerState)
                    }
                }
            }
        }
    }
}
