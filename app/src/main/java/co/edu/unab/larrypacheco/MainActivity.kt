package co.edu.unab.larrypacheco

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.edu.unab.larrypacheco.ui.theme.BasicoAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

        }
    }
}



@Preview(showBackground = true, showSystemUi = true)
@Composable()
fun ViewActivity1() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.check),
            contentDescription = "Icono de check"
        )
        Text(
            text = "All tasks completed",
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 24.dp, bottom = 8.dp)
        )
        Text(
            text = "Nice work!",
            fontSize = 16.sp
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable()
fun ViewActivity3() {
    Column(
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = "Encabezado",
            fontSize = 24.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .background(androidx.compose.ui.graphics.Color.Blue)
                .padding(all = 15.dp)
        )
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier
                .background(androidx.compose.ui.graphics.Color.Green)
                .padding(all = 15.dp)
                .fillMaxWidth()
        ) {
            Text(
                text = "Item 1",
                modifier = Modifier
                    .background(androidx.compose.ui.graphics.Color.Yellow)
                    .padding(all = 15.dp)


            )
            Text(
                text = "Item 2",
                modifier = Modifier
                    .background(androidx.compose.ui.graphics.Color.Cyan)
                    .padding(all = 15.dp)
            )
            Text(
                text = "Item 3",
                modifier = Modifier
                    .background(androidx.compose.ui.graphics.Color.Cyan)
                    .padding(all = 15.dp)
            )
        }
        Text(
            text = "Pie de página",
            fontSize = 24.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .background(androidx.compose.ui.graphics.Color.Red)
                .padding(20.dp)
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable()
fun ActivityJuanPerez() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.ironman),
            contentDescription = "Juan Perez",
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .width(200.dp)
                .height(200.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )

        Text(
            text = "Juan Perez",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )
        Text(
            text = "Desarrollador Android apasionado por la tecnología y el diseño",
            fontSize = 18.sp,
            textAlign = TextAlign.Center
        )
        Spacer(
            modifier = Modifier.height(20.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Column() {
                Text(
                    text = "150",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
                Text(
                    text = "Posts",
                    color = androidx.compose.ui.graphics.Color.Gray,
                    fontSize = 14.sp
                )
            }
            Column() {
                Text(
                    text = "2.3K",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
                Text(
                    text = "Seguidores",
                    color = androidx.compose.ui.graphics.Color.Gray,
                    fontSize = 14.sp
                )
            }
            Column() {
                Text(
                    text = "980",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
                Text(
                    text = "Likes",
                    color = androidx.compose.ui.graphics.Color.Gray,
                    fontSize = 14.sp
                )
            }
        }
        Spacer(
            modifier = Modifier.height(20.dp)
        )
        Row() {
            Button(
                onClick = { /* Acción seguir */ },
                modifier = Modifier.weight(1f)
            ) {
                Text(text = "Seguir")
            }

            FilledTonalButton (
                onClick = { /* Acción mensaje */ },
                modifier = Modifier.weight(1f)
            ) {
                Text(text = "Mensaje")
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Intereses",
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Ciclismo",
                modifier = Modifier
                    .background(
                        color = androidx.compose.ui.graphics.Color.LightGray,
                        shape = RoundedCornerShape(50) // Forma de píldora
                    )
                    .padding(16.dp)
            )
            Text(
                text = "Programación",
                modifier = Modifier
                    .background(
                        color = androidx.compose.ui.graphics.Color.LightGray,
                        shape = RoundedCornerShape(50) // Forma de píldora
                    )
                    .padding(16.dp)
            )
            Text(
                text = "UI/UX",
                modifier = Modifier
                    .background(
                        color = androidx.compose.ui.graphics.Color.LightGray,
                        shape = RoundedCornerShape(50) // Forma de píldora
                    )
                    .padding(16.dp)
            )

        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Música",
                modifier = Modifier
                    .background(
                        color = androidx.compose.ui.graphics.Color.LightGray,
                        shape = RoundedCornerShape(50) // Forma de píldora
                    )
                    .padding(16.dp)
            )
            Text(
                text = "Viajes",
                modifier = Modifier
                    .background(
                        color = androidx.compose.ui.graphics.Color.LightGray,
                        shape = RoundedCornerShape(50) // Forma de píldora
                    )
                    .padding(16.dp)
            )
            Text(
                text = "Gaming",
                modifier = Modifier
                    .background(
                        color = androidx.compose.ui.graphics.Color.LightGray,
                        shape = RoundedCornerShape(50) // Forma de píldora
                    )
                    .padding(16.dp)
            )

        }
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Proyectos recientes",
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
            )
        }


        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(androidx.compose.ui.graphics.Color.Gray)
        ) {
            Image(
                painter = painterResource(id = R.drawable.ciclismo),
                contentDescription = "Ciclismo",
                modifier = Modifier
                    .width(120.dp)
                    .fillMaxHeight()
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(12.dp)
            ) {
                Text(
                    text = "App de Ciclismo",
                    fontWeight = FontWeight.Bold,
                    fontSize = 23.sp
                )
                Text(
                    text = "Aplicación para rastrear rutas de ciclismo con mapas y estadísticas.",
                    fontSize = 14.sp,
                    modifier = Modifier.padding(8.dp)
                )
                Button(
                    onClick = { /* Acción ver más */ },
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text(text = "Ver más")
                }
            }
        }




    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable()
fun ActivityQuadrant() {
    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            Column(
                modifier = Modifier
                    .background(color = androidx.compose.ui.graphics.Color(0xFFD0BCFF))
                    .weight(1f)             // Distribuye el espacio proporcional dentro de una Row. 50% cada columna
                    .padding(16.dp)
                    .fillMaxHeight(),       // Estira el elemento verticalmente 100% en el contenedor
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "Text Composable 1",
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .padding(16.dp)
                )
                Text(text = "Displays text and follows the recommended Material Design guidelines")
            }
            Column(
                modifier = Modifier
                    .background(color = androidx.compose.ui.graphics.Color(0xFFEADDFF))
                    .weight(1f)
                    .padding(16.dp)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,

                ) {
                Text(
                    text = "Text Composable 2",
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .padding(16.dp)
                )
                Text(text = "Displays text and follows the recommended Material Design guidelines")
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            Column(
                modifier = Modifier
                    .background(color = androidx.compose.ui.graphics.Color(0xFFEADDFF))
                    .weight(1f)
                    .padding(16.dp)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "Text Composable 1",
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .padding(16.dp)
                )
                Text(text = "Displays text and follows the recommended Material Design guidelines")
            }
            Column(
                modifier = Modifier
                    .background(color = androidx.compose.ui.graphics.Color(0xFFD0BCFF))
                    .weight(1f)
                    .padding(16.dp)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,

                ) {
                Text(
                    text = "Text Composable 2",
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .padding(16.dp)
                )
                Text(text = "Displays text and follows the recommended Material Design guidelines")
            }
        }

    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable()
fun ViewCellphone() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.iphone),
            contentDescription = "Iphone",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .height(600.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Nombre del Producto",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = androidx.compose.ui.graphics.Color.DarkGray
        )
        Text(
            text = "Categoría del Producto",
            fontSize = 16.sp,
            color = androidx.compose.ui.graphics.Color.Gray
        )
        Text(
            text = "$99.99",
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            color = androidx.compose.ui.graphics.Color(Color.RED)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Image(
                painter = painterResource(id = R.drawable.pencil),
                contentDescription = "Editar",
                modifier = Modifier
                    .size(32.dp)
            )
            Image(
                painter = painterResource(id = R.drawable.trash),
                contentDescription = "Eliminar",
                modifier = Modifier
                    .size(32.dp)
            )
        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable()
fun ViewUNAB() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.unab),
            contentDescription = "Logo Universidad UNAB",
            modifier = Modifier.size(160.dp)
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "Iniciar Sesión",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = androidx.compose.ui.graphics.Color(0xFFFF9800)
        )
        Spacer(modifier = Modifier.height(24.dp))
        OutlinedTextField(
            value = "Correo",
            onValueChange = {  },
            placeholder = { Text("Correo Electrónico") },
            shape = RoundedCornerShape(12.dp),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(24.dp))
        OutlinedTextField(
            value = "Contraseña",
            onValueChange = {  },
            placeholder = { Text("Contraseña") },
            shape = RoundedCornerShape(12.dp),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { /* Acción iniciar sesión */ },
            colors = ButtonDefaults.buttonColors(containerColor = androidx.compose.ui.graphics.Color(0xFFFF9800)),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text(
                text = "Iniciar Sesión",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = androidx.compose.ui.graphics.Color.White
            )
        }

        Spacer(modifier = Modifier.height(16.dp))


        Text(
            text = "¿No tienes una cuenta? Regístrate",
            color = androidx.compose.ui.graphics.Color(0xFFFF9800),
            fontWeight = FontWeight.Medium
        )

    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable()
fun ViewComputer() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = androidx.compose.ui.graphics.Color.White),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.computer),
                    contentDescription = "Computador",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Nombre del Producto",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = androidx.compose.ui.graphics.Color(0xFF212121)
                )

                Text(
                    text = "$99.99",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = androidx.compose.ui.graphics.Color(0xFF00E600)
                )

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 12.dp),
                    color = androidx.compose.ui.graphics.Color.LightGray
                )

                Text(
                    text = "Descripción del producto con detalles importantes, características y beneficios.",
                    fontSize = 14.sp,
                    color = androidx.compose.ui.graphics.Color.DarkGray
                )
                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = { },
                        colors = ButtonDefaults.buttonColors(containerColor = androidx.compose.ui.graphics.Color(0xFF6750A4)),
                        modifier = Modifier.weight(1f)
                    ) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Editar", color = androidx.compose.ui.graphics.Color.White)
                    }

                    Button(
                        onClick = { /* Acción eliminar */ },
                        colors = ButtonDefaults.buttonColors(containerColor = androidx.compose.ui.graphics.Color.Red),
                        modifier = Modifier.weight(1f)
                    ) {

                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "Eliminar", color = androidx.compose.ui.graphics.Color.White)
                    }
                }
            }
        }
    }
}



@Preview(showBackground = true, showSystemUi = true)
@Composable()
fun ViewFormUNAB() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.unab),
            contentDescription = "UNAB",
            modifier = Modifier.size(140.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Registro de Usuario",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = androidx.compose.ui.graphics.Color(0xFFFF9800)
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = "",
            onValueChange = {  },
            placeholder = { Text("Nombre") },
            shape = RoundedCornerShape(12.dp),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(14.dp))

        OutlinedTextField(
            value = "",
            onValueChange = { },
            placeholder = { Text("Correo Electrónico") },
            shape = RoundedCornerShape(12.dp),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(14.dp))

        OutlinedTextField(
            value = "Contraseña",
            onValueChange = {  },
            placeholder = { Text("Contraseña") },
            shape = RoundedCornerShape(12.dp),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(14.dp))

        OutlinedTextField(
            value = "",
            onValueChange = {  },
            placeholder = { Text("Confirmar Contraseña") },
            shape = RoundedCornerShape(12.dp),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(containerColor = androidx.compose.ui.graphics.Color(0xFFFF9800)),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text(
                text = "Registrarse",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = androidx.compose.ui.graphics.Color.White
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable()
fun MainScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(androidx.compose.ui.graphics.Color.Gray)
    ) {
        Text(
            text = "Mi nombre es Larry Pacheco",
            fontSize = 24.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 5.dp)
                .border(width = 5.dp, color = androidx.compose.ui.graphics.Color.Red)
                .background(androidx.compose.ui.graphics.Color.Green)
        )
        Text(
            text = "Mi nombre es Larry Pacheco",
            fontSize = 24.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 5.dp)
                .border(width = 5.dp, color = androidx.compose.ui.graphics.Color.Blue)
                .background(androidx.compose.ui.graphics.Color.Red)
        )
        Row(
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Text(
                text = "Inicio",
                fontSize = 24.sp,
                modifier = Modifier
                    .padding(all = 5.dp)
                    .border(width = 5.dp, color = androidx.compose.ui.graphics.Color.Red)
                    .background(androidx.compose.ui.graphics.Color.Blue)
            )
            Text(
                text = "UNAB",
                fontSize = 24.sp,
                modifier = Modifier
                    .padding(all = 5.dp)
                    .border(width = 5.dp, color = androidx.compose.ui.graphics.Color.Green)
                    .background(androidx.compose.ui.graphics.Color.Blue)
            )
        }
        Spacer(
            modifier = Modifier.height(15.dp)
        )
        Image(
            painter = painterResource(R.drawable.logo),
            contentDescription = "Logo Android",
            modifier = Modifier
                .width(200.dp)
                .height(200.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
        TextField(
            value = "",
            label = { Text(text = "Nombre de usuario") },
            onValueChange = {}
        )
        Row() {
            Button(onClick = {}) {
                Text("Guardar")
            }
            FilledTonalButton(onClick = {}) {
                Text("Calcelar")
            }
        }
    }

}