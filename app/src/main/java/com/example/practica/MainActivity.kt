package com.example.practica

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practica.ui.theme.PracticaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    formulario()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun formulario(){
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        item {


            // Imagen al inicio de la columna
            Image(
                painter = painterResource(id = R.drawable.star_on),
                contentDescription = "estrella",
                modifier = Modifier
                    .size(60.dp) // Ajusta el tamaño según necesites
                    //.align(Alignment.Start) // La alinea a la derecha
                    .wrapContentWidth(Alignment.Start) // La alinea a la derecha
                    .padding(bottom = 16.dp)
                    .background(Color.Black)
            )

            // Campos del formulario
            Text(text = "Nombre", fontSize = 30.sp)
            Text(text = "Apellido1", fontSize = 20.sp, color = Color.Blue)
            Text(text = "Apellido2", fontSize = 20.sp)
            Text(text = "DNI", fontSize = 20.sp, color = Color.Blue)
            Text(text = "Dirección", fontSize = 20.sp)
            Text(text = "Localidad", fontSize = 20.sp, color = Color.Blue)
            Text(text = "Provincia", fontSize = 20.sp)
            Text(text = "Codigo Postal", fontSize = 20.sp, color = Color.Blue)
            Text(text = "Telefono", fontSize = 20.sp)

            Spacer(modifier = Modifier.height(16.dp))

            // Row con información horizontal
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "Edad: 25", fontSize = 18.sp)
                Text(text = "Ciudad: Madrid", fontSize = 18.sp, color = Color.Green)
                Text(text = "Curso: 2º", fontSize = 18.sp)
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                var counter by rememberSaveable {

                    mutableIntStateOf(0)

                }

                Image( painter = painterResource(
                    id = R.drawable.star_on),
                    contentDescription = "estrella",
                    modifier = Modifier.clickable{counter++}.padding(top = 20.dp, start = 50.dp)

                )

                Text(text = counter.toString(), color = Color.Blue, modifier = Modifier.padding(top = 20.dp))

            }





        }
    }
}

