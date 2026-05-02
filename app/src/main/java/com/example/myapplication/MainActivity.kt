package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material3.Scaffold
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication.ui.theme.MyApplicationTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    ThermostatScreen()
                }
            }
        }
    }

}

@Composable
fun ThermostatScreen(){
    //Estado de temperatura inicial
    var temperatura by remember { mutableStateOf(20) }

    Column( modifier =
    Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Text(text="Termostato Inteligente",
            style= MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier= Modifier.height(32.dp))

        TemperaturaDisplay(temp= temperatura)

        Spacer(modifier= Modifier.height(32.dp))

        ControlesTemperatura(
            Incrementar = {temperatura++},
            Disminuir =  {temperatura--}
        )


    }

}
@Composable
fun TemperaturaDisplay(temp: Int){
    val icon = if (temp>=25){
        Icons.Default.WbSunny
    }else{
        Icons.Default.AcUnit
    }

    val color= if (temp>=25){
        Color.Red
    }else{
        Color.Blue
    }
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(
            imageVector = icon,
            contentDescription = "Temperatura $temp",
            modifier = Modifier.size(120.dp),
            tint = color
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "$temp °C",
            style = MaterialTheme.typography.headlineMedium,
            color = color
        )
    }

}

@Composable
fun ControlesTemperatura(
    Incrementar: ()->Unit,
    Disminuir: ()->Unit
){
    Row{
        Button(onClick = Incrementar) {
            Text("Subir")
        }
        Button (onClick = Disminuir){
            Text("Bajar")
        }
    }
}