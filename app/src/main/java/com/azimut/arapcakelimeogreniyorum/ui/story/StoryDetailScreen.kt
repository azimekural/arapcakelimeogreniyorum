package com.azimut.arapcakelimeogreniyorum.ui.story

import android.content.res.Configuration
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.azimut.arapcakelimeogreniyorum.data.local.entity.StoryEntity
import com.azimut.arapcakelimeogreniyorum.ui.components.ParchmentCard
import com.azimut.arapcakelimeogreniyorum.ui.theme.ArapcakelimeogreniyorumTheme
import com.azimut.arapcakelimeogreniyorum.ui.theme.EmeraldManuscript
import com.azimut.arapcakelimeogreniyorum.ui.theme.ManuscriptDeepBrown
import com.azimut.arapcakelimeogreniyorum.ui.theme.ParchmentGold
import com.azimut.arapcakelimeogreniyorum.ui.theme.ParchmentGoldDark
import com.azimut.arapcakelimeogreniyorum.ui.theme.ParchmentTextGold
import com.azimut.arapcakelimeogreniyorum.ui.theme.ParchmentTextWhite
import com.azimut.arapcakelimeogreniyorum.ui.theme.RubyManuscript

@Composable
fun StoryDetailScreen(
    viewModel: StoryViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsState()
    val story = state.selectedStory

    if (story == null) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Hikaye yükleniyor veya bulunamadı...",
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }
        return
    }

    StoryDetailContent(
        story = story,
        showTransliteration = state.showTransliteration,
        showTranslation = state.showTranslation,
        onToggleTransliteration = { viewModel.toggleTransliteration() },
        onToggleTranslation = { viewModel.toggleTranslation() },
        onToggleCompleted = {
            viewModel.updateStoryProgress(story.id, !story.isCompleted)
        },
        onBack = onBack,
        modifier = modifier
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StoryDetailContent(
    story: StoryEntity,
    showTransliteration: Boolean,
    showTranslation: Boolean,
    onToggleTransliteration: () -> Unit,
    onToggleTranslation: () -> Unit,
    onToggleCompleted: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    val (levelTitle, levelBadgeColor) = when (story.level) {
        1 -> "Başlangıç Level 1" to EmeraldManuscript
        2 -> "Orta Level 2" to ParchmentGoldDark
        3 -> "İleri Level 3" to RubyManuscript
        else -> "Seviye ${story.level}" to ParchmentGold
    }

    val arabicLines = story.contentArabic.lines().filter { it.isNotBlank() }
    val transliterationLines = story.contentTransliteration.lines().filter { it.isNotBlank() }
    val turkishLines = story.contentTurkish.lines().filter { it.isNotBlank() }

    // Key vocabulary parsing
    val vocabList = story.keyVocabulary
        .split(",")
        .mapNotNull { item ->
            val parts = item.split(":")
            if (parts.size >= 2) {
                parts[0].trim() to parts[1].trim()
            } else null
        }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Back Navigation Button & Level Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .border(1.dp, ParchmentGold, RoundedCornerShape(8.dp))
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Geri",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Box(
                    modifier = Modifier
                        .background(levelBadgeColor, RoundedCornerShape(8.dp))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = levelTitle,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = ParchmentTextWhite
                    )
                }

                Text(
                    text = story.category,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.75f)
                )
            }
        }

        // Story Reader Header Parchment Card
        ParchmentCard(
            modifier = Modifier.fillMaxWidth(),
            elevation = 6.dp
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = story.titleArabic,
                    fontFamily = FontFamily.Serif,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = story.titleTurkish,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }

        // Toggles Control Panel
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, ParchmentGold, RoundedCornerShape(12.dp)),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {
                Text(
                    text = "Görünüm Ayarları",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Transliteration Toggle Chip
                    FilterChip(
                        selected = showTransliteration,
                        onClick = onToggleTransliteration,
                        leadingIcon = {
                            Icon(
                                imageVector = if (showTransliteration) Icons.Rounded.Visibility else Icons.Rounded.VisibilityOff,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        label = {
                            Text(
                                text = "Okunuşu Göster",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = ManuscriptDeepBrown,
                            selectedLabelColor = ParchmentTextGold,
                            selectedLeadingIconColor = ParchmentTextGold,
                            containerColor = MaterialTheme.colorScheme.surface,
                            labelColor = MaterialTheme.colorScheme.onSurface
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = showTransliteration,
                            borderColor = ParchmentGold,
                            selectedBorderColor = ParchmentGold
                        ),
                        modifier = Modifier.weight(1f)
                    )

                    // Translation Toggle Chip
                    FilterChip(
                        selected = showTranslation,
                        onClick = onToggleTranslation,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Translate,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        label = {
                            Text(
                                text = "Türkçe Anlamı",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = ManuscriptDeepBrown,
                            selectedLabelColor = ParchmentTextGold,
                            selectedLeadingIconColor = ParchmentTextGold,
                            containerColor = MaterialTheme.colorScheme.surface,
                            labelColor = MaterialTheme.colorScheme.onSurface
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = showTranslation,
                            borderColor = ParchmentGold,
                            selectedBorderColor = ParchmentGold
                        ),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Story Paragraphs / Line-by-Line Content
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            arabicLines.forEachIndexed { index, arabicLine ->
                val translitLine = transliterationLines.getOrNull(index) ?: ""
                val turkishLine = turkishLines.getOrNull(index) ?: ""

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .border(1.dp, ParchmentGold, RoundedCornerShape(12.dp)),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Paragraph Numbering & Marker
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(ManuscriptDeepBrown),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = (index + 1).toString(),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = ParchmentTextGold
                                )
                            }

                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                tint = ParchmentGold,
                                modifier = Modifier.size(16.dp)
                            )
                        }

                        // Large Arabic Text
                        Text(
                            text = arabicLine,
                            fontFamily = FontFamily.Serif,
                            fontSize = 23.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            lineHeight = 36.sp,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        )

                        // Transliteration Text
                        AnimatedVisibility(visible = showTransliteration) {
                            Column {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(1.dp)
                                        .background(ParchmentGold.copy(alpha = 0.3f))
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = translitLine,
                                    fontSize = 13.sp,
                                    fontStyle = FontStyle.Italic,
                                    fontWeight = FontWeight.SemiBold,
                                    color = ParchmentGoldDark,
                                    lineHeight = 20.sp
                                )
                            }
                        }

                        // Turkish Translation Text
                        AnimatedVisibility(visible = showTranslation) {
                            Column {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(1.dp)
                                        .background(ParchmentGold.copy(alpha = 0.3f))
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = turkishLine,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    lineHeight = 22.sp
                                )
                            }
                        }
                    }
                }
            }
        }

        // Key Vocabulary Section ("Hikayedeki Önemli Kelimeler")
        if (vocabList.isNotEmpty()) {
            ParchmentCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = " Hikayedeki Önemli Kelimeler",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Text(
                        text = "Hikayede geçen temel kelimeler ve Türkçe karşılıkları:",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                    )

                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        vocabList.forEach { (arabicWord, turkishMeaning) ->
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(MaterialTheme.colorScheme.surfaceVariant)
                                    .border(1.dp, ParchmentGold, RoundedCornerShape(8.dp))
                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = arabicWord,
                                        fontFamily = FontFamily.Serif,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "=",
                                        fontSize = 12.sp,
                                        color = ParchmentGoldDark
                                    )
                                    Text(
                                        text = turkishMeaning,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Complete Progress Button
        Button(
            onClick = onToggleCompleted,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (story.isCompleted) EmeraldManuscript else ManuscriptDeepBrown,
                contentColor = ParchmentTextWhite
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.padding(vertical = 4.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = null,
                    tint = if (story.isCompleted) ParchmentTextWhite else ParchmentTextGold,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (story.isCompleted) "Hikaye Tamamlandı ✓ (Tekrar İşaretle)" else "Okundu Olarak İşaretle / Tamamla (+15 XP)",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = ParchmentTextWhite
                )
            }
        }
    }
}

@Preview(showBackground = true, name = "Light Mode")
@Preview(
    showBackground = true,
    name = "Dark Mode",
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun StoryDetailScreenPreview() {
    val sampleStory = StoryEntity(
        id = 1,
        titleArabic = "الْأَرْنَبُ وَالسَّلَحْفَاةُ",
        titleTurkish = "Tavşan ile Kaplumbağa",
        level = 1,
        category = "Fabl & Masal",
        contentArabic = "فِي يَوْمٍ مِنَ الْأَيَّامِ، كَانَ الْأَرْنَبُ يَفْتَخِرُ بِسُرْعَتِهِ.\nقَالَ لِلْسَّلَحْفَاةِ: أَنْتِ بَطِيئَةٌ جِدًّا!",
        contentTransliteration = "Fi yewmin minel-eyyâmi, kânel-ernebu yeftekhiru bi-sur'atihî.\nKâle lis-sulahfâti: enti batîetun cidden!",
        contentTurkish = "Günlerden bir gün, tavşan hızıyla övünüyordu.\nKaplumbağaya şöyle dedi: Sen çok yavaşsın!",
        keyVocabulary = "الْأَرْنَبُ: Tavşan, السَّلَحْفَاةُ: Kaplumbağa, سُرْعَةٌ: Hız",
        iconResName = "",
        isCompleted = false
    )

    ArapcakelimeogreniyorumTheme {
        Surface {
            StoryDetailContent(
                story = sampleStory,
                showTransliteration = true,
                showTranslation = true,
                onToggleTransliteration = {},
                onToggleTranslation = {},
                onToggleCompleted = {},
                onBack = {}
            )
        }
    }
}
