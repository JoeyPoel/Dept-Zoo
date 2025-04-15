//package com.example.lionkings.data.api.util
//
//import com.example.lionkings.data.model.News
//import com.example.lionkings.data.model.NewsCategory
//import com.example.lionkings.repository.NewsRepository
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.withContext
//import java.util.Date
//
//class DummyNewsData {
//    suspend fun seed(newsRepository: NewsRepository) = withContext(Dispatchers.IO) {
//        val aarde = "Aarde"
//        val mol = "Mol"
//        val pinguin = "Pinguïn"
//
//        val dummyNewsList = listOf(
//            News(
//                id = 1,
//                title = "Nieuwe leeuw geboren!",
//                description = "In het savannegebied is vanochtend een leeuwenwelpje geboren.",
//                image = "https://example.com/images/leeuwtje.jpg",
//                animalIds = listOf(aarde),
//                category = NewsCategory.ANIMALS,
//                date = Date()
//            ),
//            News(
//                id = 2,
//                title = "Timon viert verjaardag",
//                description = "Onze favoriete stokstaartje Timon is vandaag 4 jaar geworden!",
//                image = "https://example.com/images/timon.jpg",
//                animalIds = listOf(timonId),
//                category = NewsCategory.EVENT,
//                date = Date()
//            ),
//            News(
//                id = 3,
//                title = "Nieuwe panda gearriveerd",
//                description = "Een jonge panda uit China is vandaag aangekomen in onze dierentuin.",
//                image = "https://example.com/images/panda.jpg",
//                animalIds = emptyList(), // later koppelen
//                category = NewsCategory.GENERAL,
//                date = Date()
//            )
//        )
//
//        dummyNewsList.forEach { news ->
//            newsRepository.addNews(news)
//        }
//    }
//}