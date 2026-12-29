package ec.epn.taller

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.navigation.compose.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(
                primary = Color(0xFF00695F), background = Color(0xFFFFFAF2),
                onBackground = Color(0xFF102F41)
            )) {
                Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    Saludo()
                }
            }
        }
    }
}

@Composable
private fun Saludo() {
    val nav = rememberNavController()
    var nombre by rememberSaveable { mutableStateOf("") }
    var saludo by rememberSaveable { mutableStateOf("") }
    val ancho = Modifier.fillMaxWidth()
    Column(Modifier.safeDrawingPadding().imePadding().verticalScroll(rememberScrollState())
        .padding(24.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
        Text("EPN    /    TALLER 01", color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
        Image(painterResource(R.drawable.andes), "Volcán de los Andes al amanecer",
            ancho.aspectRatio(340f / 160).clip(RoundedCornerShape(24.dp)))
        NavHost(nav, startDestination = "inicio") {
            composable("inicio") {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text("Josué Patiño", fontSize = 34.sp, fontWeight = FontWeight.Bold)
                    Text("Envía un saludo desde Quito.")
                    OutlinedTextField(nombre, { nombre = it.take(40); saludo = "" },
                        ancho, label = { Text("Nombre del destinatario") }, singleLine = true)
                    Button(onClick = { saludo = "¡Hola, ${nombre.trim()}! Un abrazo desde Quito." },
                        modifier = ancho.height(52.dp), enabled = nombre.isNotBlank()) {
                        Text("Crear saludo")
                    }
                    if (saludo.isNotEmpty()) Text(saludo, style = MaterialTheme.typography.titleLarge)
                    OutlinedButton(onClick = { nav.navigate("postal") }, modifier = ancho.height(52.dp)) {
                        Text("Ver postal")
                    }
                }
            }
            composable("postal") {
                Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                    Text("Quito, Ecuador", fontSize = 32.sp, fontWeight = FontWeight.Bold)
                    Text(saludo.ifEmpty { "¡Saludos desde los Andes!" }, fontSize = 22.sp)
                    Text("Con cariño,\nJosué Patiño")
                    Button(onClick = { nav.popBackStack() }, modifier = ancho) { Text("Volver") }
                }
            }
        }
    }
}
