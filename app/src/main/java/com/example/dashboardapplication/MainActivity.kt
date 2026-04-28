package com.example.dashboardapplication

import android.R
import android.content.Context
import android.graphics.Color.blue
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.magnifier
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.AutofillType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.dashboardapplication.ui.theme.DashBoardApplicationTheme
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontFamily
import kotlinx.coroutines.delay
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.input.pointer.motionEventSpy

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DashBoardApplicationTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = "login"
                ) {
                    composable("login") {
                        LoginScreen(navController)
                    }
                    composable("register") {
                        RegisterScreen(navController)
                    }
                    composable("Dash"){
                        DashBoardScreen(navController)
                    }
                }
                }
            }
        }
    }


@Composable
fun LoginScreen(navController: NavHostController) {
    val context = LocalContext.current
    val sharedPref = context.getSharedPreferences("UserData", Context.MODE_PRIVATE)
    var username by remember { mutableStateOf<String>("") }
    var password by remember { mutableStateOf<String>("") }
    var error by remember { mutableStateOf<Boolean>(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Login", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = username,
            onValueChange = {
                username = it
            },
            label = { Text("Username") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
            },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation()
        )
        Spacer(modifier = Modifier.height(15.dp))
        Text(
            text = "Register",
            modifier = Modifier.clickable {
                navController.navigate("register")
            },
            color = Color.Blue
        )
        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            val storedUsername = sharedPref.getString("username", "")
            val storedPassword = sharedPref.getString("password", "")

            if (username == storedUsername&& password == storedPassword) {
                error = false
                navController.navigate("Dash")
                println("Login Successful") // later → navigate
            } else {
                error = true
            }
        }) {
            Text("Login")
        }

        Spacer(modifier = Modifier.height(10.dp))

        if (error) {
            Text("Invalid username or password", color = MaterialTheme.colorScheme.error)
        }
    }
}
@Composable
fun RegisterScreen(navController: NavController) {

    val context = LocalContext.current
    val sharedPref = context.getSharedPreferences("UserData", Context.MODE_PRIVATE)

    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(100.dp))
        Text("Register Screen")

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Username") }
        )

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") }
        )

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {

                val editor = sharedPref.edit()
                editor.putString("username", username)
                editor.putString("password", password)
                editor.apply()

                navController.navigate("login")

            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
        ) {
            Text("Create an account", color = Color.White)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            navController.popBackStack()
        }) {
            Text("Back to Login")
        }
    }
}
@Composable
fun DashBoardScreen(navController: NavController) {

    var speed by remember { mutableStateOf(48) }
    var fuel by remember { mutableStateOf(40f) }
    var battery by remember { mutableStateOf(10f) }
    var ishead by remember { mutableStateOf(false) }


    LaunchedEffect(Unit) {
        while (true) {
            speed = (0..120).random()

            if (fuel > 0) fuel -= 0.3f
            if (battery > 0) battery -= 0.1f

            kotlinx.coroutines.delay(1000)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(50.dp))


        Text(
            text = "Device",
            fontSize = 30.sp,
            fontStyle = FontStyle.Italic,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(20.dp))


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {


            Card(
                modifier = Modifier.size(160.dp),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(50.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("$speed", fontSize = 32.sp)
                    Text("km/h")
                }
            }


            Card(
                modifier = Modifier.size(160.dp),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.Center
                ) {

                    val fuelColor = when {
                        fuel > 50 -> Color.Green
                        fuel > 20 -> Color.Yellow
                        else -> Color.Red
                    }

                    Text("Fuel ${fuel.toInt()}%")

                    Spacer(modifier = Modifier.height(10.dp))

                    LinearProgressIndicator(
                        progress = fuel / 100f,
                        color = fuelColor,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp),
                        strokeCap = StrokeCap.Round
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {


            Card(
                modifier = Modifier.size(160.dp),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.Center
                ) {

                    val batteryColor = when {
                        battery > 50 -> Color.Green
                        battery > 20 -> Color.Yellow
                        else -> Color.Red
                    }

                    Text("Battery ${battery.toInt()}%")

                    Spacer(modifier = Modifier.height(10.dp))

                    LinearProgressIndicator(
                        progress = battery / 100f,
                        color = batteryColor,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp),
                        strokeCap = StrokeCap.Round
                    )
                }
            }

            Card(
                modifier = Modifier.size(160.dp),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(40.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text("Headlight")

                    Spacer(modifier = Modifier.height(10.dp))

                    Switch(
                        checked = ishead,
                        onCheckedChange = { ishead = it }
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    val bulbColor = if (ishead) Color.Yellow else Color.Gray

                    Icon(
                        imageVector = Icons.Default.Lightbulb,
                        contentDescription = "Headlight",
                        tint = bulbColor,
                        modifier = Modifier.size(40.dp)
                    )
                }
            }
        }
    }
}