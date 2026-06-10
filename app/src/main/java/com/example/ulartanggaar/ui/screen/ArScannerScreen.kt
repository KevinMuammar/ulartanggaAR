package com.example.ulartanggaar.ui.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import android.os.Handler
import android.os.Looper
import android.view.MotionEvent
import com.example.ulartanggaar.audio.InstrumentSoundPlayer
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ulartanggaar.ar.AugmentedImageDatabaseFactory
import com.example.ulartanggaar.ui.viewmodel.ArScannerUiState
import com.example.ulartanggaar.ui.viewmodel.ArScannerViewModel
import com.google.ar.core.AugmentedImage
import com.google.ar.core.Anchor
import com.google.ar.core.Config
import com.google.ar.core.Session
import com.google.ar.core.TrackingState
import io.github.sceneview.ar.ARSceneView
import io.github.sceneview.ar.arcore.getUpdatedAugmentedImages
import io.github.sceneview.math.Rotation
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

        // Modern HUD Overlay
        Box(modifier = Modifier.fillMaxSize()) {
            // Scanning Reticle
            if (uiState.currentInstrument == null) {
                ScanningReticle(modifier = Modifier.align(Alignment.Center))
            }

            // Top Bar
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

            // Bottom Actions
            if (uiState.currentInstrument != null && !isQuizVisible) {
                ActionButtons(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = navBarPadding + 32.dp),
                    hasSound = uiState.currentInstrument?.soundRawResId != null,
                    onPlaySound = {
                        uiState.currentInstrument?.soundRawResId?.let { soundPlayer.play(it) }
                    },
                    onOpenQuiz = { isQuizVisible = true }
                )
            }
        }

        if (isQuizVisible) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.6f))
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
    }
}

@Composable
private fun ScanningReticle(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(260.dp)
            .background(
                Brush.radialGradient(
                    listOf(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                        Color.Transparent
                    )
                ),
                RoundedCornerShape(36.dp)
            )
            .border(1.5.dp, Color.White.copy(alpha = 0.25f), RoundedCornerShape(36.dp)),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            Icons.Rounded.CenterFocusStrong,
            contentDescription = null,
            tint = Color.White.copy(alpha = 0.5f),
            modifier = Modifier.size(48.dp)
        )
        Text(
            text = "Arahkan ke Marker",
            color = Color.White.copy(alpha = 0.6f),
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 22.dp),
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun ActionButtons(
    modifier: Modifier,
    hasSound: Boolean,
    onPlaySound: () -> Unit,
    onOpenQuiz: () -> Unit
) {
    Row(
        modifier = modifier
            .padding(horizontal = 24.dp)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = onPlaySound,
            enabled = hasSound,
            modifier = Modifier
                .size(56.dp)
                .background(
                    Color.White.copy(alpha = if (hasSound) 0.12f else 0.05f),
                    CircleShape
                )
        ) {
            Icon(
                Icons.Rounded.MusicNote,
                contentDescription = "Putar suara",
                modifier = Modifier.size(28.dp),
                tint = Color.White.copy(alpha = if (hasSound) 0.85f else 0.3f)
            )
        }

        Button(
            onClick = onOpenQuiz,
            modifier = Modifier
                .weight(1f)
                .height(56.dp),
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ),
            elevation = ButtonDefaults.buttonElevation(4.dp)
        ) {
            Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(10.dp))
            Text("Mulai Kuis", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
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
            config.focusMode = Config.FocusMode.AUTO
            config.updateMode = Config.UpdateMode.LATEST_CAMERA_IMAGE
            config.lightEstimationMode = Config.LightEstimationMode.AMBIENT_INTENSITY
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
        onTouchEvent = { event, _ ->
            if (uiState.currentInstrument != null && event.actionMasked == MotionEvent.ACTION_MOVE) {
                event.pointerCount <= 1
            } else {
                false
            }
        },
        onSessionUpdated = { session, frame ->
            frame.getUpdatedAugmentedImages().forEach { image ->
                when (image.trackingState) {
                    TrackingState.TRACKING -> {
                        if (image.trackingMethod == AugmentedImage.TrackingMethod.FULL_TRACKING) {
                            onMarkerDetected(image.name)
                            val matchedInstrument = uiState.instruments.find { it.markerName == image.name }
                            if (matchedInstrument != null) {
                                val anchor = image.createAnchor(image.centerPose)
                                mainHandler.post {
                                    if (!anchors.containsKey(matchedInstrument.id)) {
                                        anchors[matchedInstrument.id] = anchor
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
            anchors[instrument.id]?.let { anchor ->
                AnchorNode(anchor = anchor) {
                    rememberModelInstance(modelLoader, instrument.modelAssetPath)?.let { modelInstance ->
                        ModelNode(
                            modelInstance = modelInstance,
                            scaleToUnits = 0.08f,
                            position = Position(y = 0.02f),
                            rotation = Rotation(y = 0f),
                            autoAnimate = true,
                            isEditable = true,
                            apply = {
                                isTouchable = true
                                onMoveBegin = { _, _ -> false }
                                isPositionEditable = false
                                isScaleEditable = false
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
        color = Color(0xFF111514).copy(alpha = 0.82f),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.08f)),
        shadowElevation = 12.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, tint = Color.White.copy(alpha = 0.8f))
            }
            
            Column(modifier = Modifier.weight(1f).padding(horizontal = 6.dp)) {
                Text(
                    text = "Pemindai AR",
                    color = Color.White.copy(alpha = 0.9f),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )
                if (status.isNotEmpty()) {
                    Text(
                        status,
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.85f),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1
                    )
                }
            }

            IconButton(onClick = onRescan) {
                Icon(Icons.Rounded.Refresh, contentDescription = null, tint = Color.White.copy(alpha = 0.8f))
            }
        }
    }
}

@Composable
private fun QuizPanel(
    modifier: Modifier = Modifier,
    uiState: ArScannerUiState,
    onAnswer: (String) -> Unit,
    onClose: () -> Unit
) {
    val instrument = uiState.currentInstrument ?: return
    val question = uiState.currentQuestion ?: return
    val showResult = uiState.selectedAnswer != null

    ElevatedCard(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = Color(0xFF161A1B)),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 16.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.size(52.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            instrument.name.take(1),
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        instrument.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White.copy(alpha = 0.92f)
                    )
                }
                IconButton(onClick = onClose) {
                    Icon(Icons.Rounded.Close, contentDescription = "Tutup", tint = Color.White.copy(alpha = 0.6f))
                }
            }

            Spacer(Modifier.height(20.dp))

            // Question card
            Surface(
                color = Color(0xFF202527),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Rounded.Quiz,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            "Kuis Budaya",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(
                        question.question,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium,
                        color = Color.White.copy(alpha = 0.9f),
                        lineHeight = 22.sp
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            // Answer options
            question.options.forEach { option ->
                val isSelected = uiState.selectedAnswer == option
                val isCorrectOption = option == question.correctAnswer

                val bgColor: Color
                val brdColor: Color
                val txtColor: Color
                val icon: (@Composable () -> Unit)?

                when {
                    !showResult -> {
                        bgColor = Color(0xFF202527)
                        brdColor = Color(0xFF2E3438)
                        txtColor = Color.White.copy(alpha = 0.85f)
                        icon = null
                    }
                    isSelected && uiState.isAnswerCorrect == true -> {
                        bgColor = Color(0xFF0A3622)
                        brdColor = Color(0xFF22C55E)
                        txtColor = Color.White
                        icon = { Icon(Icons.Rounded.CheckCircle, "Benar", tint = Color(0xFF4ADE80), modifier = Modifier.size(22.dp)) }
                    }
                    isSelected && uiState.isAnswerCorrect == false -> {
                        bgColor = Color(0xFF3B1111)
                        brdColor = Color(0xFFEF4444)
                        txtColor = Color.White
                        icon = { Icon(Icons.Rounded.Cancel, "Salah", tint = Color(0xFFF87171), modifier = Modifier.size(22.dp)) }
                    }
                    isCorrectOption -> {
                        bgColor = Color(0xFF0A3622).copy(alpha = 0.6f)
                        brdColor = Color(0xFF22C55E).copy(alpha = 0.5f)
                        txtColor = Color.White.copy(alpha = 0.85f)
                        icon = { Icon(Icons.Rounded.CheckCircle, "Jawaban", tint = Color(0xFF4ADE80).copy(alpha = 0.7f), modifier = Modifier.size(22.dp)) }
                    }
                    else -> {
                        bgColor = Color(0xFF202527).copy(alpha = 0.4f)
                        brdColor = Color(0xFF2E3438).copy(alpha = 0.3f)
                        txtColor = Color.White.copy(alpha = 0.35f)
                        icon = null
                    }
                }

                Surface(
                    onClick = { if (!showResult) onAnswer(option) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    shape = RoundedCornerShape(14.dp),
                    color = bgColor,
                    border = BorderStroke(if (showResult) 1.5.dp else 1.dp, brdColor)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            option,
                            style = MaterialTheme.typography.bodyLarge,
                            color = txtColor,
                            modifier = Modifier.weight(1f)
                        )
                        if (icon != null) {
                            Spacer(Modifier.width(8.dp))
                            icon()
                        }
                    }
                }
            }
        }
    }
}
