package br.com.estrategiadomilenio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import java.util.Locale

private data class EventRule(val name: String, val points: Double)
private data class MatchEvent(val name: String, val points: Double, val minute: String)

private val rules = listOf(
    EventRule("Ação na Pequena Área", 0.75),
    EventRule("Chutes ao Gol", 0.50),
    EventRule("Cruzamentos", 0.25),
    EventRule("Escanteios", 0.25),
    EventRule("Faltas", -0.25),
    EventRule("Cartão Amarelo", -0.50),
    EventRule("Cartão Vermelho", -10.00)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { EstrategiaApp() }
    }
}

@Composable
private fun EstrategiaApp() {
    var elapsed by remember { mutableIntStateOf(0) }
    var running by remember { mutableStateOf(false) }
    var events by remember { mutableStateOf(listOf<MatchEvent>()) }
    val score = events.sumOf { it.points }

    LaunchedEffect(running, elapsed) {
        if (running && elapsed < 20 * 60) {
            delay(1_000)
            elapsed += 1
            if (elapsed >= 20 * 60) running = false
        }
    }

    val timeText = String.format(Locale.getDefault(), "%02d:%02d", elapsed / 60, elapsed % 60)
    val scoreText = String.format(Locale.getDefault(), "%.2f", score)

    MaterialTheme {
        Scaffold { padding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("ESTRATÉGIA DO MILÊNIO", style = MaterialTheme.typography.headlineSmall)
                Text("Análise estatística • primeiros 20 minutos", style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(18.dp))
                Text(timeText, style = MaterialTheme.typography.displayLarge)
                Text("Tempo de análise", style = MaterialTheme.typography.labelLarge)
                Spacer(Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = { running = !running }, enabled = elapsed < 20 * 60) {
                        Text(if (running) "Pausar" else "Iniciar")
                    }
                    OutlinedButton(onClick = { running = false; elapsed = 0; events = emptyList() }) {
                        Text("Reiniciar")
                    }
                }
                Spacer(Modifier.height(14.dp))
                Text("Pontuação acumulada: $scoreText", style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(10.dp))
                Text("Registrar evento", style = MaterialTheme.typography.titleMedium)
                LazyColumn(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    items(rules) { rule ->
                        OutlinedButton(
                            onClick = {
                                if (elapsed < 20 * 60) {
                                    events = events + MatchEvent(rule.name, rule.points, timeText)
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("${rule.name}  ${if (rule.points > 0) "+" else ""}${String.format(Locale.getDefault(), "%.2f", rule.points)}")
                        }
                    }
                    item {
                        Spacer(Modifier.height(8.dp))
                        Text("Eventos registrados", style = MaterialTheme.typography.titleMedium)
                    }
                    items(events.reversed()) { event ->
                        ListItem(
                            headlineContent = { Text(event.name) },
                            supportingContent = { Text("Tempo ${event.minute}") },
                            trailingContent = {
                                Text("${if (event.points > 0) "+" else ""}${String.format(Locale.getDefault(), "%.2f", event.points)}")
                            }
                        )
                    }
                }
                if (elapsed >= 20 * 60) {
                    Text("Análise de 20 minutos concluída.", style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}
