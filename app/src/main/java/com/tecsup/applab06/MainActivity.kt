package com.tecsup.applab06

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.tecsup.applab06.ui.theme.AppLab06Theme
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AppLab06Theme {
                NavigationApp()
            }
        }
    }
}

@Composable
fun NavigationApp() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        composable("home") {
            CustomScaffold(navController)
        }

        composable("profile") {
            ProfileScreen()
        }
        composable("courses") {
            CoursesScreen()
        }

        composable("notifications") {
            NotificationsScreen()
        }

        composable("settings") {
            SettingsScreen()
        }
    }
}

@Composable
fun CustomScaffold(
    navController: NavController
) {

    var contador by remember {
        mutableStateOf(0)
    }

    Scaffold(

        topBar = {
            CustomTopBar(navController)
        },

        bottomBar = {
            CustomBottomBar(navController)
        },

        floatingActionButton = {
            CustomFAB {
                contador++
            }
        }

    ) { padding ->

        CustomContent(
            padding = padding,
            contador = contador
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTopBar(
    navController: NavController
) {

    TopAppBar(

        navigationIcon = {
            IconButton(onClick = { }) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Menu"
                )
            }
        },

        title = {
            Text("Laboratorio 06")
        },

        actions = {

            IconButton(
                onClick = {
                    navController.navigate("profile")
                }
            ) {
                Icon(
                    imageVector = Icons.Outlined.AccountCircle,
                    contentDescription = "Perfil"
                )
            }
        }
    )
}

@Composable
fun CustomBottomBar(
    navController: NavController
) {

    BottomAppBar {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            IconButton(
                onClick = {
                    navController.navigate("home")
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = "Inicio"
                )
            }

            IconButton(
                onClick = {
                    navController.navigate("courses")
                }
            ) {
                Icon(
                    imageVector = Icons.Default.School,
                    contentDescription = "Cursos"
                )
            }

            IconButton(
                onClick = {
                    navController.navigate("notifications")
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = "Notificaciones"
                )
            }

            IconButton(
                onClick = {
                    navController.navigate("settings")
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = "Configuración"
                )
            }
        }
    }
}


@Composable
fun CustomFAB(
    onFabClick: () -> Unit
) {

    FloatingActionButton(
        onClick = onFabClick
    ) {
        Text(
            text = "+",
            fontSize = 24.sp
        )
    }
}
@Composable
fun CustomContent(
    padding: PaddingValues,
    contador: Int
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Contenido Principal"
        )

        Text(
            text = "Botón presionado $contador veces"
        )
    }
}

@Composable
fun ProfileScreen() {

    Column(
        modifier = Modifier.fillMaxSize(),

        horizontalAlignment = Alignment.CenterHorizontally,

        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Perfil de Usuario"
        )

        Text(
            text = "Lino Avega Joachin"
        )

        Text(
            text = "Alumno Tecsup"
        )
    }
}



@Composable
fun HomeScreen() {
    ScreenTemplate("Inicio")
}

@Composable
fun CoursesScreen() {
    ScreenTemplate("Cursos")
}

@Composable
fun NotificationsScreen() {
    ScreenTemplate("Notificaciones")
}

@Composable
fun SettingsScreen() {
    ScreenTemplate("Configuración")
}


@Composable
fun ScreenTemplate(title: String) {

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = title)
    }
}