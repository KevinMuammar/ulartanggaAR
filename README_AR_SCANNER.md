# Scanner Edukasi AR Alat Musik Tradisional

Project ini adalah aplikasi Android scanner AR edukasi untuk papan ular tangga fisik yang sudah dicetak.
Aplikasi tidak membuat game ular tangga digital, tidak punya player, karakter, dadu, multiplayer, atau aturan permainan digital.

## Teknologi

- Kotlin
- Jetpack Compose
- MVVM sederhana
- AndroidX Navigation Compose
- ARCore Augmented Images
- SceneView ARSceneView untuk render ARCore + model GLB/GLTF
- Data offline/local di source code

## Struktur Folder Utama

```text
app/src/main/java/com/example/ulartanggaar/
  ar/
    AugmentedImageDatabaseFactory.kt
  data/
    local/LocalInstrumentDataSource.kt
    model/MusicInstrument.kt
    model/QuizQuestion.kt
    repository/InstrumentRepository.kt
  ui/
    navigation/AppNavGraph.kt
    navigation/AppRoute.kt
    screen/SplashScreen.kt
    screen/HomeScreen.kt
    screen/ArScannerScreen.kt
    viewmodel/ArScannerViewModel.kt
    viewmodel/ArScannerUiState.kt

app/src/main/assets/
  markers/
    angklung.jpg
    sape.jpg
    sasando.jpg
  models/
    angklung.glb
    sape.glb
    sasando.glb
```

File marker dan model asli belum disertakan. Tambahkan file sesuai nama yang sudah dipakai di `LocalInstrumentDataSource.kt`.

## Alur Aplikasi

1. Splash screen tampil singkat.
2. Home screen menjelaskan fungsi aplikasi sebagai AR scanner.
3. User menekan `Mulai Scan AR`.
4. ARCore membuka kamera dan membuat `AugmentedImageDatabase` dari `assets/markers`.
5. Saat marker alat musik terdeteksi, SceneView menempatkan `ModelNode` di atas `AugmentedImageNode`.
6. Overlay Compose menampilkan nama alat musik, asal daerah, deskripsi, dan satu quiz random.
7. Setelah user memilih jawaban, aplikasi menampilkan benar/salah dan quiz selesai.
8. Jika marker discan ulang setelah quiz selesai, ViewModel memilih pertanyaan random baru.

## Menambahkan Marker Image

1. Siapkan gambar alat musik yang sama persis dengan gambar pada papan fisik.
2. Simpan ke `app/src/main/assets/markers/`.
3. Gunakan gambar yang tajam, kaya fitur, tidak polos, dan tidak repetitif.
4. Tambahkan entry di `LocalInstrumentDataSource.kt`:

```kotlin
MusicInstrument(
    id = "kendang",
    name = "Kendang",
    origin = "Jawa",
    description = "Alat musik pukul tradisional...",
    markerName = "marker_kendang",
    markerAssetPath = "markers/kendang.jpg",
    markerPhysicalWidthMeters = 0.08f,
    modelAssetPath = "models/kendang.glb",
    questions = listOf(...)
)
```

`markerName` adalah nama yang dipakai ARCore saat marker dikenali. `markerPhysicalWidthMeters` harus mendekati lebar gambar yang dicetak pada papan agar tracking lebih cepat dan stabil.

## Menambahkan Model 3D

1. Simpan file `.glb` atau `.gltf` ke `app/src/main/assets/models/`.
2. Pastikan `modelAssetPath` pada data lokal menunjuk file yang benar.
3. Untuk performa ringan:
   - gunakan model low-poly,
   - kompres tekstur,
   - hindari animasi berat,
   - usahakan ukuran file per model kecil.

## Bagian Kode Penting

Dependency utama ada di `gradle/libs.versions.toml` dan `app/build.gradle.kts`:

```kotlin
implementation(libs.google.arcore)
implementation(libs.sceneview)
implementation(libs.sceneview.ar)
implementation(libs.androidx.navigation.compose)
implementation(libs.androidx.lifecycle.viewmodel.compose)
```

Setup ARCore ada di `ArScannerScreen.kt`:

```kotlin
config.focusMode = Config.FocusMode.AUTO
config.updateMode = Config.UpdateMode.LATEST_CAMERA_IMAGE
config.lightEstimationMode = Config.LightEstimationMode.ENVIRONMENTAL_HDR
config.augmentedImageDatabase = AugmentedImageDatabaseFactory.create(...)
```

Database image dibuat di `AugmentedImageDatabaseFactory.kt`:

```kotlin
database.addImage(
    instrument.markerName,
    bitmap,
    instrument.markerPhysicalWidthMeters
)
```

Random quiz ada di `ArScannerViewModel.kt`:

```kotlin
private fun MusicInstrument.randomQuestion() = questions[Random.nextInt(questions.size)]
```

## Build

```powershell
.\gradlew.bat assembleDebug --no-daemon --console plain
```

APK debug akan dibuat di:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Catatan ARCore

- Jalankan di HP Android yang mendukung ARCore/Google Play Services for AR.
- Emulator biasa umumnya tidak cukup untuk menguji image tracking.
- Jika marker tidak terdeteksi, cek kualitas marker, pencahayaan, fokus kamera, dan ukuran fisik marker.
