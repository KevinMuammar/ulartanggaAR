package com.example.ulartanggaar.ui.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CenterFocusStrong
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.setValue
import android.os.Handler
import android.os.Looper
import com.example.ulartanggaar.audio.InstrumentSoundPlayer
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ulartanggaar.ar.AugmentedImageDatabaseFactory
import com.example.ulartanggaar.data.model.MusicInstrument
import com.example.ulartanggaar.data.model.QuizQuestion
import com.example.ulartanggaar.ui.viewmodel.ArScannerUiState
import com.example.ulartanggaar.ui.viewmodel.ArScannerViewModel
import com.google.ar.core.AugmentedImage
import com.google.ar.core.Anchor
import com.google.ar.core.Config
import com.google.ar.core.Session
import com.google.ar.core.TrackingState
import io.github.sceneview.ar.ARSceneView
import io.github.sceneview.ar.arcore.getUpdatedAugmentedImages
import io.github.sceneview.math.Position
import io.github.sceneview.rememberEngine
import io.github.sceneview.rememberEnvironment
import io.github.sceneview.rememberEnvironmentLoader
import io.github.sceneview.rememberModelInstance
import io.github.sceneview.rememberModelLoader

@Composable
fun ArScannerScreen(
    onBack: () -> Unit,
    viewModel: ArScannerViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var isQuizVisible by remember { mutableStateOf(false) }
    var rescanKey by remember { mutableIntStateOf(0) }
    val context = LocalContext.current
    val soundPlayer = remember { InstrumentSoundPlayer(context) }
    
    val statusBarPadding = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()
    val navBarPadding = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

    DisposableEffect(Unit) { onDispose { soundPlayer.release() } }

    Box(modifier = Modifier.fillMaxSize()) {
        ArCameraContent(
            uiState = uiState,
            onMarkerDetected = { viewModel.onMarkerDetected(it) },
            onMarkerLost = { viewModel.onMarkerLost(it) },
            rescanKey = rescanKey
        )

        // Gradient overlay for better text readability
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(Color.Black.copy(alpha = 0.4f), Color.Transparent)
                    )
                )
        )

        ScannerTopBar(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = statusBarPadding + 16.dp, start = 16.dp, end = 16.dp),
            status = uiState.trackingStatus,
            onBack = onBack,
            onRescan = {
                rescanKey++
                viewModel.resetScanner()
            }
        )

        if (uiState.currentInstrument != null && !isQuizVisible) {
            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = navBarPadding + 24.dp)
                    .padding(horizontal = 24.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                PlaySoundButton(
                    enabled = uiState.currentInstrument?.soundRawResId != null,
                    onClick = {
                        uiState.currentInstrument?.soundRawResId?.let { soundPlayer.play(it) }
                    }
                )
                
                QuizButton(
                    onClick = { isQuizVisible = true }
                )
            }
        }

        if (isQuizVisible) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.4f))
            ) {
                QuizPanel(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = navBarPadding + 16.dp)
                        .padding(horizontal = 16.dp),
                    uiState = uiState,
                    onAnswer = viewModel::answer,
                    onClose = { isQuizVisible = false }
                )
            }
        }

        if (uiState.showOnboarding) {
            OnboardingOverlay(onDismiss = viewModel::dismissOnboarding)
        }
    }
}

@Composable
private fun OnboardingOverlay(onDismiss: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.85f)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .padding(32.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                modifier = Modifier.size(120.dp),
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        Icons.Rounded.CenterFocusStrong,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(60.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Text(
                text = "Tutorial Scanner AR",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            val tutorialSteps = listOf(
                "🔍 Cari gambar alat musik di papan",
                "📱 Arahkan kamera ke gambar tersebut",
                "✨ Tunggu hingga model 3D muncul",
                "🎵 Tekan tombol musik & kerjakan kuis"
            )
            
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                tutorialSteps.forEach { step ->
                    Surface(
                        color = Color.White.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = step,
                            modifier = Modifier.padding(16.dp),
                            color = Color.White,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(48.dp))
            
            Button(
                onClick = onDismiss,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    "Saya Mengerti, Mulai!",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun ArCameraContent(
    uiState: ArScannerUiState,
    onMarkerDetected: (String) -> Unit,
    onMarkerLost: (String) -> Unit,
    rescanKey: Int
) {
    val context = LocalContext.current
    val engine = rememberEngine()
    val modelLoader = rememberModelLoader(engine)
    val envLoader = rememberEnvironmentLoader(engine)
    val environment = rememberEnvironment(envLoader, isOpaque = true)
    val anchors = remember { mutableStateMapOf<String, Anchor>() }
    val mainHandler = remember { Handler(Looper.getMainLooper()) }

    fun detachAllAnchors() {
        anchors.forEach { (_, anchor) -> anchor.detach() }
        anchors.clear()
    }

    LaunchedEffect(rescanKey) {
        if (rescanKey > 0) detachAllAnchors()
    }

    val sessionConfiguration = remember(uiState.instruments) {
        { session: Session, config: Config ->
            config.focusMode = Config.FocusMode.FIXED
            config.updateMode = Config.UpdateMode.LATEST_CAMERA_IMAGE
            config.lightEstimationMode = Config.LightEstimationMode.DISABLED
            config.planeFindingMode = Config.PlaneFindingMode.DISABLED
            config.augmentedImageDatabase = AugmentedImageDatabaseFactory.create(
                context = context, session = session, instruments = uiState.instruments
            )
        }
    }

    ARSceneView(
        modifier = Modifier.fillMaxSize(),
        engine = engine,
        modelLoader = modelLoader,
        environmentLoader = envLoader,
        environment = environment,
        planeRenderer = false,
        sessionConfiguration = sessionConfiguration,
        onSessionUpdated = { session, frame ->
            frame.getUpdatedAugmentedImages().forEach { image ->
                when (image.trackingState) {
                    TrackingState.TRACKING -> {
                        if (image.trackingMethod == AugmentedImage.TrackingMethod.FULL_TRACKING) {
                            onMarkerDetected(image.name)

                            val matchedInstrument = uiState.instruments.find { it.markerName == image.name }
                            if (matchedInstrument != null) {
                                val anchor = image.createAnchor(image.centerPose)
                                val id = matchedInstrument.id
                                mainHandler.post {
                                    if (!anchors.containsKey(id)) {
                                        anchors[id] = anchor
                                    }
                                }
                            }
                        } else {
                            onMarkerLost(image.name)
                        }
                    }
                    TrackingState.PAUSED, TrackingState.STOPPED -> {
                        onMarkerLost(image.name)
                    }
                }
            }
        }
    ) {
        val instrument = uiState.currentInstrument
        if (instrument != null) {
            val anchor = anchors[instrument.id]
            if (anchor != null) {
                    AnchorNode(
                        anchor = anchor,
                        apply = {
                            isPositionEditable = false
                        }
                    ) {
                        rememberModelInstance(modelLoader, instrument.modelAssetPath)?.let { modelInstance ->
                            ModelNode(
                                modelInstance = modelInstance,
                                scaleToUnits = 0.06f,
                                position = Position(y = 0.05f),
                                autoAnimate = false,
                                isEditable = true,
                                apply = {
                                    isTouchable = true
                                    isPositionEditable = false
                                    isScaleEditable = false
                                    onMoveBegin = { _, _ -> false }
                                    onScaleBegin = { _, _ -> false }
                                }
                            )
                        }
                    }
            }
        }
    }
}

@Composable
private fun ScannerTopBar(
    modifier: Modifier = Modifier,
    status: String,
    onBack: () -> Unit,
    onRescan: () -> Unit
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = Color.Black.copy(alpha = 0.6f),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.background(Color.White.copy(alpha = 0.1f), CircleShape)
            ) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Kembali", tint = Color.White)
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Status Scanner",
                    color = Color.White.copy(alpha = 0.7f),
                    style = MaterialTheme.typography.labelSmall
                )
                Text(
                    text = status,
                    color = Color.White,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )
            }

            IconButton(onClick = onRescan) {
                Icon(Icons.Rounded.Refresh, contentDescription = "Scan ulang", tint = Color.White)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun QuizPanel(
    modifier: Modifier = Modifier,
    uiState: ArScannerUiState,
    onAnswer: (String) -> Unit,
    onClose: () -> Unit
) {
    val instrument = uiState.currentInstrument
    val question = uiState.currentQuestion

    ElevatedCard(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp, bottomStart = 24.dp, bottomEnd = 24.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 16.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            if (instrument == null || question == null) {
                Text(
                    text = "Mencari Instrumen...",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = instrument.name,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        AssistChip(
                            onClick = {},
                            label = { Text(instrument.origin) },
                            colors = AssistChipDefaults.assistChipColors(
                                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                labelColor = MaterialTheme.colorScheme.onSecondaryContainer
                            ),
                            border = null
                        )
                    }
                    IconButton(
                        onClick = onClose,
                        modifier = Modifier.background(MaterialTheme.colorScheme.surfaceVariant, CircleShape)
                    ) {
                        Icon(Icons.Rounded.Close, contentDescription = "Tutup")
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                
                Text(
                    text = instrument.description,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium,
                    lineHeight = 20.sp
                )

                Spacer(modifier = Modifier.height(24.dp))
                
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Tantangan Quiz",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = question.question,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                question.options.forEach { option ->
                    val isSelected = uiState.selectedAnswer == option
                    val isCorrect = option == question.correctAnswer
                    val backgroundColor = when {
                        uiState.selectedAnswer == null -> MaterialTheme.colorScheme.surface
                        isSelected && uiState.isAnswerCorrect == true -> Color(0xFFE8F5E9)
                        isSelected && uiState.isAnswerCorrect == false -> Color(0xFFFFEBEE)
                        isCorrect && uiState.selectedAnswer != null -> Color(0xFFE8F5E9)
                        else -> MaterialTheme.colorScheme.surface
                    }
                    
                    val borderColor = when {
                        uiState.selectedAnswer == null -> MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                        isSelected && uiState.isAnswerCorrect == true -> Color(0xFF4CAF50)
                        isSelected && uiState.isAnswerCorrect == false -> Color(0xFFF44336)
                        isCorrect && uiState.selectedAnswer != null -> Color(0xFF4CAF50)
                        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.1f)
                    }

                    Surface(
                        onClick = { if (uiState.selectedAnswer == null) onAnswer(option) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        shape = RoundedCornerShape(12.dp),
                        color = backgroundColor,
                        border = BorderStroke(1.dp, borderColor)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = option,
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                color = if (isSelected || (isCorrect && uiState.selectedAnswer != null)) 
                                    Color.Black else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                if (uiState.isAnswerCorrect != null) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = if (uiState.isAnswerCorrect == true) "✨ Jawaban kamu tepat sekali!" else "💡 Kurang tepat. Jawaban yang benar adalah ${question.correctAnswer}",
                        color = if (uiState.isAnswerCorrect == true) Color(0xFF2E7D32) else Color(0xFFC62828),
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
private fun QuizButton(modifier: Modifier = Modifier, onClick: () -> Unit) {
    FloatingActionButton(
        modifier = modifier,
        onClick = onClick,
        containerColor = MaterialTheme.colorScheme.primary,
        shape = CircleShape,
        elevation = FloatingActionButtonDefaults.elevation(8.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Rounded.Quiz, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Buka Quiz", fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun PlaySoundButton(enabled: Boolean, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        enabled = enabled,
        shape = CircleShape,
        color = if (enabled) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.surfaceVariant,
        shadowElevation = 6.dp
    ) {
        Box(
            modifier = Modifier.size(56.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Rounded.MusicNote,
                contentDescription = "Mainkan suara",
                tint = if (enabled) Color.White else Color.Gray,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}
