# Ular Tangga AR — Scanner Edukasi Alat Musik Tradisional

Aplikasi Android AR untuk memindai gambar alat musik tradisional pada papan ular tangga fisik, menampilkan model 3D, dan memberikan kuis edukasi.

## Tech Stack

| Komponen | Tech |
|---|---|
| Bahasa | Kotlin |
| UI | Jetpack Compose + Material 3 |
| AR | ARCore (Google Play Services for AR) |
| 3D Render | SceneView 4.1.1 (wrapper Filament) |
| Navigation | Jetpack Navigation Compose |
| Architecture | MVVM — StateFlow + ViewModel |
| Min SDK | 29 (Android 10) |
| Target SDK | 36 |

## File Tree & Responsibilities

```
UlarTanggaAR/
├── app/
│   ├── src/main/
│   │   ├── assets/
│   │   │   ├── markers/
│   │   │   │   ├── angklung.jpg          ← marker yg SUDAH ADA
│   │   │   │   ├── sape.jpg              ← BELUM ADA (tambah sendiri)
│   │   │   │   └── sasando.jpg           ← BELUM ADA (tambah sendiri)
│   │   │   └── models/
│   │   │       ├── anklung.glb            ← model 3D yg SUDAH ADA (nama file misspelled: "anklung" bukan "angklung")
│   │   │       ├── sape.glb              ← BELUM ADA
│   │   │       └── sasando.glb           ← BELUM ADA
│   │   ├── java/com/example/ulartanggaar/
│   │   │   ├── MainActivity.kt           ← Entry point, setContent + edge-to-edge
│   │   │   ├── ar/
│   │   │   │   └── AugmentedImageDatabaseFactory.kt  ← Build database marker dari bitmap assets
│   │   │   ├── data/
│   │   │   │   ├── local/
│   │   │   │   │   └── LocalInstrumentDataSource.kt  ← Data 3 alat musik + soal kuis
│   │   │   │   ├── model/
│   │   │   │   │   ├── MusicInstrument.kt            ← Data class instrumen
│   │   │   │   │   └── QuizQuestion.kt               ← Data class pertanyaan
│   │   │   │   └── repository/
│   │   │   │       └── InstrumentRepository.kt       ← Repository lookup by marker name
│   │   │   ├── ui/
│   │   │   │   ├── navigation/
│   │   │   │   │   ├── AppNavGraph.kt     ← 3 screen: Splash → Home → ArScanner
│   │   │   │   │   └── AppRoute.kt        ← Route sealed class
│   │   │   │   ├── screen/
│   │   │   │   │   ├── SplashScreen.kt    ← Splash 1.2 detik
│   │   │   │   │   ├── HomeScreen.kt      ← Halaman utama + info aplikasi
│   │   │   │   │   └── ArScannerScreen.kt ← Halaman AR (core logic)
│   │   │   │   ├── theme/
│   │   │   │   │   ├── Theme.kt
│   │   │   │   │   ├── Color.kt
│   │   │   │   │   └── Type.kt
│   │   │   │   └── viewmodel/
│   │   │   │       ├── ArScannerViewModel.kt  ← State management AR
│   │   │   │       └── ArScannerUiState.kt    ← UI state data class
│   │   │   └── res/...  (Android resources standar)
```

## Alur Screen

```
Splash (1.2s) → Home (info + tombol scan) → ArScanner (AR camera)
```

## Arsitektur & Data Flow

### State Management
- `ArScannerViewModel` pakai `MutableStateFlow<ArScannerUiState>`
- `ArScannerUiState` berisi: daftar instrumen, instrumen aktif, pertanyaan aktif, jawaban, status tracking
- UI collect state via `collectAsState()`

### Flow Deteksi Marker → Model 3D
```
ARCore detect marker → onSessionUpdated callback
  → onMarkerDetected(name) → ViewModel.update state (ganti instrumen + acak soal)
  → Anchor check: apakah sudah ada anchor untuk instrumen ini?
    → Jika belum: image.createAnchor(image.centerPose) → simpan di anchors map
  → Render: AnchorNode → ModelNode
```

### Anchor Strategy
- **`image.createAnchor(image.centerPose)`** — anchor nempel ke gambar marker. Model mengikuti marker jika marker bergerak. Ini yang paling stabil secara visual.
- Anchor disimpan per-instrumen di `mutableStateMapOf<String, Anchor>()` — setiap instrumen punya anchor sendiri, tidak di-reset saat ganti marker.
- Anchor hanya dibuat SEKALI (cek `!anchors.containsKey(id)`). Tidak pernah di-recreate.

### Light Estimation
- **`ENVIRONMENTAL_HDR`** — ARCore capture HDR lingkungan real-time untuk PBR lighting
- **`rememberEnvironment(envLoader, isOpaque = true)`** — default environment fallback untuk IBL (Image-Based Lighting) Filament
- Tanpa environment loader → model PBR tampil HITAM karena Filament butuh IBL

## Detail Konfigurasi AR (`ArScannerScreen.kt`)

### `ARSceneView`
```kotlin
ARSceneView(
    planeRenderer = false,       // Matikan plane detection (hanya pakai image tracking)
    sessionConfiguration = { session, config ->
        config.focusMode = AUTO
        config.updateMode = LATEST_CAMERA_IMAGE
        config.lightEstimationMode = ENVIRONMENTAL_HDR
        // AugmentedImageDatabase dibuat dari marker assets
    }
)
```

### `ModelNode`
```kotlin
ModelNode(
    scaleToUnits = 0.06f,       // Model discale ke 6cm cube
    position = Position(y = 0.05f), // Diangkat 5cm dari marker
    autoAnimate = false,         // Matikan animasi model
    isEditable = false,          // Tidak bisa diedit gesture
    apply = { isTouchable = false } // Tidak kena sentuhan sama sekali
)
```

## Riwayat Fix (Penting — Jangan Regresi!)

| # | Masalah | Penyebab | Fix |
|---|---|---|---|
| 1 | Model hitam (no color) | Tidak ada environment IBL | Tambah `rememberEnvironmentLoader` + `rememberEnvironment` |
| 2 | Warna flicker | `ENVIRONMENTAL_HDR` tanpa fallback environment | Tambah `environment = environment` fallback |
| 3 | Model bisa digeser user | `isPositionEditable = false` tapi tetap bisa kena touch | `isEditable = false` + `isTouchable = false` |
| 4 | Anchor dibuat berulang | State race condition, tiap frame anchor baru | Pakai `mutableStateMapOf` + cek `containsKey` |
| 5 | Posisi model melompat ganti marker | Satu anchor untuk semua instrumen | Anchor per-instrumen (map key = instrument.id) |
| 6 | Model bergerak sendiri (drift) | `session.createAnchor` bikin anchor di posisi belum akurat | Kembali ke `image.createAnchor` (anchor ikut marker) |
| 7 | Model terlalu besar | `scaleToUnits = 0.2f` | Turun ke `0.06f` |
| 8 | Model menempel marker kelihatan aneh | `position.y = 0.0f` | Naik ke `0.05f` |

## Data Instrumen

Didefinisikan di `LocalInstrumentDataSource.kt`:

| ID | Nama | Marker | Model Asset | Soal |
|---|---|---|---|---|
| `angklung` | Angklung | `markers/angklung.jpg` | `models/anklung.glb` | 3 pertanyaan |
| `sape` | Sape | `markers/sape.jpg` | `models/sape.glb` | 3 pertanyaan |
| `sasando` | Sasando | `markers/sasando.jpg` | `models/sasando.glb` | 3 pertanyaan |

**Catatan:** Nama file model `anklung.glb` (typo, bukan `angklung.glb`). Jika rename, update juga path di data source.

## Asset yang Belum Ada

Daftar file yang perlu ditambahkan sendiri:
- `app/src/main/assets/markers/sape.jpg`
- `app/src/main/assets/markers/sasando.jpg`
- `app/src/main/assets/models/sape.glb`
- `app/src/main/assets/models/sasando.glb`

Marker harus sesuai dengan gambar yang dicetak di papan fisik (ARCore pakai image matching).

## Build & Test

```bash
# Build debug APK
./gradlew assembleDebug

# Install ke device (arus support ARCore)
adb install app/build/outputs/apk/debug/app-debug.apk

# Atau langsung dari Android Studio: Run > Run 'app'
```

**Syarat Device:**
- Android 10+
- ARCore support (Google Play Services for AR)
- Kamera berfungsi

## Troubleshooting

### Model hitam/tidak ada warna
- Pastikan device support `ENVIRONMENTAL_HDR` (beberapa device murah tidak support)
- Coba ganti ke `AMBIENT_INTENSITY` kalau tetap hitam
- Pastikan model GLB pakai PBR material (Filament tidak support standard BDFS)

### Model bergerak sendiri (drift)
- Ini normal untuk AR — ARCore terus refine tracking kamera
- Marker harus kontras tinggi, tidak reflektif, dan tidak repetitive
- Ruangan harus terang (>300 lux)
- Cetak marker dengan ukuran fisik sesuai `markerPhysicalWidthMeters` (0.08m)
- Pada device dengan IMU murah, drift akan lebih terasa

### Model tidak muncul
- Pastikan marker file ada di `assets/markers/`
- Pastikan model GLB file ada di `assets/models/`
- Cek logcat: error loading model atau anchor creation failure
- Coba restart aplikasi

### Objek bisa digerakkan
- Ini sudah di-fix dengan `isTouchable = false`
- Jika masih bisa: pastikan tidak ada gesture handler lain di ARSceneView
