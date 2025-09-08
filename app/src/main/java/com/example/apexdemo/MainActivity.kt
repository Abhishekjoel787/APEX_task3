package com.example.apexdemo   // 👈 always the first line

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp   // 👈 this is the correct place
import androidx.navigation.compose.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApp()
        }
    }
}

@Composable
fun MyApp() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") { SplashScreen { navController.navigate("login") } }
        composable("login") { LoginScreen { navController.navigate("home") } }
        composable("home") { HomeScreen() }
    }
}

@Composable
fun SplashScreen(onGetStartedClick: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = "MyApp", style = MaterialTheme.typography.headlineLarge)
            Spacer(modifier = Modifier.height(20.dp))
            Button(onClick = onGetStartedClick) {
                Text("Get Started")
            }
        }
    }
}

@Composable
fun LoginScreen(onLoginClick: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = onLoginClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Login")
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text("Don’t have an account? Sign Up")
    }
}

@Composable
fun HomeScreen() {
    val helper = FirebaseHelper()
    var output by remember { mutableStateOf("Output will appear here") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Welcome to MyApp!", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(20.dp))

        // Old buttons
        Button(onClick = { }) { Text("Profile") }
        Spacer(modifier = Modifier.height(12.dp))
        Button(onClick = { }) { Text("Settings") }
        Spacer(modifier = Modifier.height(20.dp))

        // 🔹 New Firebase button
        Button(onClick = {
            helper.writeMessage("Hello Firebase from Task 3 🚀")
            output = "Message sent to Firebase!"
        }) {
            Text("Save to Firebase")
        }
        Spacer(modifier = Modifier.height(12.dp))

        // 🔹 New Retrofit button
        Button(onClick = {
            RetrofitClient.instance.getPosts().enqueue(object : retrofit2.Callback<List<Post>> {
                override fun onResponse(
                    call: retrofit2.Call<List<Post>>,
                    response: retrofit2.Response<List<Post>>
                ) {
                    if (response.isSuccessful && response.body() != null) {
                        output = response.body()!![0].title
                    } else {
                        output = "Error: Empty response"
                    }
                }

                override fun onFailure(call: retrofit2.Call<List<Post>>, t: Throwable) {
                    output = "Failed: ${t.message}"
                }
            })
        }) {
            Text("Fetch API Data")
        }

        Spacer(modifier = Modifier.height(20.dp))
        Text(text = output, style = MaterialTheme.typography.bodyLarge)
    }
}
