package com.azimut.arapcakelimeogreniyorum.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.AltRoute
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AcUnit
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.Air
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Backpack
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.Bathroom
import androidx.compose.material.icons.rounded.Bed
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Chair
import androidx.compose.material.icons.rounded.Cloud
import androidx.compose.material.icons.rounded.DirectionsBus
import androidx.compose.material.icons.rounded.DoorFront
import androidx.compose.material.icons.rounded.Dry
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.FormatListNumbered
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.People
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.Soap
import androidx.compose.material.icons.rounded.TableRestaurant
import androidx.compose.material.icons.rounded.Thermostat
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material.icons.rounded.Wc
import androidx.compose.material.icons.rounded.Window
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.azimut.arapcakelimeogreniyorum.ui.theme.ArapcakelimeogreniyorumTheme
import com.azimut.arapcakelimeogreniyorum.ui.theme.EmeraldManuscript
import com.azimut.arapcakelimeogreniyorum.ui.theme.GoldAccent
import com.azimut.arapcakelimeogreniyorum.ui.theme.ManuscriptDeepBrown
import com.azimut.arapcakelimeogreniyorum.ui.theme.ParchmentBeige
import com.azimut.arapcakelimeogreniyorum.ui.theme.ParchmentContainer
import com.azimut.arapcakelimeogreniyorum.ui.theme.ParchmentGold
import com.azimut.arapcakelimeogreniyorum.ui.theme.ParchmentTextGold
import com.azimut.arapcakelimeogreniyorum.ui.theme.RubyManuscript
import kotlin.math.cos
import kotlin.math.sin

/**
 * Strips Arabic vowel diacritics (harakat/tashkeel) for reliable text matching.
 */
fun stripArabicDiacritics(text: String): String {
    return text.replace(Regex("[\\u064B-\\u0652\\u0670]"), "")
}

/**
 * Data representation for color flashcard items with their RGB value and metadata.
 */
data class FlashcardColorInfo(
    val nameTurkish: String,
    val nameArabic: String,
    val color: Color,
    val isWhiteOrLight: Boolean = false
)

/**
 * Identifies the target RGB color and metadata from item drawable key, arabic text, category, or turkish meaning.
 */
fun getFlashcardColorInfo(
    imageName: String?,
    arabicText: String,
    category: String?,
    turkishMeaning: String? = null
): FlashcardColorInfo? {
    val name = imageName?.lowercase() ?: ""
    val cat = category?.lowercase() ?: ""
    val arabic = arabicText.trim()
    val cleanArabic = stripArabicDiacritics(arabic)
    val turkish = turkishMeaning?.lowercase() ?: ""

    // 1. Kırmızı / Red (#D32F2F)
    if (name.contains("color_red") || name.contains("red") || name.contains("kirmizi") || name.contains("kırmızı") ||
        arabic.contains("أَحْمَر") || arabic.contains("حَمْرَاء") || cleanArabic.contains("احمر") || cleanArabic.contains("حمراء") ||
        turkish.contains("kırmızı") || turkish.contains("kirmizi")
    ) {
        return FlashcardColorInfo("Kırmızı", "أَحْمَر", Color(0xFFD32F2F))
    }

    // 2. Mavi / Blue (#1976D2)
    if (name.contains("color_blue") || name.contains("blue") || name.contains("mavi") ||
        arabic.contains("أَزْرَق") || arabic.contains("زَرْقَاء") || cleanArabic.contains("ازرق") || cleanArabic.contains("زرقاء") ||
        turkish.contains("mavi")
    ) {
        return FlashcardColorInfo("Mavi", "أَزْرَق", Color(0xFF1976D2))
    }

    // 3. Yeşil / Green (#388E3C)
    if (name.contains("color_green") || name.contains("green") || name.contains("yesil") || name.contains("yeşil") ||
        arabic.contains("أَخْضَر") || arabic.contains("خَضْرَاء") || cleanArabic.contains("اخضر") || cleanArabic.contains("خضراء") ||
        turkish.contains("yeşil") || turkish.contains("yesil")
    ) {
        return FlashcardColorInfo("Yeşil", "أَخْضَر", Color(0xFF388E3C))
    }

    // 4. Sarı / Yellow (#FBC02D)
    if (name.contains("color_yellow") || name.contains("yellow") || name.contains("sari") || name.contains("sarı") ||
        arabic.contains("أَصْفَر") || arabic.contains("صَفْرَاء") || cleanArabic.contains("اصفر") || cleanArabic.contains("صفراء") ||
        turkish.contains("sarı") || turkish.contains("sari")
    ) {
        return FlashcardColorInfo("Sarı", "أَصْفَر", Color(0xFFFBC02D), isWhiteOrLight = true)
    }

    // 5. Siyah / Black (#212121)
    if (name.contains("color_black") || name.contains("black") || name.contains("siyah") ||
        arabic.contains("أَسْوَد") || arabic.contains("سَوْدَاء") || cleanArabic.contains("اسود") || cleanArabic.contains("سوداء") ||
        turkish.contains("siyah")
    ) {
        return FlashcardColorInfo("Siyah", "أَسْوَد", Color(0xFF212121))
    }

    // 6. Beyaz / White (#FFFFFF) (with gold border)
    if (name.contains("color_white") || name.contains("white") || name.contains("beyaz") ||
        arabic.contains("أَبْيَض") || arabic.contains("بَيْضَاء") || cleanArabic.contains("ابيض") || cleanArabic.contains("بيضاء") ||
        turkish.contains("beyaz")
    ) {
        return FlashcardColorInfo("Beyaz", "أَبْيَض", Color(0xFFFFFFFF), isWhiteOrLight = true)
    }

    // 7. Kahverengi / Brown (#6D4C41)
    if (name.contains("color_brown") || name.contains("brown") || name.contains("kahverengi") ||
        arabic.contains("بُنِّيّ") || cleanArabic.contains("بني") ||
        turkish.contains("kahverengi")
    ) {
        return FlashcardColorInfo("Kahverengi", "بُنِّيّ", Color(0xFF6D4C41))
    }

    // 8. Turuncu / Orange (#F57C00)
    if (name.contains("color_orange") || name.contains("orange") || name.contains("turuncu") ||
        arabic.contains("بُرْتُقَالِيّ") || cleanArabic.contains("برتقالي") ||
        turkish.contains("turuncu")
    ) {
        return FlashcardColorInfo("Turuncu", "بُرْتُقَالِيّ", Color(0xFFF57C00))
    }

    // 9. Mor / Purple (#7B1FA2)
    if (name.contains("color_purple") || name.contains("purple") || name.contains("mor") ||
        arabic.contains("بَنَفْسَجِيّ") || cleanArabic.contains("بنفسجي") ||
        turkish.contains("mor")
    ) {
        return FlashcardColorInfo("Mor", "بَنَفْسَجِيّ", Color(0xFF7B1FA2))
    }

    // 10. Pembe / Pink (#E91E63)
    if (name.contains("color_pink") || name.contains("pink") || name.contains("pembe") ||
        arabic.contains("وَرْدِيّ") || cleanArabic.contains("وردي") ||
        turkish.contains("pembe")
    ) {
        return FlashcardColorInfo("Pembe", "وَرْدِيّ", Color(0xFFE91E63))
    }

    // If category explicitly says Renkler but color name wasn't mapped above
    if (cat.contains("renk") || name.contains("color")) {
        return FlashcardColorInfo(turkishMeaning ?: "Renk", arabicText, RubyManuscript)
    }

    return null
}

/**
 * Renders an artist paint palette / concentric circular swatch filled with the ACTUAL RGB COLOR.
 */
@Composable
fun ColorIllustration(
    colorInfo: FlashcardColorInfo,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(86.dp)
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val center = Offset(size.width / 2, size.height / 2)
                    val maxRadius = size.width / 2

                    // Outer 8-pointed star rosette motif
                    val starPath = Path()
                    val points = 8
                    val outerR = maxRadius - 2.dp.toPx()
                    val innerR = outerR * 0.85f
                    for (i in 0 until points * 2) {
                        val r = if (i % 2 == 0) outerR else innerR
                        val angle = Math.toRadians(i * 360.0 / (points * 2))
                        val x = (center.x + r * cos(angle)).toFloat()
                        val y = (center.y + r * sin(angle)).toFloat()
                        if (i == 0) starPath.moveTo(x, y) else starPath.lineTo(x, y)
                    }
                    starPath.close()

                    drawPath(starPath, color = ParchmentGold.copy(alpha = 0.35f))
                    drawPath(starPath, color = ParchmentGold, style = Stroke(width = 1.5.dp.toPx()))

                    // Outer ring of Palette Container
                    drawCircle(
                        color = ParchmentGold,
                        radius = maxRadius * 0.78f,
                        center = center
                    )

                    // Inner Parchment Gap
                    drawCircle(
                        color = Color(0xFFFBF8EE),
                        radius = maxRadius * 0.71f,
                        center = center
                    )

                    // Core Color Swatch filled with ACTUAL RGB COLOR
                    drawCircle(
                        color = colorInfo.color,
                        radius = maxRadius * 0.63f,
                        center = center
                    )

                    // Gold Border (prominent if white/light)
                    if (colorInfo.isWhiteOrLight) {
                        drawCircle(
                            color = ParchmentGold,
                            radius = maxRadius * 0.63f,
                            center = center,
                            style = Stroke(width = 2.5.dp.toPx())
                        )
                    } else {
                        drawCircle(
                            color = ParchmentGold.copy(alpha = 0.6f),
                            radius = maxRadius * 0.63f,
                            center = center,
                            style = Stroke(width = 1.2.dp.toPx())
                        )
                    }

                    // Decorative accent dots orbiting the swatch
                    val dotRadius = 3.5.dp.toPx()
                    val orbitR = maxRadius * 0.88f
                    val dotAngles = listOf(45, 135, 225, 315)
                    for (deg in dotAngles) {
                        val rad = Math.toRadians(deg.toDouble())
                        val dx = (center.x + orbitR * cos(rad)).toFloat()
                        val dy = (center.y + orbitR * sin(rad)).toFloat()
                        drawCircle(
                            color = ParchmentGold,
                            radius = dotRadius,
                            center = Offset(dx, dy)
                        )
                    }
                }

                // Swatch Palette icon inside
                Icon(
                    imageVector = Icons.Rounded.Palette,
                    contentDescription = colorInfo.nameTurkish,
                    tint = if (colorInfo.isWhiteOrLight) ManuscriptDeepBrown else Color.White.copy(alpha = 0.9f),
                    modifier = Modifier.size(26.dp)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Color Name tag inside illustration frame
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(ManuscriptDeepBrown)
                    .border(1.dp, ParchmentGold, RoundedCornerShape(10.dp))
                    .padding(horizontal = 10.dp, vertical = 3.dp)
            ) {
                Text(
                    text = "${colorInfo.nameArabic} • ${colorInfo.nameTurkish}",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = ParchmentTextGold
                )
            }
        }
    }
}

/**
 * Data representation for emotion flashcard items with their emoji and label metadata.
 */
data class FlashcardEmotionInfo(
    val nameTurkish: String,
    val nameArabic: String,
    val emoji: String,
    val key: String
)

/**
 * Data representation for animal flashcard items with their emoji and label metadata.
 */
data class FlashcardAnimalInfo(
    val nameTurkish: String,
    val nameArabic: String,
    val emoji: String,
    val key: String
)

/**
 * Data representation for profession flashcard items with their emoji and label metadata.
 */
data class FlashcardProfessionInfo(
    val nameTurkish: String,
    val nameArabic: String,
    val emoji: String,
    val key: String
)

/**
 * Identifies the emotion item and emoji from item drawable key, arabic text, category, or turkish meaning.
 */
fun getFlashcardEmotionInfo(
    imageName: String?,
    arabicText: String,
    category: String?,
    turkishMeaning: String? = null
): FlashcardEmotionInfo? {
    val name = imageName?.lowercase() ?: ""
    val cat = category?.lowercase() ?: ""
    val arabic = arabicText.trim()
    val cleanArabic = stripArabicDiacritics(arabic)
    val turkish = turkishMeaning?.lowercase() ?: ""

    // 1. Mutlu / Happy (😊)
    if (name.contains("emotion_happy") || name.contains("happy") || name.contains("mutlu") ||
        arabic.contains("سَعِيد") || cleanArabic.contains("سعيد") || turkish.contains("mutlu")
    ) {
        return FlashcardEmotionInfo("Mutlu", "سَعِيد", "😊", "happy")
    }

    // 2. Üzgün / Sad (😢)
    if (name.contains("emotion_sad") || name.contains("sad") || name.contains("uzgun") || name.contains("üzgün") ||
        arabic.contains("حَزِين") || cleanArabic.contains("حزين") || turkish.contains("üzgün") || turkish.contains("uzgun")
    ) {
        return FlashcardEmotionInfo("Üzgün", "حَزِين", "😢", "sad")
    }

    // 3. Yorgun / Tired (😫)
    if (name.contains("emotion_tired") || name.contains("tired") || name.contains("yorgun") ||
        arabic.contains("مُتْعَب") || cleanArabic.contains("متعب") || turkish.contains("yorgun")
    ) {
        return FlashcardEmotionInfo("Yorgun", "مُتْعَب", "😫", "tired")
    }

    // 4. Hasta / Sick (🤒)
    if (name.contains("emotion_sick") || name.contains("sick") || name.contains("hasta") ||
        arabic.contains("مَرِيض") || cleanArabic.contains("مريض") || turkish.contains("hasta")
    ) {
        return FlashcardEmotionInfo("Hasta", "مَرِيض", "🤒", "sick")
    }

    // 5. Kızgın / Öfkeli / Angry (😡)
    if (name.contains("emotion_angry") || name.contains("angry") || name.contains("kizgin") || name.contains("kızgın") || name.contains("öfkeli") || name.contains("ofkeli") ||
        arabic.contains("غَاضِب") || cleanArabic.contains("غاضب") || turkish.contains("kızgın") || turkish.contains("öfkeli")
    ) {
        return FlashcardEmotionInfo("Kızgın", "غَاضِب", "😡", "angry")
    }

    // 6. Şaşırmış / Surprised (😲)
    if (name.contains("emotion_surprised") || name.contains("surprised") || name.contains("sasirmis") || name.contains("şaşırmış") ||
        arabic.contains("مُتَفَاجِئ") || cleanArabic.contains("متفاجئ") || turkish.contains("şaşırmış") || turkish.contains("şaşırma")
    ) {
        return FlashcardEmotionInfo("Şaşırmış", "مُتَفَاجِئ", "😲", "surprised")
    }

    // 7. Korkmuş / Scared (😱)
    if (name.contains("emotion_scared") || name.contains("scared") || name.contains("afraid") || name.contains("korkmus") || name.contains("korkmuş") ||
        arabic.contains("خَائِف") || cleanArabic.contains("خائف") || turkish.contains("korkmuş") || turkish.contains("korku")
    ) {
        return FlashcardEmotionInfo("Korkmuş", "خَائِف", "😱", "scared")
    }

    // 8. Neşeli / Sevinçli / Joyful (😁)
    if (name.contains("emotion_joyful") || name.contains("joyful") || name.contains("neseli") || name.contains("neşeli") || name.contains("sevincli") || name.contains("sevinçli") ||
        arabic.contains("فَرَحَان") || cleanArabic.contains("فرحان") || turkish.contains("neşeli") || turkish.contains("sevinçli")
    ) {
        return FlashcardEmotionInfo("Neşeli", "فَرَحَان", "😁", "joyful")
    }

    // 9. Aşık / Sevgi dolu / Loving (😍)
    if (name.contains("emotion_loving") || name.contains("loving") || name.contains("asik") || name.contains("aşık") || name.contains("sevgi") ||
        arabic.contains("مُحِبّ") || cleanArabic.contains("محب") || turkish.contains("aşık") || turkish.contains("sevgi")
    ) {
        return FlashcardEmotionInfo("Aşık", "مُحِبّ", "😍", "loving")
    }

    // 10. Cesur / Brave (🦁)
    if (name.contains("emotion_brave") || name.contains("brave") || name.contains("cesur") ||
        arabic.contains("شُجَاع") || cleanArabic.contains("شجاع") || turkish.contains("cesur")
    ) {
        return FlashcardEmotionInfo("Cesur", "شُجَاع", "🦁", "brave")
    }

    // 11. Büyük / Big (🐘)
    if (name.contains("emotion_big") || name.contains("big") || name.contains("buyuk") || name.contains("büyük") ||
        arabic.contains("كَبِير") || cleanArabic.contains("كبير") || turkish.contains("büyük")
    ) {
        return FlashcardEmotionInfo("Büyük", "كَبِير", "🐘", "big")
    }

    // 12. Küçük / Small (🐥)
    if (name.contains("emotion_small") || name.contains("small") || name.contains("kucuk") || name.contains("küçük") ||
        arabic.contains("صَغِير") || cleanArabic.contains("صغير") || turkish.contains("küçük")
    ) {
        return FlashcardEmotionInfo("Küçük", "صَغِير", "🐥", "small")
    }

    // 13. Güzel / Beautiful (✨)
    if (name.contains("emotion_beautiful") || name.contains("beautiful") || name.contains("guzel") || name.contains("güzel") ||
        arabic.contains("جَمِيل") || cleanArabic.contains("جميل") || turkish.contains("güzel")
    ) {
        return FlashcardEmotionInfo("Güzel", "جَمِيل", "✨", "beautiful")
    }

    // 14. Zor / Hard (🧩)
    if (name.contains("emotion_hard") || name.contains("hard") || name.contains("difficult") || name.contains("zor") ||
        arabic.contains("صَعْب") || cleanArabic.contains("صعب") || turkish.contains("zor")
    ) {
        return FlashcardEmotionInfo("Zor", "صَعْب", "🧩", "hard")
    }

    // 15. Kolay / Easy (👌)
    if (name.contains("emotion_easy") || name.contains("easy") || name.contains("kolay") ||
        arabic.contains("سَهْل") || cleanArabic.contains("سهل") || turkish.contains("kolay")
    ) {
        return FlashcardEmotionInfo("Kolay", "سَهْل", "👌", "easy")
    }

    // 16. Yeni / New (🎁)
    if (name.contains("emotion_new") || name.contains("new") || name.contains("yeni") ||
        arabic.contains("جَدِيد") || cleanArabic.contains("جديد") || turkish.contains("yeni")
    ) {
        return FlashcardEmotionInfo("Yeni", "جَدِيد", "🎁", "new")
    }

    // 17. Eski / Old (📜)
    if (name.contains("emotion_old") || name.contains("old") || name.contains("eski") ||
        arabic.contains("قَدِيم") || cleanArabic.contains("قديم") || turkish.contains("eski")
    ) {
        return FlashcardEmotionInfo("Eski", "قَدِيم", "📜", "old")
    }

    // If category is "Sıfatlar & Duygular" or image matches emotion
    if (cat.contains("sıfat") || cat.contains("duygu") || name.contains("emotion")) {
        return FlashcardEmotionInfo(
            nameTurkish = turkishMeaning ?: "Duygu",
            nameArabic = arabicText,
            emoji = "😊",
            key = "emotion_default"
        )
    }

    return null
}

/**
 * Identifies the animal item and emoji from item drawable key, arabic text, category, or turkish meaning.
 */
fun getFlashcardAnimalInfo(
    imageName: String?,
    arabicText: String,
    category: String?,
    turkishMeaning: String? = null
): FlashcardAnimalInfo? {
    val name = imageName?.lowercase() ?: ""
    val cat = category?.lowercase() ?: ""
    val arabic = arabicText.trim()
    val cleanArabic = stripArabicDiacritics(arabic)
    val turkish = turkishMeaning?.lowercase() ?: ""

    // 1. Aslan / Lion (🦁)
    if (name.contains("animal_lion") || name.contains("ic_lion") || name.contains("lion") || name.contains("aslan") ||
        arabic.contains("أَسَد") || cleanArabic.contains("أسد") || cleanArabic.contains("اسد") || turkish.contains("aslan")
    ) {
        return FlashcardAnimalInfo("Aslan", "أَسَد", "🦁", "animal_lion")
    }

    // 2. Kedi / Cat (🐱)
    if (name.contains("animal_cat") || name.contains("ic_cat") || name.contains("cat") || name.contains("kedi") ||
        arabic.contains("قِطّ") || cleanArabic.contains("قط") || turkish.contains("kedi")
    ) {
        return FlashcardAnimalInfo("Kedi", "قِطّ", "🐱", "animal_cat")
    }

    // 3. Köpek / Dog (🐶)
    if (name.contains("animal_dog") || name.contains("ic_dog") || name.contains("dog") || name.contains("kopek") || name.contains("köpek") ||
        arabic.contains("كَلْب") || cleanArabic.contains("كلب") || turkish.contains("köpek") || turkish.contains("kopek")
    ) {
        return FlashcardAnimalInfo("Köpek", "كَلْب", "🐶", "animal_dog")
    }

    // 4. Deve / Camel (🐪)
    if (name.contains("animal_camel") || name.contains("ic_camel") || name.contains("camel") || name.contains("deve") ||
        arabic.contains("جَمَل") || cleanArabic.contains("جمل") || turkish.contains("deve")
    ) {
        return FlashcardAnimalInfo("Deve", "جَمَل", "🐪", "animal_camel")
    }

    // 5. Kuş / Bird (🐦)
    if (name.contains("animal_bird") || name.contains("ic_bird") || name.contains("bird") || name.contains("kus") || name.contains("kuş") ||
        arabic.contains("طَائِر") || cleanArabic.contains("طائر") || turkish.contains("kuş") || turkish.contains("kus")
    ) {
        return FlashcardAnimalInfo("Kuş", "طَائِر", "🐦", "animal_bird")
    }

    // 6. Balık / Fish (🐟)
    if (name.contains("animal_fish") || name.contains("ic_fish") || name.contains("fish") || name.contains("balik") || name.contains("balık") ||
        arabic.contains("سَمَك") || arabic.contains("سمك") || turkish.contains("balık") || turkish.contains("balik")
    ) {
        return FlashcardAnimalInfo("Balık", "سَمَك", "🐟", "animal_fish")
    }

    // 7. Fil / Elephant (🐘)
    if (name.contains("animal_elephant") || name.contains("ic_elephant") || name.contains("elephant") || name.contains("fil") ||
        arabic.contains("فِيل") || arabic.contains("فيل") || turkish.contains("fil")
    ) {
        return FlashcardAnimalInfo("Fil", "فِيل", "🐘", "animal_elephant")
    }

    // 8. At / Horse (🐴)
    if (name.contains("animal_horse") || name.contains("ic_horse") || name.contains("horse") || name == "at" || name.contains("animal_at") ||
        arabic.contains("حِصَان") || arabic.contains("حصان") || turkish == "at" || turkish.contains("at ") || turkish.contains(" horse")
    ) {
        return FlashcardAnimalInfo("At", "حِصَان", "🐴", "animal_horse")
    }

    // 9. Tavşan / Rabbit (🐰)
    if (name.contains("animal_rabbit") || name.contains("rabbit") || name.contains("tavsan") || name.contains("tavşan") ||
        arabic.contains("أَرْنَب") || arabic.contains("ارنب") || turkish.contains("tavşan") || turkish.contains("tavsan")
    ) {
        return FlashcardAnimalInfo("Tavşan", "أَرْنَب", "🐰", "animal_rabbit")
    }

    // 10. Koyun / Sheep (🐑)
    if (name.contains("animal_sheep") || name.contains("sheep") || name.contains("koyun") ||
        arabic.contains("خَرُوف") || arabic.contains("خروف") || turkish.contains("koyun")
    ) {
        return FlashcardAnimalInfo("Koyun", "خَرُوف", "🐑", "animal_sheep")
    }

    // 11. İnek / Cow (🐮)
    if (name.contains("animal_cow") || name.contains("cow") || name.contains("inek") ||
        arabic.contains("بَقَرَة") || arabic.contains("بقرة") || turkish.contains("inek")
    ) {
        return FlashcardAnimalInfo("İnek", "بَقَرَة", "🐮", "animal_cow")
    }

    // If category is "Hayvanlar" or image matches animal
    if (cat.contains("hayvan") || name.contains("animal")) {
        return FlashcardAnimalInfo(
            nameTurkish = turkishMeaning ?: "Hayvan",
            nameArabic = arabicText,
            emoji = "🐾",
            key = "animal_default"
        )
    }

    return null
}

/**
 * Identifies the profession item and emoji from item drawable key, arabic text, category, or turkish meaning.
 */
fun getFlashcardProfessionInfo(
    imageName: String?,
    arabicText: String,
    category: String?,
    turkishMeaning: String? = null
): FlashcardProfessionInfo? {
    val name = imageName?.lowercase() ?: ""
    val cat = category?.lowercase() ?: ""
    val arabic = arabicText.trim()
    val turkish = turkishMeaning?.lowercase() ?: ""

    // 1. Doktor / Doctor (👨‍⚕️)
    if (name.contains("profession_doctor") || name.contains("doctor") || name.contains("doktor") ||
        arabic.contains("طَبِيب") || arabic.contains("طبيب") || turkish.contains("doktor")
    ) {
        return FlashcardProfessionInfo("Doktor", "طَبِيب", "👨‍⚕️", "profession_doctor")
    }

    // 2. Mühendis / Engineer (👨‍💻)
    if (name.contains("profession_engineer") || name.contains("engineer") || name.contains("muhendis") || name.contains("mühendis") ||
        arabic.contains("مُهَنْدِس") || arabic.contains("مهندس") || turkish.contains("mühendis") || turkish.contains("muhendis")
    ) {
        return FlashcardProfessionInfo("Mühendis", "مُهَنْدِس", "👨‍💻", "profession_engineer")
    }

    // 3. Öğretmen / Teacher (👨‍🏫)
    if (name.contains("profession_teacher") || name.contains("teacher") || name.contains("ogretmen") || name.contains("öğretmen") ||
        arabic.contains("مُعَلِّم") || arabic.contains("معلم") || turkish.contains("öğretmen") || turkish.contains("ogretmen")
    ) {
        return FlashcardProfessionInfo("Öğretmen", "مُعَلِّم", "👨‍🏫", "profession_teacher")
    }

    // 4. Polis / Police (👮)
    if (name.contains("profession_police") || name.contains("police") || name.contains("polis") ||
        arabic.contains("شُرْطِيّ") || arabic.contains("شرطي") || turkish.contains("polis")
    ) {
        return FlashcardProfessionInfo("Polis", "شُرْطِيّ", "👮", "profession_police")
    }

    // 5. Avukat / Lawyer (👨‍⚖️)
    if (name.contains("profession_lawyer") || name.contains("lawyer") || name.contains("avukat") ||
        arabic.contains("مُحَامٍ") || arabic.contains("محام") || turkish.contains("avukat")
    ) {
        return FlashcardProfessionInfo("Avukat", "مُحَامٍ", "👨‍⚖️", "profession_lawyer")
    }

    // 6. Aşçı / Chef (👨‍🍳)
    if (name.contains("profession_chef") || name.contains("chef") || name.contains("asci") || name.contains("aşçı") ||
        arabic.contains("طَبَّاخ") || arabic.contains("طباخ") || turkish.contains("aşçı") || turkish.contains("asci")
    ) {
        return FlashcardProfessionInfo("Aşçı", "طَبَّاخ", "👨‍🍳", "profession_chef")
    }

    // 7. Öğrenci / Student (🧑‍🎓)
    if (name.contains("profession_student") || name.contains("student") || name.contains("ogrenci") || name.contains("öğrenci") ||
        arabic.contains("طَالِب") || arabic.contains("طالب") || turkish.contains("öğrenci") || turkish.contains("ogrenci")
    ) {
        return FlashcardProfessionInfo("Öğrenci", "طَالِب", "🧑‍🎓", "profession_student")
    }

    // 8. Tüccar / Merchant (👨‍💼)
    if (name.contains("profession_merchant") || name.contains("merchant") || name.contains("tuccar") || name.contains("tüccar") ||
        arabic.contains("تَاجِر") || arabic.contains("تاجر") || turkish.contains("tüccar") || turkish.contains("tuccar")
    ) {
        return FlashcardProfessionInfo("Tüccar", "تَاجِر", "👨‍💼", "profession_merchant")
    }

    // If category is "Meslekler" or image matches profession
    if (cat.contains("meslek") || name.contains("profession")) {
        return FlashcardProfessionInfo(
            nameTurkish = turkishMeaning ?: "Meslek",
            nameArabic = arabicText,
            emoji = "💼",
            key = "profession_default"
        )
    }

    return null
}

data class FlashcardBadgeInfo(
    val nameTurkish: String,
    val nameArabic: String,
    val emoji: String,
    val key: String
)

fun getFlashcardBodyInfo(
    imageName: String?,
    arabicText: String,
    category: String?,
    turkishMeaning: String?
): FlashcardBadgeInfo? {
    val cat = category?.lowercase() ?: ""
    val name = imageName?.lowercase() ?: ""
    val tr = turkishMeaning?.lowercase() ?: ""

    val isCategoryMatch = cat.contains("vücud") || cat.contains("sağlık") || cat.contains("body") || cat.contains("health")
    val isKeyMatch = name.startsWith("body_") || name.contains("head") || name.contains("eye") ||
            name.contains("ear") || name.contains("nose") || name.contains("mouth") ||
            name.contains("hand") || name.contains("foot") || name.contains("heart")
    val isWordMatch = arabicText.contains("رَأْس") || arabicText.contains("عَيْن") ||
            arabicText.contains("أُذُن") || arabicText.contains("أَنْف") ||
            arabicText.contains("فَم") || arabicText.contains("يَد") ||
            arabicText.contains("رِجْل") || arabicText.contains("قَلْب") ||
            arabicText.contains("أَلَم") || arabicText.contains("دَوَاء") ||
            arabicText.contains("شِفَاء") || tr.contains("baş") || tr.contains("kafa") ||
            tr.contains("göz") || tr.contains("kulak") || tr.contains("burun") ||
            tr.contains("ağız") || tr == "el" || tr.contains("ayak") ||
            tr.contains("kalp") || tr.contains("ağrı") || tr.contains("ilaç") ||
            tr.contains("şifa")

    if (!isCategoryMatch && !isKeyMatch && !isWordMatch) return null

    val emoji = when {
        arabicText.contains("رَأْس") || tr.contains("baş") || tr.contains("kafa") || name.contains("head") -> "🧠"
        arabicText.contains("عَيْن") || tr.contains("göz") || name.contains("eye") -> "👁️"
        arabicText.contains("أُذُن") || tr.contains("kulak") || name.contains("ear") -> "👂"
        arabicText.contains("أَنْف") || tr.contains("burun") || name.contains("nose") -> "👃"
        arabicText.contains("فَم") || tr.contains("ağız") || name.contains("mouth") -> "👄"
        arabicText.contains("يَد") || tr == "el" || name.contains("hand") -> "✋"
        arabicText.contains("رِجْل") || tr.contains("ayak") || name.contains("foot") -> "🦶"
        arabicText.contains("قَلْب") || tr.contains("kalp") || name.contains("heart") -> "❤️"
        arabicText.contains("أَلَم") || tr.contains("ağrı") || name.contains("pain") -> "🤕"
        arabicText.contains("دَوَاء") || tr.contains("ilaç") || name.contains("medicine") -> "💊"
        arabicText.contains("شِفَاء") || tr.contains("şifa") || name.contains("healing") -> "✨"
        else -> "🩺"
    }

    return FlashcardBadgeInfo(
        nameTurkish = turkishMeaning ?: "Vücut & Sağlık",
        nameArabic = arabicText,
        emoji = emoji,
        key = "body_item"
    )
}

fun getFlashcardPlaceInfo(
    imageName: String?,
    arabicText: String,
    category: String?,
    turkishMeaning: String?
): FlashcardBadgeInfo? {
    val cat = category?.lowercase() ?: ""
    val name = imageName?.lowercase() ?: ""
    val tr = turkishMeaning?.lowercase() ?: ""

    val isCategoryMatch = cat.contains("mekan") || cat.contains("tesis") || cat.contains("place") || cat.contains("facility")
    val isKeyMatch = name.startsWith("place_")
    val isWordMatch = arabicText.contains("مُسْتَشْفَى") || arabicText.contains("صَيْدَلِيَّة") ||
            arabicText.contains("مَصْرِف") || arabicText.contains("بَنْك") ||
            (arabicText.contains("مَطْعَم") && !cat.contains("alışveriş")) ||
            (arabicText.contains("فُنْدُق") && !cat.contains("ulaşım")) ||
            (arabicText.contains("مَطَار") && !cat.contains("ulaşım")) ||
            (arabicText.contains("مَكْتَبَة") && !cat.contains("okul")) ||
            tr.contains("hastane") || tr.contains("eczane") || tr.contains("banka") ||
            tr.contains("kütüphane") || tr.contains("havalimanı") || tr.contains("otel")

    if (!isCategoryMatch && !isKeyMatch && !isWordMatch) return null

    val emoji = when {
        arabicText.contains("مُسْتَشْفَى") || tr.contains("hastane") || name.contains("hospital") -> "🏥"
        arabicText.contains("صَيْدَلِيَّة") || tr.contains("eczane") || name.contains("pharmacy") -> "💊"
        arabicText.contains("بَنْك") || arabicText.contains("مَصْرِف") || tr.contains("banka") || name.contains("bank") -> "🏦"
        arabicText.contains("مَطْعَم") || tr.contains("restoran") || name.contains("restaurant") -> "🍽️"
        arabicText.contains("فُنْدُق") || tr.contains("otel") || name.contains("hotel") -> "🏨"
        arabicText.contains("مَطَار") || tr.contains("havalimanı") || name.contains("airport") -> "✈️"
        arabicText.contains("مَكْتَبَة") || tr.contains("kütüphane") || name.contains("library") -> "📚"
        arabicText.contains("سُوق") || tr.contains("pazar") || tr.contains("çarşı") || name.contains("bazaar") -> "🏪"
        else -> "🏛️"
    }

    return FlashcardBadgeInfo(
        nameTurkish = turkishMeaning ?: "Mekanlar & Tesisler",
        nameArabic = arabicText,
        emoji = emoji,
        key = "place_item"
    )
}

fun getFlashcardFoodInfo(
    imageName: String?,
    arabicText: String,
    category: String?,
    turkishMeaning: String?
): FlashcardBadgeInfo? {
    val cat = category?.lowercase() ?: ""
    val name = imageName?.lowercase() ?: ""
    val tr = turkishMeaning?.lowercase() ?: ""

    val isCategoryMatch = cat.contains("mutfak") || cat.contains("yiyecek") || cat.contains("food") || cat.contains("drink")
    val isKeyMatch = name.startsWith("food_")
    val isWordMatch = arabicText.contains("تُفَّاح") || arabicText.contains("مَوْز") ||
            arabicText.contains("بُرْتُقَال") || arabicText.contains("عِنَب") ||
            arabicText.contains("تَمْر") || arabicText.contains("لَحْم") ||
            arabicText.contains("دَجَاج") || arabicText.contains("أَرُزّ") ||
            arabicText.contains("جُبْن") || arabicText.contains("حَلِيب") ||
            arabicText.contains("حَسَاء") || tr.contains("elma") || tr.contains("muz") ||
            tr.contains("portakal") || tr.contains("üzüm") || tr.contains("hurma") ||
            tr.contains("tavuk") || tr.contains("pirinç") || tr.contains("pilav") ||
            tr.contains("peynir") || tr.contains("süt") || tr.contains("çorba")

    if (!isCategoryMatch && !isKeyMatch && !isWordMatch) return null

    val emoji = when {
        arabicText.contains("تُفَّاح") || tr.contains("elma") || name.contains("apple") -> "🍎"
        arabicText.contains("مَوْز") || tr.contains("muz") || name.contains("banana") -> "🍌"
        arabicText.contains("بُرْتُقَال") || tr.contains("portakal") || name.contains("orange") -> "🍊"
        arabicText.contains("عِنَب") || tr.contains("üzüm") || name.contains("grape") -> "🍇"
        arabicText.contains("تَمْر") || tr.contains("hurma") || name.contains("date") -> "🌴"
        arabicText.contains("لَحْم") || tr.contains("et") || name.contains("meat") -> "🥩"
        arabicText.contains("دَجَاج") || tr.contains("tavuk") || name.contains("chicken") -> "🍗"
        arabicText.contains("أَرُزّ") || tr.contains("pirinç") || tr.contains("pilav") || name.contains("rice") -> "🍚"
        arabicText.contains("جُبْن") || tr.contains("peynir") || name.contains("cheese") -> "🧀"
        arabicText.contains("حَلِيب") || tr.contains("süt") || name.contains("milk") -> "🥛"
        arabicText.contains("حَسَاء") || tr.contains("çorba") || name.contains("soup") -> "🥣"
        else -> "🍲"
    }

    return FlashcardBadgeInfo(
        nameTurkish = turkishMeaning ?: "Mutfak & Yiyecekler",
        nameArabic = arabicText,
        emoji = emoji,
        key = "food_item"
    )
}

fun getFlashcardClothesInfo(
    imageName: String?,
    arabicText: String,
    category: String?,
    turkishMeaning: String?
): FlashcardBadgeInfo? {
    val cat = category?.lowercase() ?: ""
    val name = imageName?.lowercase() ?: ""
    val tr = turkishMeaning?.lowercase() ?: ""

    val isCategoryMatch = cat.contains("giysi") || cat.contains("kıyafet") || cat.contains("clothes") || cat.contains("apparel")
    val isKeyMatch = name.startsWith("clothes_")
    val isWordMatch = arabicText.contains("مَلابِس") || arabicText.contains("قَمِيص") ||
            arabicText.contains("بَنْطَلُون") || arabicText.contains("حِذَاء") ||
            arabicText.contains("جَوْرَب") || arabicText.contains("قُبَّعَة") ||
            arabicText.contains("سِتْرَة") || arabicText.contains("حِجَاب") ||
            tr.contains("elbise") || tr.contains("gömlek") || tr.contains("pantolon") ||
            tr.contains("ayakkabı") || tr.contains("çorap") || tr.contains("şapka") ||
            tr.contains("ceket") || tr.contains("başörtüsü")

    if (!isCategoryMatch && !isKeyMatch && !isWordMatch) return null

    val emoji = when {
        arabicText.contains("مَلابِس") || tr.contains("elbise") || name.contains("dress") -> "👗"
        arabicText.contains("قَمِيص") || tr.contains("gömlek") || name.contains("shirt") -> "👔"
        arabicText.contains("بَنْطَلُون") || tr.contains("pantolon") || name.contains("pants") -> "👖"
        arabicText.contains("حِذَاء") || tr.contains("ayakkabı") || name.contains("shoes") -> "👟"
        arabicText.contains("جَوْرَب") || tr.contains("çorap") || name.contains("socks") -> "🧦"
        arabicText.contains("قُبَّعَة") || tr.contains("şapka") || name.contains("hat") -> "👒"
        arabicText.contains("سِتْرَة") || tr.contains("ceket") || name.contains("jacket") -> "🧥"
        arabicText.contains("حِجَاب") || tr.contains("başörtüsü") || name.contains("hijab") -> "🧕"
        else -> "👔"
    }

    return FlashcardBadgeInfo(
        nameTurkish = turkishMeaning ?: "Giysiler & Kıyafetler",
        nameArabic = arabicText,
        emoji = emoji,
        key = "clothes_item"
    )
}

fun getFlashcardNatureInfo(
    imageName: String?,
    arabicText: String,
    category: String?,
    turkishMeaning: String?
): FlashcardBadgeInfo? {
    val cat = category?.lowercase() ?: ""
    val name = imageName?.lowercase() ?: ""
    val tr = turkishMeaning?.lowercase() ?: ""

    val isCategoryMatch = cat.contains("doğa") || cat.contains("coğrafya") || cat.contains("nature") || cat.contains("geography")
    val isKeyMatch = name.startsWith("nature_")
    val isWordMatch = arabicText.contains("بَحْر") || arabicText.contains("نَهْر") ||
            arabicText.contains("جَبَل") || arabicText.contains("غَابَة") ||
            (arabicText.contains("سَمَاء") && !cat.contains("hava")) ||
            arabicText.contains("أَرْض") || arabicText.contains("نَجْم") ||
            arabicText.contains("قَمَر") || tr.contains("deniz") || tr.contains("nehir") ||
            tr.contains("dağ") || tr.contains("orman") || tr.contains("gökyüzü") ||
            tr.contains("toprak") || tr.contains("yıldız") || tr.contains("ay")

    if (!isCategoryMatch && !isKeyMatch && !isWordMatch) return null

    val emoji = when {
        arabicText.contains("بَحْر") || tr.contains("deniz") || name.contains("sea") -> "🌊"
        arabicText.contains("نَهْر") || tr.contains("nehir") || name.contains("river") -> "🏞️"
        arabicText.contains("جَبَل") || tr.contains("dağ") || name.contains("mountain") -> "⛰️"
        arabicText.contains("غَابَة") || tr.contains("orman") || name.contains("forest") -> "🌲"
        arabicText.contains("سَمَاء") || tr.contains("gökyüzü") || name.contains("sky") -> "🌌"
        arabicText.contains("أَرْض") || tr.contains("toprak") || name.contains("earth") -> "🌱"
        arabicText.contains("نَجْم") || tr.contains("yıldız") || name.contains("star") -> "🌟"
        arabicText.contains("قَمَر") || tr == "ay" || name.contains("moon") -> "🌙"
        arabicText.contains("شَمْس") || tr.contains("güneş") || name.contains("sun") -> "☀️"
        else -> "🌿"
    }

    return FlashcardBadgeInfo(
        nameTurkish = turkishMeaning ?: "Doğa & Coğrafya",
        nameArabic = arabicText,
        emoji = emoji,
        key = "nature_item"
    )
}

fun getFlashcardVerbInfo(
    imageName: String?,
    arabicText: String,
    category: String?,
    turkishMeaning: String?
): FlashcardBadgeInfo? {
    val cat = category?.lowercase() ?: ""
    val name = imageName?.lowercase() ?: ""
    val tr = turkishMeaning?.lowercase() ?: ""

    val isCategoryMatch = cat.contains("fiil") || cat.contains("verb")
    val isKeyMatch = name.startsWith("verb_")
    val isWordMatch = arabicText.contains("ذَهَبَ") || arabicText.contains("جَاءَ") ||
            arabicText.contains("أَكَلَ") || arabicText.contains("شَرِبَ") ||
            (arabicText.contains("قَرَأَ") && !cat.contains("okul")) ||
            (arabicText.contains("كَتَبَ") && !cat.contains("okul")) ||
            arabicText.contains("رَأَى") || arabicText.contains("تَكَلَّمَ") ||
            arabicText.contains("فَهِمَ") || arabicText.contains("عَمِلَ") ||
            tr.contains("gitmek") || tr.contains("gelmek") || tr.contains("yemek") ||
            tr.contains("içmek") || tr.contains("okumak") || tr.contains("yazmak") ||
            tr.contains("görmek") || tr.contains("konuşmak") || tr.contains("anlamak") ||
            tr.contains("yapmak")

    if (!isCategoryMatch && !isKeyMatch && !isWordMatch) return null

    val emoji = when {
        arabicText.contains("ذَهَبَ") || tr.contains("gitmek") || name.contains("go") -> "🚶‍♂️"
        arabicText.contains("جَاءَ") || tr.contains("gelmek") || name.contains("come") -> "🏃‍♂️"
        arabicText.contains("أَكَلَ") || tr.contains("yemek") || name.contains("eat") -> "🍽️"
        arabicText.contains("شَرِبَ") || tr.contains("içmek") || name.contains("drink") -> "🥤"
        arabicText.contains("قَرَأَ") || tr.contains("okumak") || name.contains("read") -> "📖"
        arabicText.contains("كَتَبَ") || tr.contains("yazmak") || name.contains("write") -> "✍️"
        arabicText.contains("رَأَى") || tr.contains("görmek") || name.contains("see") -> "👁️"
        arabicText.contains("تَكَلَّمَ") || tr.contains("konuşmak") || name.contains("speak") -> "🗣️"
        arabicText.contains("فَهِمَ") || tr.contains("anlamak") || name.contains("understand") -> "💡"
        arabicText.contains("عَمِلَ") || tr.contains("yapmak") || name.contains("do") -> "🛠️"
        else -> "⚡"
    }

    return FlashcardBadgeInfo(
        nameTurkish = turkishMeaning ?: "Sık Kullanılan Fiiller",
        nameArabic = arabicText,
        emoji = emoji,
        key = "verb_item"
    )
}

fun getFlashcardSeasonInfo(
    imageName: String?,
    arabicText: String,
    category: String?,
    turkishMeaning: String?
): FlashcardBadgeInfo? {
    val cat = category?.lowercase() ?: ""
    val name = imageName?.lowercase() ?: ""
    val tr = turkishMeaning?.lowercase() ?: ""

    val isCategoryMatch = cat.contains("mevsim") || cat.contains("season")
    val isKeyMatch = name.startsWith("season_")
    val isWordMatch = arabicText.contains("الرَّبِيع") || arabicText.contains("الصَّيْف") ||
            arabicText.contains("الخَرِيف") || arabicText.contains("الشِّتَاء") ||
            tr.contains("ilkbahar") || tr.contains("yaz") || tr.contains("sonbahar") ||
            tr.contains("kış")

    if (!isCategoryMatch && !isKeyMatch && !isWordMatch) return null

    val emoji = when {
        arabicText.contains("الرَّبِيع") || tr.contains("ilkbahar") || name.contains("spring") -> "🌸"
        arabicText.contains("الصَّيْف") || tr.contains("yaz") || name.contains("summer") -> "☀️"
        arabicText.contains("الخَرِيف") || tr.contains("sonbahar") || name.contains("autumn") -> "🍂"
        arabicText.contains("الشِّتَاء") || tr.contains("kış") || name.contains("winter") -> "❄️"
        else -> "🗓️"
    }

    return FlashcardBadgeInfo(
        nameTurkish = turkishMeaning ?: "Mevsimler",
        nameArabic = arabicText,
        emoji = emoji,
        key = "season_item"
    )
}

/**
 * Shared Composable for manuscript gold rosette badge with centered emoji, orbiting accent dots, and Arabic/Turkish label pill.
 */
@Composable
fun ManuscriptRosetteBadgeIllustration(
    emoji: String,
    nameArabic: String,
    nameTurkish: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(86.dp)
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val center = Offset(size.width / 2, size.height / 2)
                    val maxRadius = size.width / 2

                    // Outer 12-pointed star rosette motif for manuscript look
                    val starPath = Path()
                    val points = 12
                    val outerR = maxRadius - 2.dp.toPx()
                    val innerR = outerR * 0.86f
                    for (i in 0 until points * 2) {
                        val r = if (i % 2 == 0) outerR else innerR
                        val angle = Math.toRadians(i * 360.0 / (points * 2))
                        val x = (center.x + r * cos(angle)).toFloat()
                        val y = (center.y + r * sin(angle)).toFloat()
                        if (i == 0) starPath.moveTo(x, y) else starPath.lineTo(x, y)
                    }
                    starPath.close()

                    // Rosette fill & ornate gold outline
                    drawPath(starPath, color = ParchmentGold.copy(alpha = 0.35f))
                    drawPath(starPath, color = ParchmentGold, style = Stroke(width = 1.8.dp.toPx()))

                    // Outer Ring of Rosette Badge
                    drawCircle(
                        color = ParchmentGold,
                        radius = maxRadius * 0.78f,
                        center = center
                    )

                    // Inner Parchment Background
                    drawCircle(
                        color = Color(0xFFFBF8EE),
                        radius = maxRadius * 0.71f,
                        center = center
                    )

                    // Core Badge Center Circle
                    drawCircle(
                        color = ParchmentContainer,
                        radius = maxRadius * 0.63f,
                        center = center
                    )

                    // Concentric ornate gold border ring surrounding central emoji
                    drawCircle(
                        color = ParchmentGold,
                        radius = maxRadius * 0.63f,
                        center = center,
                        style = Stroke(width = 1.8.dp.toPx())
                    )

                    // Orbiting decorative gold accent dots
                    val dotRadius = 3.dp.toPx()
                    val orbitR = maxRadius * 0.88f
                    val dotAngles = listOf(0, 60, 120, 180, 240, 300)
                    for (deg in dotAngles) {
                        val rad = Math.toRadians(deg.toDouble())
                        val dx = (center.x + orbitR * cos(rad)).toFloat()
                        val dy = (center.y + orbitR * sin(rad)).toFloat()
                        drawCircle(
                            color = GoldAccent,
                            radius = dotRadius,
                            center = Offset(dx, dy)
                        )
                    }
                }

                // Large Centered High-Contrast Emoji
                Text(
                    text = emoji,
                    fontSize = 38.sp,
                    modifier = Modifier.semantics {
                        contentDescription = if (nameTurkish.isNotEmpty()) nameTurkish else nameArabic
                    }
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Ornate Pill Badge showing Arabic & Turkish label
            val labelText = when {
                nameArabic.isNotEmpty() && nameTurkish.isNotEmpty() -> "$nameArabic • $nameTurkish"
                nameArabic.isNotEmpty() -> nameArabic
                else -> nameTurkish
            }
            if (labelText.isNotEmpty()) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(ManuscriptDeepBrown)
                        .border(1.dp, ParchmentGold, RoundedCornerShape(10.dp))
                        .padding(horizontal = 10.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = labelText,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = ParchmentTextGold
                    )
                }
            }
        }
    }
}

/**
 * Renders an emotion card illustration featuring a manuscript rosette badge with a large centered emoji,
 * surrounded by an ornate gold ring and a pill badge showing the emoji label.
 */
@Composable
fun EmotionIllustration(
    emotionInfo: FlashcardEmotionInfo,
    modifier: Modifier = Modifier
) {
    ManuscriptRosetteBadgeIllustration(
        emoji = emotionInfo.emoji,
        nameArabic = emotionInfo.nameArabic,
        nameTurkish = emotionInfo.nameTurkish,
        modifier = modifier
    )
}

/**
 * Renders an animal card illustration featuring a manuscript rosette badge with a large centered emoji,
 * surrounded by an ornate gold ring and a pill badge showing the animal label.
 */
@Composable
fun AnimalIllustration(
    animalInfo: FlashcardAnimalInfo,
    modifier: Modifier = Modifier
) {
    ManuscriptRosetteBadgeIllustration(
        emoji = animalInfo.emoji,
        nameArabic = animalInfo.nameArabic,
        nameTurkish = animalInfo.nameTurkish,
        modifier = modifier
    )
}

/**
 * Overload for rendering an animal card illustration with direct label and emoji.
 */
@Composable
fun AnimalIllustration(
    arabicLabel: String,
    emojiSymbol: String,
    modifier: Modifier = Modifier
) {
    ManuscriptRosetteBadgeIllustration(
        emoji = emojiSymbol,
        nameArabic = arabicLabel,
        nameTurkish = "",
        modifier = modifier
    )
}

/**
 * Renders a profession card illustration featuring a manuscript rosette badge with a large centered emoji,
 * surrounded by an ornate gold ring and a pill badge showing the profession label.
 */
@Composable
fun ProfessionIllustration(
    professionInfo: FlashcardProfessionInfo,
    modifier: Modifier = Modifier
) {
    ManuscriptRosetteBadgeIllustration(
        emoji = professionInfo.emoji,
        nameArabic = professionInfo.nameArabic,
        nameTurkish = professionInfo.nameTurkish,
        modifier = modifier
    )
}

/**
 * Overload for rendering a profession card illustration with direct label and emoji.
 */
@Composable
fun ProfessionIllustration(
    arabicLabel: String,
    emojiSymbol: String,
    modifier: Modifier = Modifier
) {
    ManuscriptRosetteBadgeIllustration(
        emoji = emojiSymbol,
        nameArabic = arabicLabel,
        nameTurkish = "",
        modifier = modifier
    )
}

/**
 * Custom Canvas vector drawing component for Flashcard visual representations in manuscript style.
 */
@Composable
fun FlashcardIllustration(
    imageName: String?,
    category: String?,
    arabicText: String,
    modifier: Modifier = Modifier,
    turkishMeaning: String? = null
) {
    Box(
        modifier = modifier
            .height(160.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(ParchmentBeige.copy(alpha = 0.6f))
            .border(1.5.dp, ParchmentGold, RoundedCornerShape(12.dp))
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        val name = imageName?.lowercase() ?: ""
        val cat = category?.lowercase() ?: ""
        val colorInfo = getFlashcardColorInfo(imageName, arabicText, category, turkishMeaning)
        val emotionInfo = getFlashcardEmotionInfo(imageName, arabicText, category, turkishMeaning)
        val animalInfo = getFlashcardAnimalInfo(imageName, arabicText, category, turkishMeaning)
        val professionInfo = getFlashcardProfessionInfo(imageName, arabicText, category, turkishMeaning)
        val bodyInfo = getFlashcardBodyInfo(imageName, arabicText, category, turkishMeaning)
        val placeInfo = getFlashcardPlaceInfo(imageName, arabicText, category, turkishMeaning)
        val foodInfo = getFlashcardFoodInfo(imageName, arabicText, category, turkishMeaning)
        val clothesInfo = getFlashcardClothesInfo(imageName, arabicText, category, turkishMeaning)
        val natureInfo = getFlashcardNatureInfo(imageName, arabicText, category, turkishMeaning)
        val verbInfo = getFlashcardVerbInfo(imageName, arabicText, category, turkishMeaning)
        val seasonInfo = getFlashcardSeasonInfo(imageName, arabicText, category, turkishMeaning)

        when {
            // Colors category or matching color item
            colorInfo != null -> {
                ColorIllustration(colorInfo)
            }

            cat.contains("renk") || name.contains("color") -> {
                ColorIllustration(
                    FlashcardColorInfo(
                        nameTurkish = turkishMeaning ?: "Renk",
                        nameArabic = arabicText,
                        color = RubyManuscript
                    )
                )
            }

            // Body & Health
            bodyInfo != null -> {
                ManuscriptRosetteBadgeIllustration(
                    emoji = bodyInfo.emoji,
                    nameArabic = bodyInfo.nameArabic,
                    nameTurkish = bodyInfo.nameTurkish
                )
            }

            // Places & Facilities
            placeInfo != null -> {
                ManuscriptRosetteBadgeIllustration(
                    emoji = placeInfo.emoji,
                    nameArabic = placeInfo.nameArabic,
                    nameTurkish = placeInfo.nameTurkish
                )
            }

            // Food & Drinks
            foodInfo != null -> {
                ManuscriptRosetteBadgeIllustration(
                    emoji = foodInfo.emoji,
                    nameArabic = foodInfo.nameArabic,
                    nameTurkish = foodInfo.nameTurkish
                )
            }

            // Clothes & Apparel
            clothesInfo != null -> {
                ManuscriptRosetteBadgeIllustration(
                    emoji = clothesInfo.emoji,
                    nameArabic = clothesInfo.nameArabic,
                    nameTurkish = clothesInfo.nameTurkish
                )
            }

            // Nature & Geography
            natureInfo != null -> {
                ManuscriptRosetteBadgeIllustration(
                    emoji = natureInfo.emoji,
                    nameArabic = natureInfo.nameArabic,
                    nameTurkish = natureInfo.nameTurkish
                )
            }

            // Common Verbs
            verbInfo != null -> {
                ManuscriptRosetteBadgeIllustration(
                    emoji = verbInfo.emoji,
                    nameArabic = verbInfo.nameArabic,
                    nameTurkish = verbInfo.nameTurkish
                )
            }

            // Seasons
            seasonInfo != null -> {
                ManuscriptRosetteBadgeIllustration(
                    emoji = seasonInfo.emoji,
                    nameArabic = seasonInfo.nameArabic,
                    nameTurkish = seasonInfo.nameTurkish
                )
            }

            // Animals category or matching animal item
            animalInfo != null -> {
                AnimalIllustration(animalInfo)
            }

            cat.contains("hayvan") || name.contains("animal") -> {
                AnimalIllustration(
                    FlashcardAnimalInfo(
                        nameTurkish = turkishMeaning ?: "Hayvan",
                        nameArabic = arabicText,
                        emoji = "🐾",
                        key = "animal_default"
                    )
                )
            }

            // Professions category or matching profession item
            professionInfo != null -> {
                ProfessionIllustration(professionInfo)
            }

            cat.contains("meslek") || name.contains("profession") -> {
                ProfessionIllustration(
                    FlashcardProfessionInfo(
                        nameTurkish = turkishMeaning ?: "Meslek",
                        nameArabic = arabicText,
                        emoji = "💼",
                        key = "profession_default"
                    )
                )
            }

            // Mosque / Prayer / Worship
            name.contains("prayer") || cat.contains("ibadet") || cat.contains("dini") || name.contains("mosque") || name.contains("ic_prayer") ||
            arabicText.contains("مَسْجِد") || arabicText.contains("صَلَاة") || arabicText.contains("كَعْبَة") ||
            (turkishMeaning?.lowercase()?.contains("mescit") == true) || (turkishMeaning?.lowercase()?.contains("cami") == true) -> {
                MosqueIllustration()
            }

            // Family Members
            cat.contains("aile") || name.contains("family") || name.contains("ic_family") ||
            arabicText.contains("أَب") || arabicText.contains("أُمّ") || arabicText.contains("أَخ") || arabicText.contains("أُخْت") ||
            arabicText.contains("إِبْن") || arabicText.contains("بِنْت") || arabicText.contains("جَدّ") || arabicText.contains("عَمّ") ||
            arabicText.contains("خَال") || arabicText.contains("أُسْرَة") ||
            (turkishMeaning?.lowercase()?.contains("baba") == true) || (turkishMeaning?.lowercase()?.contains("anne") == true) ||
            (turkishMeaning?.lowercase()?.contains("kardeş") == true) || (turkishMeaning?.lowercase()?.contains("aile") == true) -> {
                ManuscriptIconIllustration(Icons.Rounded.People, "عَائِلَة", EmeraldManuscript)
            }

            // Weather
            cat.contains("hava") || name.contains("weather") || name.contains("ic_weather") ||
            arabicText.contains("شَمْس") || arabicText.contains("مَطَر") || arabicText.contains("ثَلْج") ||
            arabicText.contains("سَحَاب") || arabicText.contains("غَائِم") || arabicText.contains("رِيح") || arabicText.contains("طَقْس") -> {
                when {
                    arabicText.contains("شَمْس") || (turkishMeaning?.lowercase()?.contains("güneş") == true) -> ManuscriptIconIllustration(Icons.Rounded.WbSunny, "شَمْس", GoldAccent)
                    arabicText.contains("مَطَر") || (turkishMeaning?.lowercase()?.contains("yağmur") == true) -> ManuscriptIconIllustration(Icons.Rounded.WaterDrop, "مَطَر", EmeraldManuscript)
                    arabicText.contains("ثَلْج") || (turkishMeaning?.lowercase()?.contains("kar") == true) -> ManuscriptIconIllustration(Icons.Rounded.AcUnit, "ثَلْج", GoldAccent)
                    arabicText.contains("سَحَاب") || arabicText.contains("غَائِم") || (turkishMeaning?.lowercase()?.contains("bulut") == true) -> ManuscriptIconIllustration(Icons.Rounded.Cloud, "سَحَاب", ManuscriptDeepBrown)
                    arabicText.contains("رِيح") || (turkishMeaning?.lowercase()?.contains("rüzgar") == true) -> ManuscriptIconIllustration(Icons.Rounded.Air, "رِيح", EmeraldManuscript)
                    else -> ManuscriptIconIllustration(Icons.Rounded.Thermostat, "طَقْس", GoldAccent)
                }
            }

            // School & Education
            cat.contains("okul") || cat.contains("eğitim") || name.contains("school") || name.contains("ic_school") || name.contains("ic_book") || name.contains("ic_pen") ||
            arabicText.contains("مَدْرَسَة") || arabicText.contains("كِتَاب") || arabicText.contains("دَفْتَر") ||
            arabicText.contains("مَكْتَبَة") || arabicText.contains("قَلَم") || arabicText.contains("حَقِيبَة") -> {
                when {
                    arabicText.contains("كِتَاب") || arabicText.contains("دَفْتَر") || arabicText.contains("مَكْتَبَة") || (turkishMeaning?.lowercase()?.contains("kitap") == true) || (turkishMeaning?.lowercase()?.contains("defter") == true) ->
                        ManuscriptIconIllustration(Icons.AutoMirrored.Rounded.MenuBook, arabicText, EmeraldManuscript)
                    arabicText.contains("قَلَم") || (turkishMeaning?.lowercase()?.contains("kalem") == true) -> ManuscriptIconIllustration(Icons.Rounded.Edit, "قَلَم", ManuscriptDeepBrown)
                    arabicText.contains("حَقِيبَة") || (turkishMeaning?.lowercase()?.contains("çanta") == true) -> ManuscriptIconIllustration(Icons.Rounded.Backpack, "حَقِيبَة", ManuscriptDeepBrown)
                    else -> ManuscriptIconIllustration(Icons.Rounded.School, "مَدْرَسَة", EmeraldManuscript)
                }
            }

            // Restroom & Daily Needs
            cat.contains("temizlik") || cat.contains("ihtiyaç") || cat.contains("tuvalet") || name.contains("restroom") || name.contains("ic_restroom") ||
            arabicText.contains("حَمَّام") || arabicText.contains("مَاء") || arabicText.contains("صَابُون") || arabicText.contains("مِنْشَفَة") -> {
                when {
                    arabicText.contains("حَمَّام") || (turkishMeaning?.lowercase()?.contains("tuvalet") == true) || (turkishMeaning?.lowercase()?.contains("banyo") == true) -> ManuscriptIconIllustration(Icons.Rounded.Wc, "حَمَّام", ManuscriptDeepBrown)
                    arabicText.contains("مَاء") || (turkishMeaning?.lowercase()?.contains("su") == true) -> ManuscriptIconIllustration(Icons.Rounded.WaterDrop, "مَاء", EmeraldManuscript)
                    arabicText.contains("صَابُون") || (turkishMeaning?.lowercase()?.contains("sabun") == true) -> ManuscriptIconIllustration(Icons.Rounded.Soap, "صَابُون", GoldAccent)
                    arabicText.contains("مِنْشَفَة") || (turkishMeaning?.lowercase()?.contains("havlu") == true) -> ManuscriptIconIllustration(Icons.Rounded.Dry, "مِنْشَفَة", ManuscriptDeepBrown)
                    else -> ManuscriptIconIllustration(Icons.Rounded.Bathroom, arabicText, EmeraldManuscript)
                }
            }

            // Prepositions
            cat.contains("edat") || name.contains("prep") || name.contains("ic_prep") -> {
                ManuscriptIconIllustration(Icons.AutoMirrored.Rounded.AltRoute, "حَرْفُ جَرّ", GoldAccent)
            }

            // Pronouns
            cat.contains("zamir") || name.contains("pronoun") || name.contains("ic_pronoun") -> {
                if (cat.contains("işaret")) {
                    ManuscriptIconIllustration(Icons.Rounded.TouchApp, arabicText, GoldAccent)
                } else {
                    ManuscriptIconIllustration(Icons.Rounded.Person, arabicText, EmeraldManuscript)
                }
            }

            // Ages & Personal Details
            cat.contains("yaş") || cat.contains("kişisel") || name.contains("age") || name.contains("ic_age") -> {
                ManuscriptIconIllustration(Icons.Rounded.Badge, arabicText, GoldAccent)
            }

            // Numbers
            name.contains("number") || name.contains("ic_number") || cat.contains("sayı") -> {
                ManuscriptIconIllustration(Icons.Rounded.FormatListNumbered, arabicText, ParchmentGold)
            }

            // Time & Days
            cat.contains("zaman") || cat.contains("gün") || cat.contains("saat") || name.contains("time") || name.contains("ic_time") -> {
                ManuscriptIconIllustration(Icons.Rounded.Schedule, arabicText, EmeraldManuscript)
            }

            // Directions & Locations
            cat.contains("yön") || cat.contains("konum") || name.contains("direction") || name.contains("ic_direction") -> {
                ManuscriptIconIllustration(Icons.Rounded.Explore, arabicText, GoldAccent)
            }

            // Shopping & Restaurant
            cat.contains("alışveriş") || cat.contains("fiyat") || cat.contains("restoran") || name.contains("shopping") || name.contains("ic_shopping") -> {
                ManuscriptIconIllustration(Icons.Rounded.ShoppingBag, arabicText, ManuscriptDeepBrown)
            }

            // Travel & Transportation
            cat.contains("ulaşım") || cat.contains("yolculuk") || name.contains("travel") || name.contains("bus") || name.contains("ic_travel") -> {
                ManuscriptIconIllustration(Icons.Rounded.DirectionsBus, arabicText, EmeraldManuscript)
            }

            // House & Objects
            cat.contains("ev") || cat.contains("eşya") || name.contains("house") || name.contains("ic_house") || name.contains("door") || name.contains("table") || name.contains("chair") || name.contains("window") || name.contains("phone") ||
            arabicText.contains("بَيْت") || arabicText.contains("بَاب") || arabicText.contains("نَافِذَة") || arabicText.contains("طَاوِلَة") || arabicText.contains("كُرْسِيّ") || arabicText.contains("هَاتِف") || arabicText.contains("سَرِير") -> {
                when {
                    name.contains("door") || arabicText.contains("بَاب") || (turkishMeaning?.lowercase()?.contains("kapı") == true) -> ManuscriptIconIllustration(Icons.Rounded.DoorFront, "بَاب", ParchmentGold)
                    name.contains("window") || arabicText.contains("نَافِذَة") || (turkishMeaning?.lowercase()?.contains("pencere") == true) -> ManuscriptIconIllustration(Icons.Rounded.Window, "نَافِذَة", EmeraldManuscript)
                    name.contains("table") || arabicText.contains("طَاوِلَة") || (turkishMeaning?.lowercase()?.contains("masa") == true) -> ManuscriptIconIllustration(Icons.Rounded.TableRestaurant, "طَاوِلَة", ManuscriptDeepBrown)
                    name.contains("chair") || arabicText.contains("كُرْسِيّ") || (turkishMeaning?.lowercase()?.contains("sandalye") == true) -> ManuscriptIconIllustration(Icons.Rounded.Chair, "كُرْسِيّ", ManuscriptDeepBrown)
                    name.contains("phone") || arabicText.contains("هَاتِف") || (turkishMeaning?.lowercase()?.contains("telefon") == true) -> ManuscriptIconIllustration(Icons.Rounded.Call, "هَاتِف", ManuscriptDeepBrown)
                    arabicText.contains("سَرِير") || (turkishMeaning?.lowercase()?.contains("yatak") == true) -> ManuscriptIconIllustration(Icons.Rounded.Bed, "سَرِير", ManuscriptDeepBrown)
                    else -> ManuscriptIconIllustration(Icons.Rounded.Home, "بَيْت", ManuscriptDeepBrown)
                }
            }

            // Emotions & Adjectives
            emotionInfo != null -> {
                EmotionIllustration(emotionInfo)
            }
            cat.contains("sıfat") || cat.contains("duygu") || name.contains("emotion") -> {
                EmotionIllustration(
                    emotionInfo ?: FlashcardEmotionInfo(
                        nameTurkish = turkishMeaning ?: "Duygu",
                        nameArabic = arabicText,
                        emoji = "😊",
                        key = "emotion_default"
                    )
                )
            }

            // Phrases / Greetings
            name.contains("phrase") || cat.contains("selam") || cat.contains("cümle") || cat.contains("günlük") -> {
                GreetingIllustration(arabicText)
            }

            // Default Manuscript Shamsa motif
            else -> {
                DefaultManuscriptIllustration(arabicText)
            }
        }
    }
}

@Composable
private fun MosqueIllustration() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(120.dp)) {
            val width = size.width
            val height = size.height

            // Base
            drawRect(
                color = ParchmentGold,
                topLeft = Offset(width * 0.2f, height * 0.55f),
                size = Size(width * 0.6f, height * 0.35f)
            )

            // Dome
            val domePath = Path().apply {
                moveTo(width * 0.25f, height * 0.55f)
                cubicTo(
                    width * 0.25f, height * 0.25f,
                    width * 0.75f, height * 0.25f,
                    width * 0.75f, height * 0.55f
                )
                close()
            }
            drawPath(domePath, EmeraldManuscript)

            // Crescent Moon on top of Dome
            drawCircle(
                color = GoldAccent,
                radius = 12f,
                center = Offset(width * 0.5f, height * 0.22f)
            )

            // Left Minaret
            drawRect(
                color = ManuscriptDeepBrown,
                topLeft = Offset(width * 0.1f, height * 0.35f),
                size = Size(width * 0.08f, height * 0.55f)
            )
            // Right Minaret
            drawRect(
                color = ManuscriptDeepBrown,
                topLeft = Offset(width * 0.82f, height * 0.35f),
                size = Size(width * 0.08f, height * 0.55f)
            )

            // Arch Door
            val archPath = Path().apply {
                moveTo(width * 0.42f, height * 0.9f)
                lineTo(width * 0.42f, height * 0.7f)
                cubicTo(
                    width * 0.42f, height * 0.6f,
                    width * 0.58f, height * 0.6f,
                    width * 0.58f, height * 0.7f
                )
                lineTo(width * 0.58f, height * 0.9f)
                close()
            }
            drawPath(archPath, ManuscriptDeepBrown)
        }
    }
}

@Composable
private fun ManuscriptIconIllustration(
    icon: ImageVector,
    labelArabic: String,
    tintColor: Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(ParchmentContainer)
                .border(2.dp, ParchmentGold, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = labelArabic,
                modifier = Modifier.size(40.dp),
                tint = tintColor
            )
        }
    }
}

@Composable
private fun GreetingIllustration(arabicText: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(ParchmentContainer)
                .border(2.dp, ParchmentGold, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.AccountCircle,
                contentDescription = arabicText,
                modifier = Modifier.size(42.dp),
                tint = EmeraldManuscript
            )
        }
    }
}

@Composable
private fun DefaultManuscriptIllustration(arabicText: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(100.dp)) {
            val center = Offset(size.width / 2, size.height / 2)
            val radius = size.width * 0.4f

            // Outer Star/Rosette Motif (8-Pointed Star)
            val path = Path()
            val points = 8
            for (i in 0 until points * 2) {
                val r = if (i % 2 == 0) radius else radius * 0.6f
                val angle = Math.toRadians(i * 360.0 / (points * 2))
                val x = (center.x + r * cos(angle)).toFloat()
                val y = (center.y + r * sin(angle)).toFloat()
                if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
            }
            path.close()

            drawPath(path, color = ParchmentGold.copy(alpha = 0.3f))
            drawPath(path, color = ParchmentGold, style = Stroke(width = 2.dp.toPx()))

            drawCircle(
                color = RubyManuscript,
                radius = radius * 0.35f,
                center = center
            )
        }
        Icon(
            imageVector = Icons.Rounded.AutoAwesome,
            contentDescription = arabicText,
            tint = GoldAccent,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Preview(showBackground = true, name = "Flashcard Illustration Preview")
@Composable
fun FlashcardIllustrationPreview() {
    ArapcakelimeogreniyorumTheme {
        Surface {
            FlashcardIllustration(
                imageName = "color_red",
                category = "Renkler",
                arabicText = "أَحْمَر",
                turkishMeaning = "Kırmızı",
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@Preview(showBackground = true, name = "Color Illustration Preview")
@Composable
fun ColorIllustrationPreview() {
    ArapcakelimeogreniyorumTheme {
        Surface {
            ColorIllustration(
                colorInfo = FlashcardColorInfo("Kırmızı", "أَحْمَر", Color(0xFFD32F2F)),
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@Preview(showBackground = true, name = "Emotion Illustration Preview")
@Composable
fun EmotionIllustrationPreview() {
    ArapcakelimeogreniyorumTheme {
        Surface {
            EmotionIllustration(
                emotionInfo = FlashcardEmotionInfo("Mutlu", "سَعِيد", "😊", "happy"),
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@Preview(showBackground = true, name = "Animal Illustration Preview")
@Composable
fun AnimalIllustrationPreview() {
    ArapcakelimeogreniyorumTheme {
        Surface {
            AnimalIllustration(
                animalInfo = FlashcardAnimalInfo("Aslan", "أَسَد", "🦁", "animal_lion"),
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@Preview(showBackground = true, name = "Profession Illustration Preview")
@Composable
fun ProfessionIllustrationPreview() {
    ArapcakelimeogreniyorumTheme {
        Surface {
            ProfessionIllustration(
                professionInfo = FlashcardProfessionInfo("Doktor", "طَبِيب", "👨‍⚕️", "profession_doctor"),
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}
