package com.azimut.arapcakelimeogreniyorum

import android.Manifest
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.azimut.arapcakelimeogreniyorum.data.local.AppDatabase
import com.azimut.arapcakelimeogreniyorum.data.repository.ArabicLearningRepository
import com.azimut.arapcakelimeogreniyorum.data.repository.ArabicLearningRepositoryImpl
import com.azimut.arapcakelimeogreniyorum.ui.MainViewModel
import com.azimut.arapcakelimeogreniyorum.ui.alphabet.AlphabetGuideScreen
import com.azimut.arapcakelimeogreniyorum.ui.alphabet.AlphabetViewModel
import com.azimut.arapcakelimeogreniyorum.ui.dashboard.DashboardScreen
import com.azimut.arapcakelimeogreniyorum.ui.dashboard.DashboardScreenPreview
import com.azimut.arapcakelimeogreniyorum.ui.dashboard.DashboardViewModel
import com.azimut.arapcakelimeogreniyorum.ui.flashcards.FlashcardScreen
import com.azimut.arapcakelimeogreniyorum.ui.flashcards.FlashcardViewModel
import com.azimut.arapcakelimeogreniyorum.ui.navigation.AppBottomBar
import com.azimut.arapcakelimeogreniyorum.ui.navigation.AppBottomTab
import com.azimut.arapcakelimeogreniyorum.ui.navigation.AppTopBar
import com.azimut.arapcakelimeogreniyorum.ui.placement.PlacementTestScreen
import com.azimut.arapcakelimeogreniyorum.ui.placement.PlacementTestViewModel
import com.azimut.arapcakelimeogreniyorum.ui.quiz.DailyQuizScreen
import com.azimut.arapcakelimeogreniyorum.ui.quiz.DailyQuizViewModel
import com.azimut.arapcakelimeogreniyorum.ui.story.StoryDetailScreen
import com.azimut.arapcakelimeogreniyorum.ui.story.StoryListScreen
import com.azimut.arapcakelimeogreniyorum.ui.story.StoryViewModel
import com.azimut.arapcakelimeogreniyorum.ui.theme.ArapcakelimeogreniyorumTheme

import android.app.Application
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import com.azimut.arapcakelimeogreniyorum.ui.prayertimes.PrayerTimesViewModel

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.azimut.arapcakelimeogreniyorum.ui.prayertimes.PrayerTimesScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = AppDatabase.getInstance(applicationContext)
        val repository = ArabicLearningRepositoryImpl(database)

        setContent {
            ArapcakelimeogreniyorumTheme {
                MainAppContent(repository = repository)
            }
        }
    }
}

@Composable
fun MainAppScreen(
    currentTab: AppBottomTab,
    onTabSelected: (AppBottomTab) -> Unit,
    onPrayerTimesClick: (() -> Unit)? = null,
    prayerTimeSummary: String? = null,
    modifier: Modifier = Modifier,
    content: @Composable (Modifier) -> Unit
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            AppTopBar(
                title = currentTab.title,
                onPrayerTimesClick = onPrayerTimesClick,
                prayerTimeSummary = prayerTimeSummary
            )
        },
        bottomBar = {
            AppBottomBar(
                currentTab = currentTab,
                onTabSelected = onTabSelected
            )
        }
    ) { innerPadding ->
        content(Modifier.padding(innerPadding))
    }
}

@Composable
fun MainAppContent(repository: ArabicLearningRepository) {
    val context = LocalContext.current
    val application = context.applicationContext as Application

    val mainViewModel: MainViewModel = viewModel(
        factory = MainViewModel.Factory(repository)
    )
    val dashboardViewModel: DashboardViewModel = viewModel(
        factory = DashboardViewModel.Factory(repository)
    )
    val prayerTimesViewModel: PrayerTimesViewModel = viewModel(
        factory = PrayerTimesViewModel.Factory(application)
    )
    val alphabetViewModel: AlphabetViewModel = viewModel(
        factory = AlphabetViewModel.Factory(repository)
    )
    val flashcardViewModel: FlashcardViewModel = viewModel(
        factory = FlashcardViewModel.Factory(repository)
    )
    val storyViewModel: StoryViewModel = viewModel(
        factory = StoryViewModel.Factory(repository)
    )
    val dailyQuizViewModel: DailyQuizViewModel = viewModel(
        factory = DailyQuizViewModel.Factory(repository)
    )
    val placementTestViewModel: PlacementTestViewModel = viewModel(
        factory = PlacementTestViewModel.Factory(repository)
    )

    var showPrayerTimesScreen by remember { mutableStateOf(false) }
    val prayerTimesState by prayerTimesViewModel.uiState.collectAsState()

    // Permission launcher for Location and Notifications
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        if (permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true) {
            prayerTimesViewModel.fetchLocationAndPrayerTimes()
        }
    }

    LaunchedEffect(Unit) {
        val permissionsToRequest = mutableListOf(
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION
        )
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permissionsToRequest.add(Manifest.permission.POST_NOTIFICATIONS)
        }
        permissionLauncher.launch(permissionsToRequest.toTypedArray())
    }

    val currentTab by mainViewModel.currentTab.collectAsState()

    val topBarSummary = "${prayerTimesState.nextPrayer.titleTr} ${prayerTimesState.nextPrayerTimeStr}"

    MainAppScreen(
        currentTab = currentTab,
        onTabSelected = { tab ->
            showPrayerTimesScreen = false
            mainViewModel.selectTab(tab)
        },
        onPrayerTimesClick = { showPrayerTimesScreen = true },
        prayerTimeSummary = topBarSummary
    ) { contentModifier ->
        if (showPrayerTimesScreen) {
            PrayerTimesScreen(
                viewModel = prayerTimesViewModel,
                onBack = { showPrayerTimesScreen = false },
                modifier = contentModifier
            )
        } else {
            when (currentTab) {
                AppBottomTab.DASHBOARD -> {
                    DashboardScreen(
                        viewModel = dashboardViewModel,
                        onNavigateToTab = { tab -> mainViewModel.selectTab(tab) },
                        modifier = contentModifier
                    )
                }
            AppBottomTab.ALPHABET -> {
                AlphabetGuideScreen(
                    viewModel = alphabetViewModel,
                    modifier = contentModifier
                )
            }
            AppBottomTab.FLASHCARDS -> {
                FlashcardScreen(
                    viewModel = flashcardViewModel,
                    modifier = contentModifier
                )
            }
            AppBottomTab.STORIES -> {
                val storyUiState by storyViewModel.uiState.collectAsState()
                if (storyUiState.selectedStory != null) {
                    StoryDetailScreen(
                        viewModel = storyViewModel,
                        onBack = { storyViewModel.selectStory(null) },
                        modifier = contentModifier
                    )
                } else {
                    StoryListScreen(
                        viewModel = storyViewModel,
                        onStorySelect = { storyId -> storyViewModel.selectStory(storyId) },
                        modifier = contentModifier
                    )
                }
            }
            AppBottomTab.DAILY_QUIZ -> {
                DailyQuizScreen(
                    viewModel = dailyQuizViewModel,
                    onReturnToDashboard = { mainViewModel.selectTab(AppBottomTab.DASHBOARD) },
                    modifier = contentModifier
                )
            }
            AppBottomTab.PLACEMENT_TEST -> {
                PlacementTestScreen(
                    viewModel = placementTestViewModel,
                    onNavigateToFlashcards = { mainViewModel.selectTab(AppBottomTab.FLASHCARDS) },
                    modifier = contentModifier
                )
            }
        }
    }
}
}

@Composable
fun MainAppContentPreview() {
    MainAppScreen(
        currentTab = AppBottomTab.DASHBOARD,
        onTabSelected = {}
    ) { contentModifier ->
        Box(modifier = contentModifier) {
            DashboardScreenPreview()
        }
    }
}

@Preview(showBackground = true, name = "Light Mode")
@Preview(
    showBackground = true,
    name = "Dark Mode",
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun MainActivityPreview() {
    ArapcakelimeogreniyorumTheme {
        MainAppContentPreview()
    }
}
