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
            text = "Artis, de beroemde dierentuin in Amsterdam, heeft onlangs een speciale bijentuin geopend waar bezoekers van alle leeftijden een unieke en leerzame ervaring kunnen opdoen. In deze bijentuin staat het belang van bijen centraal; het is een plek waar men niet alleen meer leert over het leven van deze belangrijke insecten, maar ook begrijpt hoe cruciaal zij zijn voor onze natuur en voedselvoorziening. Bezoekers krijgen de kans om met eigen ogen een echte bijenkast van dichtbij te bekijken, waarbij ze de mogelijkheid hebben om te zien hoe de bijen samenwerken, honing maken en hun kolonie organiseren. Deze bijzondere tuin is ontworpen om bewustwording te vergroten over de bedreigingen waar bijen mee te maken hebben, zoals verlies van leefomgeving en pesticidengebruik, en stimuleert mensen om actie te ondernemen om bijen te beschermen. Naast educatieve informatie en interactieve displays kunnen bezoekers ook deelnemen aan rondleidingen en workshops, waarbij deskundigen uitleg geven over het houden van bijen en het belang van biodiversiteit. Deze bijentuin is daarmee niet alleen een plek van vermaak, maar ook een waardevol educatief initiatief dat bijdraagt aan de bescherming van bijen en het milieu."
        ),
        Blog(
            imageUrl = "artis_earth_day_opruimactie.jpg",
            title = "Earth Day: opruimactie rondom Artis",
            date = Date(),
            text = "Doe mee aan de opruimactie in het park naast Artis op Earth Day. Na afloop is er een lezing over duurzaamheid en natuurbescherming. Gratis voor bezoekers."
        )
    )
}