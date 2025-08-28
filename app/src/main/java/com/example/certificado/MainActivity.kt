package com.example.certificado

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.certificado.ui.theme.CertificadoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CertificadoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Certificate(
                        name = "Daniela Leon Alonso",
                        course = "Kotlin course",
                        hours = 40,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Certificate(
    name: String,
    course: String,
    modifier: Modifier = Modifier,
    hours: Int)
{
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all=16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ){
            //Escudos//
            Row (
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically,
            ){
                Image(
                    painter = painterResource(id = R.drawable.kotlin_letras),
                    contentDescription = "Escudo parte izquierda",
                    modifier = Modifier.size(width = 50.dp, height = 50.dp)
                )
                Text(
                    text = "Kotlin",
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center
                )
                Image(
                    painter = painterResource(id = R.drawable.kotlin_certificate),
                    contentDescription = "Escudo parte derecha",
                    modifier = Modifier.size(width = 50.dp, height = 50.dp)
                )

            }

            Spacer(modifier = Modifier.height(height=24.dp))

            //Presentacion//
            Text(
                text = "This certificate is presented to: ",
                fontSize = 16.sp,
                textAlign = TextAlign.Center

            )
            Spacer(modifier = Modifier.height(height = 16.dp))

            //Nombre, logo de fondo//
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxWidth()
            ){
                Image(
                    painter = painterResource(id = R.drawable._20_5202690_kotlin_android_tutorial_graphic_design_hd_png_download),
                    contentDescription = "Fondo",
                    modifier = Modifier.size(width = 300.dp, height = 100.dp),
                    alpha=0.5f
                )
                Text(
                    text = name,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
            Spacer(modifier = Modifier.height(height = 16.dp))

            //Horas//
            Text(
                text = "has successfully completed a $hours hours course on",
                fontSize = 16.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(height = 8.dp))

            //Curso//
            Text(
                text = course,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(height = 40.dp))

            //Firmas del certificado//
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ){
                Column(horizontalAlignment = Alignment.CenterHorizontally){
                    Image(
                        painter = painterResource(id = R.drawable.camille_ross),
                        contentDescription = "Firma camille",
                        modifier = Modifier.size(width = 100.dp, height = 70.dp)
                    )
                    Text(
                        text = "Camille Ross\nCoordinator",
                        fontSize = 12.sp,
                        textAlign = TextAlign.Center
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally){
                    Image(
                        painter = painterResource(id = R.drawable.juliette_jones),
                        contentDescription = "Juliette Jones",
                        modifier = Modifier.size(width = 100.dp, height = 70.dp)
                    )
                    Text(
                        text = "Juliette Jones\nEngineer Programmer",
                        fontSize = 12.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CertificatePreview() {
    CertificadoTheme {
        Certificate(
            name = "Daniela Leon Alonso",
            course = "Kotlin course",
            hours = 40
        )
    }
}