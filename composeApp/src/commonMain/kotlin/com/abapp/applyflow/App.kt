package com.abapp.applyflow

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import com.abapp.applyflow.ui.screen.SplashScreen
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.core.stack.StackEvent
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.navigator.currentOrThrow
import io.kamel.core.config.KamelConfig
import io.ktor.client.HttpClient
import org.koin.compose.koinInject
import com.abapp.applyflow.utils.AppPreferences
import com.abapp.applyflow.ui.theme.AppFlowTheme
import com.abapp.applyflow.ui.screen.MainScreen
import com.abapp.applyflow.viewmodel.AppViewModel





@Composable
@Preview
fun App() {

    KamelConfig {
        HttpClient()

        AppFlowTheme {
            Navigator(SplashScreenNav) { navigator ->
                AnimatedContent(
                    targetState = navigator.lastItem,
                    transitionSpec = {
                        if (navigator.lastEvent == StackEvent.Pop) {
                            slideInHorizontally(
                                initialOffsetX = { fullWidth -> -fullWidth },
                                animationSpec = tween(300)
                            ) togetherWith slideOutHorizontally(
                                targetOffsetX = { fullWidth -> fullWidth / 3 },
                                animationSpec = tween(300)
                            )
                        } else {
                            slideInHorizontally(
                                initialOffsetX = { fullWidth -> fullWidth },
                                animationSpec = tween(300)
                            ) togetherWith slideOutHorizontally(
                                targetOffsetX = { fullWidth -> -fullWidth / 3 },
                                animationSpec = tween(300)
                            )
                        }
                    }
                ) { screen: Screen ->
                    screen.Content()
                }
            }
        }
    }
}





//splash
object SplashScreenNav : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow

        //prefs
        val prefs: AppPreferences = koinInject()



        SplashScreen(
            splashTime = 3100,
            onSplashFinished = {
                //got to next screen
                navigator.replace(MainScreenNav)
            }
        )
    }
}






//main screen
object MainScreenNav : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow

        //store
        val prefs: AppPreferences = koinInject()

        //viewmodel
        val appViewModel: AppViewModel = koinInject()


        MainScreen(
            appPreferences = prefs,
            appViewModel = appViewModel,
        )

    }
}
