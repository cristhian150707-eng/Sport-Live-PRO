package com.sportlivepro

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.camera.core.Preview
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import java.util.concurrent.Executor

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SportLiveApp() }
    }
}

@Composable
private fun SportLiveApp() {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    var hasPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
        )
    }
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { result -> hasPermission = result.values.all { it } }

    var localName by remember { mutableStateOf("LOCAL") }
    var awayName by remember { mutableStateOf("VISITANTE") }
    var homeScore by remember { mutableIntStateOf(0) }
    var awayScore by remember { mutableIntStateOf(0) }
    var period by remember { mutableStateOf("1T") }
    var seconds by remember { mutableIntStateOf(0) }
    var running by remember { mutableStateOf(false) }
    var qualityLabel by remember { mutableStateOf("720p") }
    var frontCamera by remember { mutableStateOf(false) }
    var showGraphics by remember { mutableStateOf(true) }

    LaunchedEffect(running) {
        while (running) {
            kotlinx.coroutines.delay(1000)
            seconds++
        }
    }
    val timeText = "%02d:%02d".format(seconds / 60, seconds % 60)

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Color(0xFF39D98A),
            secondary = Color(0xFF42A5F5),
            background = Color(0xFF090D13),
            surface = Color(0xFF151C26)
        )
    ) {
        Surface(Modifier.fillMaxSize(), color = Color(0xFF090D13)) {
            if (!hasPermission) {
                Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                    Text("Sport Live Pro necesita acceso a cámara y micrófono.", color = Color.White)
                    Spacer(Modifier.height(12.dp))
                    Button(onClick = { permissionLauncher.launch(arrayOf(Manifest.permission.CAMERA)) }) {
                        Text("Conceder permisos")
                    }
                }
            } else {
                Row(Modifier.fillMaxSize().padding(10.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Column(Modifier.weight(1.65f).fillMaxHeight()) {
                        Box(Modifier.weight(1f).fillMaxWidth()) {
                            CameraPreview(frontCamera = frontCamera)
                            if (showGraphics) {
                                MatchGraphics(
                                    localName, awayName, homeScore, awayScore, period, timeText,
                                    Modifier.align(Alignment.TopCenter).padding(12.dp)
                                )
                            }
                            Text(
                                "● VISTA PREVIA",
                                color = Color.White,
                                modifier = Modifier.align(Alignment.BottomStart).padding(12.dp)
                                    .background(Color.Black.copy(alpha = .65f), RoundedCornerShape(6.dp)).padding(8.dp)
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(onClick = { frontCamera = !frontCamera }) { Text("Cambiar cámara") }
                            OutlinedButton(onClick = { qualityLabel = if (qualityLabel == "720p") "1080p" else "720p" }) { Text(qualityLabel) }
                            OutlinedButton(onClick = { showGraphics = !showGraphics }) { Text(if (showGraphics) "Ocultar gráficos" else "Mostrar gráficos") }
                            Button(onClick = {
                                Toast.makeText(context, "Vista previa lista. La emisión externa requiere integrar y validar los conectores de destino.", Toast.LENGTH_LONG).show()
                            }) { Text("Preparar en vivo") }
                        }
                    }
                    Column(
                        Modifier.weight(1f).fillMaxHeight()
                            .background(Color(0xFF151C26), RoundedCornerShape(14.dp)).padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("CONTROL DEL PARTIDO", color = Color(0xFF39D98A), fontSize = 16.sp)
                        Text("Perfil objetivo: $qualityLabel", color = Color.LightGray, fontSize = 12.sp)
                        OutlinedTextField(localName, { localName = it }, label = { Text("Equipo local") }, singleLine = true)
                        OutlinedTextField(awayName, { awayName = it }, label = { Text("Equipo visitante") }, singleLine = true)
                        ScoreControl("LOCAL", homeScore, { if (homeScore > 0) homeScore-- }, { homeScore++ })
                        ScoreControl("VISITANTE", awayScore, { if (awayScore > 0) awayScore-- }, { awayScore++ })
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(timeText, color = Color.White, fontSize = 28.sp)
                            Button(onClick = { running = !running }) { Text(if (running) "Pausar" else "Iniciar") }
                            OutlinedButton(onClick = { running = false; seconds = 0 }) { Text("Reset") }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf("1T", "DESC", "2T", "FINAL").forEach { p ->
                                FilterChip(selected = period == p, onClick = { period = p }, label = { Text(p) })
                            }
                        }
                        Spacer(Modifier.weight(1f))
                        Text("MODO PRODUCCIÓN EN VIVO", color = Color(0xFF39D98A))
                        Text("Vista previa y capa gráfica local activos.", color = Color.LightGray, fontSize = 12.sp)
                        Text("Composición dentro de la señal codificada: pendiente.", color = Color(0xFFFFC857), fontSize = 12.sp)
                        Text("Grabación local: desactivada", color = Color.LightGray, fontSize = 12.sp)
                        Text("Conectores de emisión externa: fase posterior", color = Color(0xFFFFC857), fontSize = 12.sp)
                        Text("Control remoto desde segundo celular: fase posterior", color = Color.LightGray, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun CameraPreview(frontCamera: Boolean) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    key(frontCamera) {
        AndroidView(
            modifier = Modifier.fillMaxSize().background(Color.Black),
            factory = { ctx ->
                val previewView = PreviewView(ctx).apply { scaleType = PreviewView.ScaleType.FILL_CENTER }
                val providerFuture = ProcessCameraProvider.getInstance(ctx)
                providerFuture.addListener({
                    val provider = providerFuture.get()
                    val preview = Preview.Builder().build().also { it.surfaceProvider = previewView.surfaceProvider }
                    val selector = if (frontCamera) CameraSelector.DEFAULT_FRONT_CAMERA else CameraSelector.DEFAULT_BACK_CAMERA
                    try {
                        provider.unbindAll()
                        provider.bindToLifecycle(lifecycleOwner, selector, preview)
                    } catch (e: Exception) {
                        android.util.Log.e("SportLivePro", "Camera binding failed", e)
                    }
                }, ContextCompat.getMainExecutor(ctx))
                previewView
            }
        )
    }
}

@Composable
private fun ScoreControl(label: String, score: Int, minus: () -> Unit, plus: () -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
        Text("$label  $score", color = Color.White)
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            OutlinedButton(onClick = minus, contentPadding = PaddingValues(horizontal = 12.dp, vertical = 2.dp)) { Text("−") }
            Button(onClick = plus, contentPadding = PaddingValues(horizontal = 12.dp, vertical = 2.dp)) { Text("+") }
        }
    }
}
