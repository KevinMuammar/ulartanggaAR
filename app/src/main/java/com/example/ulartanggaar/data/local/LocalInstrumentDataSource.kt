package com.example.ulartanggaar.data.local

import com.example.ulartanggaar.R
import com.example.ulartanggaar.data.model.MusicInstrument
import com.example.ulartanggaar.data.model.QuizQuestion

object LocalInstrumentDataSource {
    fun instruments(): List<MusicInstrument> = listOf(
        MusicInstrument(
            id = "angklung",
            name = "Angklung",
            origin = "Jawa Barat",
            description = "Alat musik bambu yang dimainkan dengan cara digoyangkan sehingga menghasilkan bunyi dari getaran tabung bambu.",
            markerName = "marker_angklung",
            markerAssetPath = "markers/angklung.png",
            markerPhysicalWidthMeters = 0.08f,
            modelAssetPath = "models/anklung.glb",
            soundRawResId = R.raw.angklung,
            questions = listOf(
                QuizQuestion(
                    question = "Angklung telah ditetapkan UNESCO sebagai Warisan Budaya Dunia pada tahun?",
                    options = listOf("2010", "2005", "2015", "2008"),
                    correctAnswer = "2010"
                ),
                QuizQuestion(
                    question = "Jenis tangga nada yang digunakan pada permainan angklung adalah?",
                    options = listOf("Pentatonis", "Diatonis", "Kromatis", "Slendro"),
                    correctAnswer = "Pentatonis"
                ),
                QuizQuestion(
                    question = "Angklung sering diiringi alat musik tradisional apa?",
                    options = listOf("Gamelan", "Gitar", "Piano", "Biola"),
                    correctAnswer = "Gamelan"
                )
            )
        ),
        MusicInstrument(
            id = "bonang",
            name = "Bonang",
            origin = "Jawa Tengah",
            description = "Alat musik pukul dari perunggu yang merupakan bagian dari perangkat gamelan Jawa, terdiri dari deretan gong kecil yang diletakkan secara horizontal.",
            markerName = "marker_bonang",
            markerAssetPath = "markers/bonang.png",
            markerPhysicalWidthMeters = 0.08f,
            modelAssetPath = "models/bonang.glb",
            questions = listOf(
                QuizQuestion(
                    question = "Bonang berasal dari daerah mana?",
                    options = listOf("Jawa Tengah", "Jawa Barat", "Bali", "Sumatra Utara"),
                    correctAnswer = "Jawa Tengah"
                ),
                QuizQuestion(
                    question = "Bonang dimainkan dengan cara apa?",
                    options = listOf("Dipukul", "Dipetik", "Ditiup", "Digesek"),
                    correctAnswer = "Dipukul"
                ),
                QuizQuestion(
                    question = "Bonang terbuat dari bahan apa?",
                    options = listOf("Perunggu", "Bambu", "Kayu", "Kulit"),
                    correctAnswer = "Perunggu"
                )
            )
        ),
        MusicInstrument(
            id = "celempung",
            name = "Celempung",
            origin = "Jawa Barat",
            description = "Alat musik tradisional Sunda berupa tabung bambu yang dimainkan dengan cara dipukul dan menghasilkan bunyi dari ruas bambu.",
            markerName = "marker_celempung",
            markerAssetPath = "markers/celempung.png",
            markerPhysicalWidthMeters = 0.08f,
            modelAssetPath = "models/celempung.glb",
            questions = listOf(
                QuizQuestion(
                    question = "Celempung berasal dari daerah mana?",
                    options = listOf("Jawa Barat", "Jawa Tengah", "Bali", "Sumatra"),
                    correctAnswer = "Jawa Barat"
                ),
                QuizQuestion(
                    question = "Celempung dimainkan dengan cara apa?",
                    options = listOf("Dipukul", "Dipetik", "Ditiup", "Digesek"),
                    correctAnswer = "Dipukul"
                ),
                QuizQuestion(
                    question = "Bahan utama pembuatan celempung adalah?",
                    options = listOf("Bambu", "Perunggu", "Kayu", "Kulit"),
                    correctAnswer = "Bambu"
                )
            )
        ),
        MusicInstrument(
            id = "gong_bali",
            name = "Gong Bali",
            origin = "Bali",
            description = "Gong besar dari perunggu yang digunakan dalam gamelan Bali sebagai penanda irama dan pembuka pertunjukan.",
            markerName = "marker_gong_bali",
            markerAssetPath = "markers/gong_bali.png",
            markerPhysicalWidthMeters = 0.08f,
            modelAssetPath = "models/gong_bali.glb",
            questions = listOf(
                QuizQuestion(
                    question = "Gong Bali berasal dari daerah mana?",
                    options = listOf("Bali", "Jawa Tengah", "Jawa Timur", "Nusa Tenggara Barat"),
                    correctAnswer = "Bali"
                ),
                QuizQuestion(
                    question = "Gong Bali dimainkan dengan cara apa?",
                    options = listOf("Dipukul", "Dipetik", "Ditiup", "Digesek"),
                    correctAnswer = "Dipukul"
                ),
                QuizQuestion(
                    question = "Gong Bali terbuat dari bahan apa?",
                    options = listOf("Perunggu", "Bambu", "Kayu", "Batu"),
                    correctAnswer = "Perunggu"
                )
            )
        ),
        MusicInstrument(
            id = "panting",
            name = "Panting",
            origin = "Kalimantan Selatan",
            description = "Alat musik petik khas suku Banjar yang menyerupai gambus dengan badan terbuat dari kayu dan memiliki 4 hingga 6 senar.",
            markerName = "marker_panting",
            markerAssetPath = "markers/panting.png",
            markerPhysicalWidthMeters = 0.08f,
            modelAssetPath = "models/panting.glb",
            questions = listOf(
                QuizQuestion(
                    question = "Panting berasal dari daerah mana?",
                    options = listOf("Kalimantan Selatan", "Kalimantan Timur", "Kalimantan Barat", "Kalimantan Utara"),
                    correctAnswer = "Kalimantan Selatan"
                ),
                QuizQuestion(
                    question = "Panting dimainkan dengan cara apa?",
                    options = listOf("Dipetik", "Dipukul", "Ditiup", "Digesek"),
                    correctAnswer = "Dipetik"
                ),
                QuizQuestion(
                    question = "Panting merupakan alat musik tradisional suku?",
                    options = listOf("Banjar", "Dayak", "Kutai", "Bugis"),
                    correctAnswer = "Banjar"
                )
            )
        ),
        MusicInstrument(
            id = "rebab",
            name = "Rebab",
            origin = "Jawa Barat",
            description = "Alat musik gesek khas Sunda yang memiliki dua senar dan dimainkan dengan cara digesek menggunakan busur khusus.",
            markerName = "marker_rebab",
            markerAssetPath = "markers/rebab.png",
            markerPhysicalWidthMeters = 0.08f,
            modelAssetPath = "models/rebab.glb",
            questions = listOf(
                QuizQuestion(
                    question = "Rebab berasal dari daerah mana?",
                    options = listOf("Jawa Barat", "Jawa Tengah", "Bali", "Aceh"),
                    correctAnswer = "Jawa Barat"
                ),
                QuizQuestion(
                    question = "Rebab dimainkan dengan cara apa?",
                    options = listOf("Digesek", "Dipetik", "Dipukul", "Ditiup"),
                    correctAnswer = "Digesek"
                ),
                QuizQuestion(
                    question = "Rebab memiliki berapa senar?",
                    options = listOf("2", "3", "4", "6"),
                    correctAnswer = "2"
                )
            )
        ),
        MusicInstrument(
            id = "sape",
            name = "Sape",
            origin = "Kalimantan",
            description = "Alat musik petik tradisional masyarakat Dayak yang umumnya digunakan dalam upacara adat dan pertunjukan budaya.",
            markerName = "marker_sape",
            markerAssetPath = "markers/sape.png",
            markerPhysicalWidthMeters = 0.08f,
            modelAssetPath = "models/sape.glb",
            soundRawResId = R.raw.sape,
            questions = listOf(
                QuizQuestion(
                    question = "Sape biasanya memiliki berapa senar?",
                    options = listOf("2 - 4", "5 - 7", "8 - 10", "10 - 12"),
                    correctAnswer = "2 - 4"
                ),
                QuizQuestion(
                    question = "Bahan pembuatan badan sape adalah?",
                    options = listOf("Kayu", "Bambu", "Logam", "Batu"),
                    correctAnswer = "Kayu"
                ),
                QuizQuestion(
                    question = "Sape juga dikenal dengan nama lain, yaitu?",
                    options = listOf("Sampek", "Kecapi", "Gambus", "Sasando"),
                    correctAnswer = "Sampek"
                )
            )
        ),
        MusicInstrument(
            id = "saron",
            name = "Saron",
            origin = "Jawa Tengah",
            description = "Alat musik pukul dari perunggu berupa bilah-bilah logam yang disusun di atas rak kayu, merupakan bagian dari perangkat gamelan Jawa.",
            markerName = "marker_saron",
            markerAssetPath = "markers/saron.png",
            markerPhysicalWidthMeters = 0.08f,
            modelAssetPath = "models/saron.glb",
            questions = listOf(
                QuizQuestion(
                    question = "Saron berasal dari daerah mana?",
                    options = listOf("Jawa Tengah", "Jawa Barat", "Bali", "Yogyakarta"),
                    correctAnswer = "Jawa Tengah"
                ),
                QuizQuestion(
                    question = "Saron dimainkan dengan cara apa?",
                    options = listOf("Dipukul", "Dipetik", "Ditiup", "Digesek"),
                    correctAnswer = "Dipukul"
                ),
                QuizQuestion(
                    question = "Saron merupakan bagian dari perangkat alat musik?",
                    options = listOf("Gamelan", "Angklung", "Talempong", "Kolintang"),
                    correctAnswer = "Gamelan"
                )
            )
        ),
        MusicInstrument(
            id = "sasando",
            name = "Sasando",
            origin = "Nusa Tenggara Timur",
            description = "Alat musik berdawai dari Pulau Rote yang dimainkan dengan cara dipetik dan memiliki resonator dari daun lontar.",
            markerName = "marker_sasando",
            markerAssetPath = "markers/sasando.png",
            markerPhysicalWidthMeters = 0.08f,
            modelAssetPath = "models/sasando.glb",
            soundRawResId = R.raw.sasando,
            questions = listOf(
                QuizQuestion(
                    question = "Sasando berasal dari pulau mana?",
                    options = listOf("Rote", "Jawa", "Sumatra", "Bali"),
                    correctAnswer = "Rote"
                ),
                QuizQuestion(
                    question = "Resonator sasando terbuat dari daun apa?",
                    options = listOf("Lontar", "Kelapa", "Enau", "Pandan"),
                    correctAnswer = "Lontar"
                ),
                QuizQuestion(
                    question = "Sasando pada umumnya memiliki berapa senar?",
                    options = listOf("28 - 56", "10 - 15", "5 - 8", "60 - 80"),
                    correctAnswer = "28 - 56"
                )
            )
        ),
        MusicInstrument(
            id = "tifa",
            name = "Tifa",
            origin = "Papua",
            description = "Alat musik pukul berbentuk tabung dari kayu dengan selaput kulit di salah satu sisinya, khas dari Papua dan Maluku.",
            markerName = "marker_tifa",
            markerAssetPath = "markers/tifa.png",
            markerPhysicalWidthMeters = 0.08f,
            modelAssetPath = "models/tifa.glb",
            questions = listOf(
                QuizQuestion(
                    question = "Tifa berasal dari daerah mana?",
                    options = listOf("Papua", "Maluku Utara", "Sulawesi Utara", "Nusa Tenggara Timur"),
                    correctAnswer = "Papua"
                ),
                QuizQuestion(
                    question = "Tifa dimainkan dengan cara apa?",
                    options = listOf("Dipukul", "Dipetik", "Ditiup", "Digesek"),
                    correctAnswer = "Dipukul"
                ),
                QuizQuestion(
                    question = "Bahan utama pembuatan tifa adalah?",
                    options = listOf("Kayu", "Bambu", "Perunggu", "Tanah liat"),
                    correctAnswer = "Kayu"
                )
            )
        )
    )
}
