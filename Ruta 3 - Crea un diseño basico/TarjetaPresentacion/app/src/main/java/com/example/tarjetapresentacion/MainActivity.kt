package com.example.tarjetapresentacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tarjetapresentacion.ui.theme.TarjetaPresentacionTheme
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Email
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TarjetaPresentacionTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TarjetaPresentacion(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun TarjetaPresentacion(modifier: Modifier = Modifier) {
    val colorNaranjaSuave = Color(0xFFFFE0B2)
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colorNaranjaSuave),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        InformacionPersonal(
            nombre = "Piero Josue Llamocca Milla",
            cargo = stringResource(R.string.cargo)
        )
        InformacionContacto(
            numero = "+51 954 737 537",
            email = "piero.llamocca@gmail.com"
        )
    }
}

@Composable
fun InformacionPersonal(nombre: String,cargo: String, modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.logo)
    Column (
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ){
        Image(
            painter = image,
            contentDescription = "logo de Piero",
            modifier = Modifier
                .size(200.dp)
                .padding(8.dp)
        )
        Text(
            text = nombre,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
        )
        Text(
            text = cargo,
            fontSize = 18.sp
        )
    }
}

@Composable
fun InformacionContacto(numero: String, email: String, modifier: Modifier= Modifier){
    Column (modifier = modifier) {
        Row(modifier = Modifier.padding(8.dp)) {
            Icon(Icons.Rounded.Call, contentDescription = "Teléfono", modifier = Modifier.padding(end = 8.dp))
            Text(text = numero)
        }
        Row(modifier = Modifier.padding(8.dp)) {
            Icon(Icons.Rounded.Email, contentDescription = "Email", modifier = Modifier.padding(end = 8.dp))
            Text(text = email)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TarjetaPresentacionTheme {
        TarjetaPresentacion()
    }
}