package com.testapp.myapplicationerer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import com.testapp.myapplicationerer.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {

    private val viewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    val navController = rememberNavController()

                    NavGraph(
                        navController = navController,
                        startDestination = Screen.Login.route,
                        loginViewModel = viewModel
                    )

                }
            }
        }
    }
}

@Composable
fun LoginScreen(modifier: Modifier = Modifier,
                viewModel: LoginViewModel,
                onLoginSuccess: () -> Unit
) {

    var username by remember { mutableStateOf("") } //
    var password by remember { mutableStateOf("") } //

    Box(
        modifier = modifier
        .fillMaxSize()
    ) {

        Column(
            modifier = modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            TextField(
                value = username,
                onValueChange = { newText ->
                    username = newText
                },
                modifier = Modifier
                    .padding(24.dp),
                label = { Text("Username") }
            )

            TextField(
                value = password,
                onValueChange = { newText ->
                    password = newText
                },
                modifier = Modifier
                    .padding(44.dp),
                label = { Text("Password") }
            )
            Button(
                onClick = {
                    if (viewModel.login(username, password) == true) {
                        onLoginSuccess()
                    } else {
                        // display error
                    }
                },
            ) {
                Text("Login")
            }
        }
    }
}