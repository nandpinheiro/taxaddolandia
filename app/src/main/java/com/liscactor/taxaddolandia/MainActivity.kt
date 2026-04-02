package com.liscactor.taxaddolandia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.liscactor.taxaddolandia.ui.theme.TaxaddolandiaTheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            TaxaddolandiaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LiveCounterScreen()
                }
            }
        }
    }
}

@Composable
fun LiveCounterScreen() {
    var totalImposto by remember { mutableStateOf(2_847_392_847_291L) } // Valor inicial fictício

    LaunchedEffect(Unit) {
        while (true) {
            // Simula o aumento real do impostômetro (cerca de R$ 20k ~ 50k por segundo)
            totalImposto += (20_000L..55_000L).random()
            delay(800) // Atualiza a cada 800ms
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "IMPOSTÔMETRO",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Brasil em tempo real",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
        )

        Spacer(modifier = Modifier.height(48.dp))

        // Contador principal
        Text(
            text = "R$ ${formatValor(totalImposto)}",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "arrecadados hoje",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(80.dp))

        Text(
            text = "Atualizando em tempo real...",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )
    }
}

fun formatValor(valor: Long): String {
    return valor.toString().reversed().chunked(3).joinToString(".").reversed()
}
