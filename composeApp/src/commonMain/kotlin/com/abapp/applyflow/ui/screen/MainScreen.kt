package com.abapp.applyflow.ui.screen

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Login
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import applyflow.composeapp.generated.resources.Res
import applyflow.composeapp.generated.resources.ic_contact
import applyflow.composeapp.generated.resources.ic_menu
import applyflow.composeapp.generated.resources.ic_profile
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import com.abapp.applyflow.KmpBackHandler
import com.abapp.applyflow.LogD
import com.abapp.applyflow.ui.dialog.BottomSheetDialog
import com.abapp.applyflow.ui.route.Screen
import com.abapp.applyflow.ui.route.ScreenType
import com.abapp.applyflow.utils.AppPreferences
import com.abapp.applyflow.viewmodel.ViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    appPreferences: AppPreferences,
    viewModel: ViewModel
) {
    val scope = rememberCoroutineScope()



    //tab
    val selectedScreenType = viewModel.selectedScreenType

    val screens = listOf(
        ScreenType.CLIPBOARD,
        ScreenType.MAILER,
    )

    fun ScreenType.toScreen(): Screen = when (this) {
        ScreenType.CLIPBOARD -> Screen.ClipBoard
        ScreenType.MAILER -> Screen.Mailer
        else -> { Screen.ClipBoard }
    }



    LaunchedEffect(Unit){
        LogD("TAG", "MainScreen compose")
    }




    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {

            //title
            Row(
                modifier = Modifier
                    .windowInsetsPadding(WindowInsets.statusBars)
                    .height(70.dp)
                    .padding(horizontal = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(15.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        modifier = Modifier
                            .padding(horizontal = 15.dp, vertical = 5.dp),
                        text = "ApplyFlow",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }

                Spacer(Modifier.weight(1f))
            }

        },
        bottomBar = {
            NavigationBar(
                modifier = Modifier,
                containerColor = Color.White
            ) {
                screens.forEach { type ->

                    val screen = type.toScreen()
                    val isSelected = type == selectedScreenType

                    val scale by animateFloatAsState(
                        targetValue = if (isSelected) 1.1f else 1f,
                        animationSpec = tween(250),
                        label = ""
                    )

                    val color by animateColorAsState(
                        targetValue = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.tertiary,
                        label = ""
                    )

                    NavigationBarItem(
                        selected = isSelected,
                        onClick = { viewModel.selectScreen(type) },

                        icon = {
                            Icon(
                                painter = painterResource(screen.icon),
                                contentDescription = screen.title,
                                tint = color,
                                modifier = Modifier.scale(scale)
                            )
                        },

                        label = {
                            Text(
                                text = screen.title,
                                color = color,
                                modifier = Modifier.scale(scale)
                            )
                        },

                        alwaysShowLabel = true,
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = Color.Transparent,
                            selectedIconColor = color,
                            selectedTextColor = color,
                            unselectedIconColor = Color(0xFFCBCBCB),
                            unselectedTextColor = Color(0xFFCBCBCB),
                        )
                    )
                }
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {

                },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.White,
                shape = CircleShape
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }

    ) { paddingValues ->

        Box {
            when (selectedScreenType) {


                ScreenType.CLIPBOARD -> {
                    ClipBoardScreen(
                        paddingValues = paddingValues
                    )
                }


                ScreenType.MAILER -> {
                    MailerScreen(
                        paddingValues = paddingValues,
                    )
                }


                else -> {}
            }
        }


    }
}