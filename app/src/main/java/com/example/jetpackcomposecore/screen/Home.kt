package com.example.jetpackcomposecore

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun Home(navController: NavController, modifier: Modifier = Modifier){
        Column(horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(32.dp)
                .fillMaxSize()
                .background(Color.White)
        ){
        Image(painter = painterResource(id = R.drawable.learning),
            contentDescription = "Welcome Image",
            modifier = Modifier.fillMaxWidth().height(300.dp)
        )


        Text("Welcome",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0D47A1)
        )
            Spacer(modifier = Modifier.height(5.dp))
            Text("To My Learning Journey",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0D47A1)
            )

        Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "Currently learning Android, and I’m practicing everything I know so far in this project. Corrections are welcome!",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF003366),
                lineHeight = 24.sp,
                modifier = Modifier
                    .padding(horizontal = 24.dp, vertical = 16.dp)
                    .fillMaxWidth(),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(onClick = {navController.navigate("login")}, modifier = Modifier.size(width = 200.dp, height = 50.dp),
           ){
            Text("Login", fontSize = 20.sp)
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedButton(onClick = {navController.navigate("signup")}, modifier = Modifier.size(width = 200.dp, height = 50.dp),
        ){
            Text("Sign Up", fontSize = 20.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomePreview() {
    val navController = rememberNavController()
    Home(navController = navController)
}