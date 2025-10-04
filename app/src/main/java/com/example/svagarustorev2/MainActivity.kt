package com.example.svagarustorev2

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.svagarustorev2.ui.theme.SVAGARUSTOREV2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SVAGARUSTOREV2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        onOpenSecond = {
                            startActivity(Intent(this, SecondActivity::class.java))
                        },
                        onOpenThird = {
                            startActivity(Intent(this, ThirdActivity::class.java))
                        },
                        onOpenFourth = {
                            startActivity(Intent(this, FourthActivity::class.java))
                        },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(
    onOpenSecond: () -> Unit,
    onOpenThird: () -> Unit,
    onOpenFourth: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(onClick = onOpenSecond) { Text("Перейти на экран 2") }
            Button(onClick = onOpenThird) { Text("Перейти на экран 3") }
            Button(onClick = onOpenFourth) { Text("Перейти на экран 4") }
        }
    }
}
