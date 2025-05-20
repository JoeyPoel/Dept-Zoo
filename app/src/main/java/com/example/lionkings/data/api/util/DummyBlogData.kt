package com.example.lionkings.data.api.util

import com.example.lionkings.data.model.Blog
import java.util.Date

class DummyBlogData {
    val sampleBlogs = listOf(
        Blog(
            imageUrl = "artis_giraffe_geboorte.jpg",
            title = "Babygiraf geboren in Artis",
            date = Date(),
            text = "In Artis is vanochtend een babygiraf geboren! Het dier maakt het goed en loopt al rond naast zijn moeder. Bezoekers kunnen het kleintje vanaf dit weekend bewonderen."
        ),
        Blog(
            imageUrl = "artis_avondopenstelling.jpg",
            title = "Avondopenstelling: Artis in het donker",
            date = Date(),
            text = "Artis is deze zomer elke zaterdagavond geopend voor 'ZOOmeravonden'. Geniet van livemuziek, verhalen en speciale voermomenten bij schemerlicht."
        ),
        Blog(
            imageUrl = "artis_leeuwenverblijf_renovatie.jpg",
            title = "Renovatie leeuwenverblijf gestart",
            date = Date(),
            text = "Het leeuwenverblijf in Artis wordt vernieuwd! De nieuwe inrichting biedt meer ruimte en uitdaging voor de dieren. De renovatie duurt ongeveer drie maanden."
        ),
        Blog(
            imageUrl = "artis_bijentuin.jpg",
            title = "Nieuwe bijentuin geopend in Artis",
            date = Date(),
            text = "Artis heeft een speciale bijentuin geopend. Bezoekers leren hier over het belang van bijen en kunnen een echte bijenkast van dichtbij bekijken."
        ),
        Blog(
            imageUrl = "artis_earth_day_opruimactie.jpg",
            title = "Earth Day: opruimactie rondom Artis",
            date = Date(),
            text = "Doe mee aan de opruimactie in het park naast Artis op Earth Day. Na afloop is er een lezing over duurzaamheid en natuurbescherming. Gratis voor bezoekers."
        )
    )
}