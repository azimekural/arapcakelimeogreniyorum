package com.azimut.arapcakelimeogreniyorum.data

import com.azimut.arapcakelimeogreniyorum.data.local.seed.InitialDataSeed
import com.azimut.arapcakelimeogreniyorum.ui.components.getFlashcardAnimalInfo
import com.azimut.arapcakelimeogreniyorum.ui.components.getFlashcardProfessionInfo
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class InitialDataSeedUnitTest {

    @Test
    fun testAlphabetSeedData_contains28Letters() {
        val alphabet = InitialDataSeed.alphabetList
        assertEquals(28, alphabet.size)

        // Verify first (Elif) and last (Ya)
        assertEquals("Elif", alphabet.first().nameTurkish)
        assertEquals("Ye", alphabet.last().nameTurkish)

        // Verify explicit IDs and letter uniqueness
        val ids = alphabet.map { it.id }
        assertEquals(28, ids.toSet().size)
        assertTrue(ids.all { it > 0 })

        val uniqueLetters = alphabet.map { it.letterArabic }.toSet()
        assertEquals(28, uniqueLetters.size)
    }

    @Test
    fun testDiacriticsSeedData_containsRequiredHarekeler() {
        val diacritics = InitialDataSeed.diacriticList
        assertTrue(diacritics.size >= 8)

        val names = diacritics.map { it.nameTurkish }
        assertTrue(names.any { it.contains("Üstün") })
        assertTrue(names.any { it.contains("Esre") })
        assertTrue(names.any { it.contains("Ötre") })
        assertTrue(names.any { it.contains("Cezm") })
        assertTrue(names.any { it.contains("Şedde") })
        assertTrue(names.any { it.contains("Tenvin") })

        // Verify explicit IDs
        val ids = diacritics.map { it.id }
        assertEquals(diacritics.size, ids.toSet().size)
        assertTrue(ids.all { it > 0 })
    }

    @Test
    fun testVocabularySeedData_containsSpecificRequiredItems() {
        val vocab = InitialDataSeed.vocabularyList
        assertTrue(vocab.isNotEmpty())

        // Verify explicit IDs
        val ids = vocab.map { it.id }
        assertEquals(vocab.size, ids.toSet().size)
        assertTrue(ids.all { it > 0 })

        // Check daily phrases with gender notes
        val maIsmuke = vocab.find { it.arabicText == "مَا اسْمُكَ؟" }
        assertNotNull(maIsmuke)
        assertEquals("Erkeklere hitap ederken", maIsmuke?.genderNote)

        val maIsmuki = vocab.find { it.arabicText == "مَا اسْمُكِ؟" }
        assertNotNull(maIsmuki)
        assertEquals("Kadınlara hitap ederken", maIsmuki?.genderNote)

        // Check prayer terms
        val ishaPrayer = vocab.find { it.transliteration == "Salâtü'l-İşâ" }
        assertNotNull(ishaPrayer)
        assertEquals("Yatsı Namazı", ishaPrayer?.turkishMeaning)

        // Check categories present
        val categories = vocab.map { it.category }.toSet()
        assertTrue(categories.contains("Günlük Konuşma"))
        assertTrue(categories.contains("Edatlar"))
        assertTrue(categories.contains("Şahıs Zamirleri"))
        assertTrue(categories.contains("İşaret Zamirleri"))
        assertTrue(categories.contains("Aile Üyeleri"))
        assertTrue(categories.contains("Ev & Eşyalar"))
        assertTrue(categories.contains("Okul & Eğitim"))
        assertTrue(categories.contains("Hava Durumu"))
        assertTrue(categories.contains("Gündelik İhtiyaçlar & Temizlik"))
        assertTrue(categories.contains("Yaşlar & Kişisel Bilgiler"))
        assertTrue(categories.contains("Sayılar (1-100)") || categories.contains("Sayılar"))
        assertTrue(categories.contains("Zaman & Günler"))
        assertTrue(categories.contains("Renkler"))
        assertTrue(categories.contains("Yönler & Konumlar"))
        assertTrue(categories.contains("Alışveriş & Restoran"))
        assertTrue(categories.contains("Ulaşım & Yolculuk"))
        assertTrue(categories.contains("Sıfatlar & Duygular"))
        assertTrue(categories.contains("Meslekler"))
        assertTrue(categories.contains("Dini & İbadet Terimleri"))
        assertTrue(categories.contains("Hayvanlar"))
    }

    @Test
    fun testAnimalSeedData_keysAndIllustrationsMappedCorrectly() {
        val vocab = InitialDataSeed.vocabularyList
        val animalItems = vocab.filter { it.category == "Hayvanlar" }

        val expectedAnimalKeys = listOf(
            "animal_lion", "animal_cat", "animal_dog", "animal_camel",
            "animal_bird", "animal_fish", "animal_elephant", "animal_horse",
            "animal_rabbit", "animal_sheep", "animal_cow"
        )

        val actualKeys = animalItems.map { it.imageResourceName }
        for (key in expectedAnimalKeys) {
            assertTrue("Expected animal key $key in seed data", actualKeys.contains(key))
        }

        // Verify illustration info resolves for each animal item
        for (item in animalItems) {
            val animalInfo = getFlashcardAnimalInfo(item.imageResourceName, item.arabicText, item.category, item.turkishMeaning)
            assertNotNull("Animal info should not be null for ${item.turkishMeaning}", animalInfo)
            assertTrue("Emoji should not be empty for ${item.turkishMeaning}", animalInfo?.emoji?.isNotEmpty() == true)
        }
    }

    @Test
    fun testProfessionSeedData_keysAndIllustrationsMappedCorrectly() {
        val vocab = InitialDataSeed.vocabularyList
        val professionItems = vocab.filter { it.category == "Meslekler" }

        val expectedProfessionKeys = listOf(
            "profession_doctor", "profession_engineer", "profession_teacher",
            "profession_police", "profession_lawyer", "profession_chef",
            "profession_student", "profession_merchant"
        )

        val actualKeys = professionItems.map { it.imageResourceName }
        for (key in expectedProfessionKeys) {
            assertTrue("Expected profession key $key in seed data", actualKeys.contains(key))
        }

        // Verify illustration info resolves for each profession item
        for (item in professionItems) {
            val profInfo = getFlashcardProfessionInfo(item.imageResourceName, item.arabicText, item.category, item.turkishMeaning)
            assertNotNull("Profession info should not be null for ${item.turkishMeaning}", profInfo)
            assertTrue("Emoji should not be empty for ${item.turkishMeaning}", profInfo?.emoji?.isNotEmpty() == true)
        }
    }

    @Test
    fun testQuizQuestionsSeedData_containsPlacementAndDailyQuizzes() {
        val questions = InitialDataSeed.quizQuestionList
        assertTrue(questions.isNotEmpty())

        // Verify explicit IDs
        val ids = questions.map { it.id }
        assertEquals(questions.size, ids.toSet().size)
        assertTrue(ids.all { it > 0 })

        val placementQuestions = questions.filter { it.quizType == "PLACEMENT" }
        assertTrue(placementQuestions.size >= 5)

        val dailyQuestions = questions.filter { it.quizType == "DAILY" }
        assertTrue(dailyQuestions.isNotEmpty())
    }
}
