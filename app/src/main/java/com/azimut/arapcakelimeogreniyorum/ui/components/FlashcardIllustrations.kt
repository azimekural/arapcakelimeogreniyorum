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
import androidx.compose.material.icons.rounded.MedicalServices
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.People
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Pets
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
    val turkish = turkishMeaning?.lowercase() ?: ""

    // 1. Kırmızı / Red (#D32F2F)
    if (name.contains("color_red") || name.contains("red") || name.contains("kirmizi") ||
        arabic.contains("أَحْمَر") || arabic.contains("حَمْرَاء") || arabic.contains("احمر") || arabic.contains("حمراء") ||
        turkish.contains("kırmızı")
    ) {
        return FlashcardColorInfo("Kırmızı", "أَحْمَر", Color(0xFFD32F2F))
    }

    // 2. Mavi / Blue (#1976D2)
    if (name.contains("color_blue") || name.contains("blue") || name.contains("mavi") ||
        arabic.contains("أَزْرَق") || arabic.contains("زَرْقَاء") || arabic.contains("ازرق") || arabic.contains("زرقاء") ||
        turkish.contains("mavi")
    ) {
        return FlashcardColorInfo("Mavi", "أَزْرَق", Color(0xFF1976D2))
    }

    // 3. Yeşil / Green (#388E3C)
    if (name.contains("color_green") || name.contains("green") || name.contains("yesil") ||
        arabic.contains("أَخْضَر") || arabic.contains("خَضْرَاء") || arabic.contains("اخضر") || arabic.contains("خضراء") ||
        turkish.contains("yeşil")
    ) {
        return FlashcardColorInfo("Yeşil", "أَخْضَر", Color(0xFF388E3C))
    }

    // 4. Sarı / Yellow (#FBC02D)
    if (name.contains("color_yellow") || name.contains("yellow") || name.contains("sari") ||
        arabic.contains("أَصْفَر") || arabic.contains("صَفْرَاء") || arabic.contains("اصفر") || arabic.contains("صفراء") ||
        turkish.contains("sarı")
    ) {
        return FlashcardColorInfo("Sarı", "أَصْفَر", Color(0xFFFBC02D), isWhiteOrLight = true)
    }

    // 5. Siyah / Black (#212121)
    if (name.contains("color_black") || name.contains("black") || name.contains("siyah") ||
        arabic.contains("أَسْوَد") || arabic.contains("سَوْدَاء") || arabic.contains("اسود") || arabic.contains("سوداء") ||
        turkish.contains("siyah")
    ) {
        return FlashcardColorInfo("Siyah", "أَسْوَد", Color(0xFF212121))
    }

    // 6. Beyaz / White (#FFFFFF) (with gold border)
    if (name.contains("color_white") || name.contains("white") || name.contains("beyaz") ||
        arabic.contains("أَبْيَض") || arabic.contains("بَيْضَاء") || arabic.contains("ابيض") || arabic.contains("بيضاء") ||
        turkish.contains("beyaz")
    ) {
        return FlashcardColorInfo("Beyaz", "أَبْيَض", Color(0xFFFFFFFF), isWhiteOrLight = true)
    }

    // 7. Kahverengi / Brown (#6D4C41)
    if (name.contains("color_brown") || name.contains("brown") || name.contains("kahverengi") ||
        arabic.contains("بُنِّيّ") || arabic.contains("بني") ||
        turkish.contains("kahverengi")
    ) {
        return FlashcardColorInfo("Kahverengi", "بُنِّيّ", Color(0xFF6D4C41))
    }

    // 8. Turuncu / Orange (#F57C00)
    if (name.contains("color_orange") || name.contains("orange") || name.contains("turuncu") ||
        arabic.contains("بُرْتُقَالِيّ") || arabic.contains("برتقالي") ||
        turkish.contains("turuncu")
    ) {
        return FlashcardColorInfo("Turuncu", "بُرْتُقَالِيّ", Color(0xFFF57C00))
    }

    // 9. Mor / Purple (#7B1FA2)
    if (name.contains("color_purple") || name.contains("purple") || name.contains("mor") ||
        arabic.contains("بَنَفْسَجِيّ") || arabic.contains("بنفسجي") ||
        turkish.contains("mor")
    ) {
        return FlashcardColorInfo("Mor", "بَنَفْسَجِيّ", Color(0xFF7B1FA2))
    }

    // 10. Pembe / Pink (#E91E63)
    if (name.contains("color_pink") || name.contains("pink") || name.contains("pembe") ||
        arabic.contains("وَرْدِيّ") || arabic.contains("وردي") ||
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
    val turkish = turkishMeaning?.lowercase() ?: ""

    // 1. Mutlu / Happy (😊)
    if (name.contains("emotion_happy") || name.contains("happy") || name.contains("mutlu") ||
        arabic.contains("سَعِيد") || arabic.contains("سعيد") || turkish.contains("mutlu")
    ) {
        return FlashcardEmotionInfo("Mutlu", "سَعِيد", "😊", "happy")
    }

    // 2. Üzgün / Sad (😢)
    if (name.contains("emotion_sad") || name.contains("sad") || name.contains("uzgun") || name.contains("üzgün") ||
        arabic.contains("حَزِين") || arabic.contains("حزين") || turkish.contains("üzgün") || turkish.contains("uzgun")
    ) {
        return FlashcardEmotionInfo("Üzgün", "حَزِين", "😢", "sad")
    }

    // 3. Yorgun / Tired (😫)
    if (name.contains("emotion_tired") || name.contains("tired") || name.contains("yorgun") ||
        arabic.contains("مُتْعَب") || arabic.contains("متعب") || turkish.contains("yorgun")
    ) {
        return FlashcardEmotionInfo("Yorgun", "مُتْعَب", "😫", "tired")
    }

    // 4. Hasta / Sick (🤒)
    if (name.contains("emotion_sick") || name.contains("sick") || name.contains("hasta") ||
        arabic.contains("مَرِيض") || arabic.contains("مريض") || turkish.contains("hasta")
    ) {
        return FlashcardEmotionInfo("Hasta", "مَرِيض", "🤒", "sick")
    }

    // 5. Kızgın / Öfkeli / Angry (😡)
    if (name.contains("emotion_angry") || name.contains("angry") || name.contains("kizgin") || name.contains("kızgın") || name.contains("öfkeli") || name.contains("ofkeli") ||
        arabic.contains("غَاضِب") || arabic.contains("غاضب") || turkish.contains("kızgın") || turkish.contains("öfkeli")
    ) {
        return FlashcardEmotionInfo("Kızgın", "غَاضِب", "😡", "angry")
    }

    // 6. Şaşırmış / Surprised (😲)
    if (name.contains("emotion_surprised") || name.contains("surprised") || name.contains("sasirmis") || name.contains("şaşırmış") ||
        arabic.contains("مُتَفَاجِئ") || arabic.contains("متفاجئ") || turkish.contains("şaşırmış") || turkish.contains("şaşırma")
    ) {
        return FlashcardEmotionInfo("Şaşırmış", "مُتَفَاجِئ", "😲", "surprised")
    }

    // 7. Korkmuş / Scared (😱)
    if (name.contains("emotion_scared") || name.contains("scared") || name.contains("afraid") || name.contains("korkmus") || name.contains("korkmuş") ||
        arabic.contains("خَائِف") || arabic.contains("خائف") || turkish.contains("korkmuş") || turkish.contains("korku")
    ) {
        return FlashcardEmotionInfo("Korkmuş", "خَائِف", "😱", "scared")
    }

    // 8. Neşeli / Sevinçli / Joyful (😁)
    if (name.contains("emotion_joyful") || name.contains("joyful") || name.contains("neseli") || name.contains("neşeli") || name.contains("sevincli") || name.contains("sevinçli") ||
        arabic.contains("فَرَحَان") || arabic.contains("فرحان") || turkish.contains("neşeli") || turkish.contains("sevinçli")
    ) {
        return FlashcardEmotionInfo("Neşeli", "فَرَحَان", "😁", "joyful")
    }

    // 9. Aşık / Sevgi dolu / Loving (😍)
    if (name.contains("emotion_loving") || name.contains("loving") || name.contains("asik") || name.contains("aşık") || name.contains("sevgi") ||
        arabic.contains("مُحِبّ") || arabic.contains("محب") || turkish.contains("aşık") || turkish.contains("sevgi")
    ) {
        return FlashcardEmotionInfo("Aşık", "مُحِبّ", "😍", "loving")
    }

    // 10. Cesur / Brave (🦁)
    if (name.contains("emotion_brave") || name.contains("brave") || name.contains("cesur") ||
        arabic.contains("شُجَاع") || arabic.contains("شجاع") || turkish.contains("cesur")
    ) {
        return FlashcardEmotionInfo("Cesur", "شُجَاع", "🦁", "brave")
    }

    // 11. Büyük / Big (🐘)
    if (name.contains("emotion_big") || name.contains("big") || name.contains("buyuk") || name.contains("büyük") ||
        arabic.contains("كَبِير") || arabic.contains("كبير") || turkish.contains("büyük")
    ) {
        return FlashcardEmotionInfo("Büyük", "كَبِير", "🐘", "big")
    }

    // 12. Küçük / Small (🐥)
    if (name.contains("emotion_small") || name.contains("small") || name.contains("kucuk") || name.contains("küçük") ||
        arabic.contains("صَغِير") || arabic.contains("صغير") || turkish.contains("küçük")
    ) {
        return FlashcardEmotionInfo("Küçük", "صَغِير", "🐥", "small")
    }

    // 13. Güzel / Beautiful (✨)
    if (name.contains("emotion_beautiful") || name.contains("beautiful") || name.contains("guzel") || name.contains("güzel") ||
        arabic.contains("جَمِيل") || arabic.contains("جميل") || turkish.contains("güzel")
    ) {
        return FlashcardEmotionInfo("Güzel", "جَمِيل", "✨", "beautiful")
    }

    // 14. Zor / Hard (🧩)
    if (name.contains("emotion_hard") || name.contains("hard") || name.contains("difficult") || name.contains("zor") ||
        arabic.contains("صَعْب") || arabic.contains("صعب") || turkish.contains("zor")
    ) {
        return FlashcardEmotionInfo("Zor", "صَعْب", "🧩", "hard")
    }

    // 15. Kolay / Easy (👌)
    if (name.contains("emotion_easy") || name.contains("easy") || name.contains("kolay") ||
        arabic.contains("سَهْل") || arabic.contains("سهل") || turkish.contains("kolay")
    ) {
        return FlashcardEmotionInfo("Kolay", "سَهْل", "👌", "easy")
    }

    // 16. Yeni / New (🎁)
    if (name.contains("emotion_new") || name.contains("new") || name.contains("yeni") ||
        arabic.contains("جَدِيد") || arabic.contains("جديد") || turkish.contains("yeni")
    ) {
        return FlashcardEmotionInfo("Yeni", "جَدِيد", "🎁", "new")
    }

    // 17. Eski / Old (📜)
    if (name.contains("emotion_old") || name.contains("old") || name.contains("eski") ||
        arabic.contains("قَدِيم") || arabic.contains("قديم") || turkish.contains("eski")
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
 * Renders an emotion card illustration featuring a manuscript rosette badge with a large centered emoji,
 * surrounded by an ornate gold ring and a pill badge showing the emoji label.
 */
@Composable
fun EmotionIllustration(
    emotionInfo: FlashcardEmotionInfo,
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
                    text = emotionInfo.emoji,
                    fontSize = 38.sp,
                    modifier = Modifier.semantics { contentDescription = emotionInfo.nameTurkish }
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Ornate Pill Badge showing Arabic & Turkish label
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(ManuscriptDeepBrown)
                    .border(1.dp, ParchmentGold, RoundedCornerShape(10.dp))
                    .padding(horizontal = 10.dp, vertical = 3.dp)
            ) {
                Text(
                    text = "${emotionInfo.nameArabic} • ${emotionInfo.nameTurkish}",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = ParchmentTextGold
                )
            }
        }
    }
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

            // Mosque / Prayer / Worship
            name.contains("prayer") || cat.contains("ibadet") || cat.contains("dini") || name.contains("mosque") -> {
                MosqueIllustration()
            }

            // Family Members
            cat.contains("aile") || name.contains("family") -> {
                ManuscriptIconIllustration(Icons.Rounded.People, "عَائِلَة", EmeraldManuscript)
            }

            // Weather
            cat.contains("hava") || name.contains("weather") -> {
                when {
                    arabicText.contains("شَمْس") -> ManuscriptIconIllustration(Icons.Rounded.WbSunny, "شَمْس", GoldAccent)
                    arabicText.contains("مَطَر") -> ManuscriptIconIllustration(Icons.Rounded.WaterDrop, "مَطَر", EmeraldManuscript)
                    arabicText.contains("ثَلْج") -> ManuscriptIconIllustration(Icons.Rounded.AcUnit, "ثَلْج", GoldAccent)
                    arabicText.contains("سَحَاب") || arabicText.contains("غَائِم") -> ManuscriptIconIllustration(Icons.Rounded.Cloud, "سَحَاب", ManuscriptDeepBrown)
                    arabicText.contains("رِيح") -> ManuscriptIconIllustration(Icons.Rounded.Air, "رِيح", EmeraldManuscript)
                    else -> ManuscriptIconIllustration(Icons.Rounded.Thermostat, "طَقْس", GoldAccent)
                }
            }

            // School & Education
            cat.contains("okul") || cat.contains("eğitim") || name.contains("school") -> {
                when {
                    arabicText.contains("كِتَاب") || arabicText.contains("دَفْتَر") || arabicText.contains("مَكْتَبَة") ->
                        ManuscriptIconIllustration(Icons.AutoMirrored.Rounded.MenuBook, arabicText, EmeraldManuscript)
                    arabicText.contains("قَلَم") -> ManuscriptIconIllustration(Icons.Rounded.Edit, "قَلَم", ManuscriptDeepBrown)
                    arabicText.contains("حَقِيبَة") -> ManuscriptIconIllustration(Icons.Rounded.Backpack, "حَقِيبَة", ManuscriptDeepBrown)
                    else -> ManuscriptIconIllustration(Icons.Rounded.School, "مَدْرَسَة", EmeraldManuscript)
                }
            }

            // Restroom & Daily Needs
            cat.contains("temizlik") || cat.contains("ihtiyaç") || cat.contains("tuvalet") || name.contains("restroom") -> {
                when {
                    arabicText.contains("حَمَّام") -> ManuscriptIconIllustration(Icons.Rounded.Wc, "حَمَّام", ManuscriptDeepBrown)
                    arabicText.contains("مَاء") -> ManuscriptIconIllustration(Icons.Rounded.WaterDrop, "مَاء", EmeraldManuscript)
                    arabicText.contains("صَابُون") -> ManuscriptIconIllustration(Icons.Rounded.Soap, "صَابُون", GoldAccent)
                    arabicText.contains("مِنْشَفَة") -> ManuscriptIconIllustration(Icons.Rounded.Dry, "مِنْشَفَة", ManuscriptDeepBrown)
                    else -> ManuscriptIconIllustration(Icons.Rounded.Bathroom, arabicText, EmeraldManuscript)
                }
            }

            // Prepositions
            cat.contains("edat") || name.contains("prep") -> {
                ManuscriptIconIllustration(Icons.AutoMirrored.Rounded.AltRoute, "حَرْفُ جَرّ", GoldAccent)
            }

            // Pronouns
            cat.contains("zamir") || name.contains("pronoun") -> {
                if (cat.contains("işaret")) {
                    ManuscriptIconIllustration(Icons.Rounded.TouchApp, arabicText, GoldAccent)
                } else {
                    ManuscriptIconIllustration(Icons.Rounded.Person, arabicText, EmeraldManuscript)
                }
            }

            // Ages & Personal Details
            cat.contains("yaş") || cat.contains("kişisel") || name.contains("age") -> {
                ManuscriptIconIllustration(Icons.Rounded.Badge, arabicText, GoldAccent)
            }

            // Numbers
            name.contains("number") || cat.contains("sayı") -> {
                ManuscriptIconIllustration(Icons.Rounded.FormatListNumbered, arabicText, ParchmentGold)
            }

            // Time & Days
            cat.contains("zaman") || cat.contains("gün") || cat.contains("saat") || name.contains("time") -> {
                ManuscriptIconIllustration(Icons.Rounded.Schedule, arabicText, EmeraldManuscript)
            }

            // Directions & Locations
            cat.contains("yön") || cat.contains("konum") || name.contains("direction") -> {
                ManuscriptIconIllustration(Icons.Rounded.Explore, arabicText, GoldAccent)
            }

            // Shopping & Restaurant
            cat.contains("alışveriş") || cat.contains("fiyat") || cat.contains("restoran") || name.contains("shopping") -> {
                ManuscriptIconIllustration(Icons.Rounded.ShoppingBag, arabicText, ManuscriptDeepBrown)
            }

            // Travel & Transportation
            cat.contains("ulaşım") || cat.contains("yolculuk") || name.contains("travel") || name.contains("bus") -> {
                ManuscriptIconIllustration(Icons.Rounded.DirectionsBus, arabicText, EmeraldManuscript)
            }

            // Emotions & Adjectives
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

            // Professions
            cat.contains("meslek") || name.contains("profession") -> {
                ManuscriptIconIllustration(Icons.Rounded.MedicalServices, arabicText, ManuscriptDeepBrown)
            }

            // House & Objects
            cat.contains("ev") || cat.contains("eşya") || name.contains("house") || name.contains("door") || name.contains("table") || name.contains("chair") || name.contains("window") || name.contains("phone") -> {
                when {
                    name.contains("door") || arabicText.contains("بَاب") -> ManuscriptIconIllustration(Icons.Rounded.DoorFront, "بَاب", ParchmentGold)
                    name.contains("window") || arabicText.contains("نَافِذَة") -> ManuscriptIconIllustration(Icons.Rounded.Window, "نَافِذَة", EmeraldManuscript)
                    name.contains("table") || arabicText.contains("طَاوِلَة") -> ManuscriptIconIllustration(Icons.Rounded.TableRestaurant, "طَاوِلَة", ManuscriptDeepBrown)
                    name.contains("chair") || arabicText.contains("كُرْسِيّ") -> ManuscriptIconIllustration(Icons.Rounded.Chair, "كُرْسِيّ", ManuscriptDeepBrown)
                    name.contains("phone") || arabicText.contains("هَاتِف") -> ManuscriptIconIllustration(Icons.Rounded.Call, "هَاتِف", ManuscriptDeepBrown)
                    arabicText.contains("سَرِير") -> ManuscriptIconIllustration(Icons.Rounded.Bed, "سَرِير", ManuscriptDeepBrown)
                    else -> ManuscriptIconIllustration(Icons.Rounded.Home, "بَيْت", ManuscriptDeepBrown)
                }
            }

            // Animals
            name.contains("lion") || arabicText.contains("أَسَد") -> AnimalIllustration("أسَد", "🦁")
            name.contains("cat") || arabicText.contains("قِطّ") -> AnimalIllustration("قِطّ", "🐱")
            name.contains("dog") || arabicText.contains("كَلْب") -> AnimalIllustration("كَلْب", "🐶")
            name.contains("camel") || arabicText.contains("جَمَل") -> AnimalIllustration("جَمَل", "🐪")
            name.contains("bird") || arabicText.contains("طَائِر") -> AnimalIllustration("طَائِر", "🐦")
            name.contains("fish") || arabicText.contains("سَمَك") -> AnimalIllustration("سَمَك", "🐟")
            name.contains("elephant") || arabicText.contains("فِيل") -> AnimalIllustration("فِيل", "🐘")
            name.contains("horse") || arabicText.contains("حِصَان") -> AnimalIllustration("حِصَان", "🐎")
            name.contains("pet") || cat.contains("hayvan") -> ManuscriptIconIllustration(Icons.Rounded.Pets, "حَيَوَان", ManuscriptDeepBrown)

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
private fun AnimalIllustration(arabicLabel: String, emojiSymbol: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(ParchmentContainer)
                .border(2.dp, ParchmentGold, CircleShape)
                .semantics { contentDescription = arabicLabel },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = emojiSymbol,
                fontSize = 38.sp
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
