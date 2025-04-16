package com.example.lionkings.data.api.util

import com.example.lionkings.data.model.Animal
import com.example.lionkings.data.model.News
import com.example.lionkings.data.model.NewsCategory
import com.example.lionkings.repository.AnimalRepository
import com.example.lionkings.repository.NewsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Date

class DummyNewsData {
    private val _animalRepository: AnimalRepository = AnimalRepository()

    /**
     * This function creates a list of dummy news items and stores it into the firestore database.
     * @author Rowen Zaal.
     */
    suspend fun seed(newsRepository: NewsRepository) = withContext(Dispatchers.IO) {
        val lion: Animal? = _animalRepository.getAnimalByName("Leeuw").getOrNull()
        val aarde: Animal? = _animalRepository.getAnimalByName("Aarde").getOrNull()
        val pinguin: Animal? = _animalRepository.getAnimalByName("Pinguïn").getOrNull()

        val dummyNewsList = listOf(
            News(
                title = "Nieuwe leeuw geboren!",
                description = "In het savannegebied is vanochtend een leeuwenwelpje geboren.",
                image = "https://example.com/images/leeuwtje.jpg",
                animals = lion?.let { listOf(it) } ?: emptyList(),
                category = NewsCategory.ANIMALS,
                date = Date()
            ),
            News(
                title = "Planeet aarde viert verjaardag",
                description = "Onze favoriete planeet Aarde is vandaag 4 jaar geworden!",
                image = "https://example.com/images/timon.jpg",
                animals = aarde?.let { listOf(it) } ?: emptyList(),
                category = NewsCategory.ANIMALS,
                date = Date()
            ),
            News(
                title = "Nieuwe pinguïn gearriveerd",
                description = "Een jonge pinguïn uit de noordpool is vandaag aangekomen in onze dierentuin.",
                image = "https://example.com/images/panda.jpg",
                animals = pinguin?.let { listOf(it) } ?: emptyList(),
                category = NewsCategory.ANIMALS,
                date = Date()
            )
        )

        dummyNewsList.forEach { news ->
            newsRepository.addNewsItem(news)
        }
    }
}