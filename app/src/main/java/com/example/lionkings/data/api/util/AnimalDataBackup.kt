package com.example.lionkings.data.api.util

import com.example.lionkings.data.model.Animal
import com.example.lionkings.data.model.Habitat
import com.example.lionkings.data.model.Range
import com.example.lionkings.data.model.Weight
import com.example.lionkings.data.model.Zone
import com.google.firebase.firestore.GeoPoint

class AnimalDataBackup {

    val zones = listOf(
        Zone(name = "Apenland", color = "#EE7733", location = GeoPoint(52.367055467013884, 4.9147768134906515), textColor = "#000000").apply {
            habitats = listOf(
                Habitat("Grote Apen", this, GeoPoint(52.36707968676012, 4.9148018012739225)).apply {
                    animals = listOf(
                        Animal("Bonobo", this,
                            "De Bonobo is een van de grootste mensapen. Hij leeft in de regenwouden van Congo.\n" +
                                    "Zijn gedrag is vaak vreedzaam en sociaal.\n" +
                                    "Ze gebruiken gereedschap om voedsel te verkrijgen.\n" +
                                    "Bonobo's hebben een intense groepsdynamiek en communiceren veel via gebaren.",
                            "Bonobo.png",
                            Weight(Range(32.0, 60.0), Range(30.0, 55.0)),
                            Range(15.0, 45.0),
                            Range(12.0, 18.0))
                    )
                },
                Habitat("Kleine Apen", this, GeoPoint(52.367434517732526, 4.914537506325689)).apply {
                    animals = listOf(
                        Animal("Witte Handpenseel", this,
                            "De witte handpenseel is een klein apensoort die voornamelijk in de bomen leeft.\n" +
                                    "Hij heeft opvallende witte vacht aan de handen en voeten.\n" +
                                    "Deze apen zijn zeer behendig en maken gebruik van hun lange staarten.\n" +
                                    "Ze leven in groepen en communiceren met geluiden.",
                            "WitteHandpenseel.png",
                            Weight(Range(0.8, 1.4), Range(0.6, 1.2)),
                            Range(3.0, 8.0),
                            Range(10.0, 12.0))
                    )
                },
                Habitat("Primaten", this).apply {
                    animals = listOf(
                        Animal("Gorilla", this,
                            "De Gorilla is een van de grootste apen ter wereld. Ze zijn voornamelijk herbivoor.\n" +
                                    "Ze leven in het tropische regenwoud van Centraal-Afrika.\n" +
                                    "Gorilla's communiceren via geluiden, lichaamstaal en gezichtsuitdrukkingen.\n" +
                                    "Ze hebben sterke sociale banden binnen hun groep.",
                            "Gorilla.png",
                            Weight(Range(140.0, 200.0), Range(120.0, 180.0)),
                            Range(20.0, 40.0),
                            Range(12.0, 18.0))
                    )
                },
                Habitat("Klimapenkermonkey", this).apply {
                    animals = listOf(
                        Animal("Spider Monkey", this,
                            "De Spider Monkey is een opvallende apensoort met lange ledematen en een staart.\n" +
                                    "Ze komen voor in het regenwoud van Midden-Amerika.\n" +
                                    "Deze apen kunnen uitstekend klimmen en slingeren van tak naar tak.\n" +
                                    "Ze gebruiken hun staart om te balanceren en voedsel te verzamelen.",
                            "SpiderMonkey.png",
                            Weight(Range(8.0, 10.0), Range(6.0, 8.0)),
                            Range(10.0, 15.0),
                            Range(8.0, 12.0))
                    )
                },
                Habitat("Houtkapapen", this).apply {
                    animals = listOf(
                        Animal("Kapucijnaap", this,
                            "De Kapucijnaap is een zeer intelligente soort uit Zuid-Amerika.\n" +
                                    "Ze leven voornamelijk in de regenwouden en staan bekend om hun nieuwsgierigheid.\n" +
                                    "Kapucijnen gebruiken stenen om hun voedsel open te breken.\n" +
                                    "Ze hebben een complexe sociale structuur en communiceren met geluiden.",
                            "Kapucijnaap.png",
                            Weight(Range(3.0, 4.5), Range(2.5, 4.0)),
                            Range(6.0, 15.0),
                            Range(10.0, 16.0))
                    )
                }
            )
        },

        Zone(name = "Aquarium", color = "#1177DD", location = GeoPoint(52.364691870181645, 4.9175791718653326), textColor = "#000000").apply {
            habitats = listOf(
                Habitat("Zeezoogdieren", this, GeoPoint(52.36451493082438, 4.918298700008243)).apply {
                    animals = listOf(
                        Animal("Walrus", this,
                            "De Walrus is een grote zeezoogdier die bekend staat om zijn indrukwekkende slagtanden.\n" +
                                    "Ze leven in de koude wateren van de Noordpool en de Beringzee.\n" +
                                    "Walrussen gebruiken hun slagtanden om zich voort te bewegen op ijs.\n" +
                                    "Ze eten voornamelijk schelpdieren en vissen.",
                            "Walrus.png",
                            Weight(Range(400.0, 1200.0), Range(300.0, 800.0)),
                            Range(10.0, 30.0),
                            Range(16.0, 22.0))
                    )
                },
                Habitat("Tropische Vissen", this, GeoPoint(52.36471652207749, 4.917566663425543)).apply {
                    animals = listOf(
                        Animal("Neon Tetra", this,
                            "De Neon Tetra is een kleine vis die bekend staat om zijn felblauwe en rode kleur.\n" +
                                    "Ze komen voor in de rivieren van Zuid-Amerika en zwemmen in scholen.\n" +
                                    "Deze vissen zijn vredelievend en leven in rustige wateren.\n" +
                                    "Neon Tetra's worden vaak gehouden in aquaria door hun kleur en gedrag.",
                            "NeonTetra.png",
                            Weight(Range(0.001, 0.005), Range(0.002, 0.006)),
                            Range(2.0, 4.0),
                            Range(1.0, 2.0))
                    )
                },
                Habitat("Diepzee", this).apply {
                    animals = listOf(
                        Animal("Anglerfish", this,
                            "De Anglerfish is een vis die diep in de oceaan leeft en bekend staat om zijn 'lichtorgaan'.\n" +
                                    "Ze gebruiken dit licht om prooi aan te trekken in het donkere water.\n" +
                                    "De Anglerfish heeft een angstaanjagende verschijning door zijn grote mond.\n" +
                                    "Ze leven op grote diepte, waar de druk extreem hoog is.",
                            "Anglerfish.png",
                            Weight(Range(2.0, 8.0), Range(1.0, 5.0)),
                            Range(10.0, 15.0),
                            Range(0.5, 2.0))
                    )
                },
                Habitat("Koraalrif", this).apply {
                    animals = listOf(
                        Animal("Clownvis", this,
                            "De Clownvis is een vis die symbiotisch leeft met zeeanemonen.\n" +
                                    "Ze zijn bekend door hun feloranje kleur met witte banden.\n" +
                                    "Clownvissen gebruiken de tentakels van de zeeanemoon voor bescherming.\n" +
                                    "Ze kunnen ook communiceren met geluiden onder water.",
                            "Clownvis.png",
                            Weight(Range(0.01, 0.1), Range(0.01, 0.09)),
                            Range(5.0, 15.0),
                            Range(1.0, 3.0))
                    )
                },
                Habitat("Zeepaardjes", this).apply {
                    animals = listOf(
                        Animal("Zeepaardje", this,
                            "Zeepaardjes hebben een unieke vorm en een buigzame nek.\n" +
                                    "Ze zwemmen rechtop en gebruiken hun staart om zich vast te grijpen.\n" +
                                    "Ze komen voor in ondiepe zeeën en zijn bekend om hun monogame relaties.\n" +
                                    "Zeepaardjes dragen de eieren van de vrouwtjes in hun buidel.",
                            "Zeepaardje.png",
                            Weight(Range(0.02, 0.03), Range(0.01, 0.02)),
                            Range(1.0, 5.0),
                            Range(2.0, 4.0))
                    )
                }
            )
        },

        Zone(name = "Europese Gieren", color ="#882255", location = GeoPoint(52.365650146992564, 4.918249009281416), textColor = "#FFFFFF").apply {
            habitats = listOf(
                Habitat("Valken", this, GeoPoint(52.36576662512024, 4.917905040582329)).apply {
                    animals = listOf(
                        Animal("Grijze Wouw", this,
                            "De Grijze Wouw is een indrukwekkende roofvogel uit de familie van de valken.\n" +
                                    "Hij heeft een grijze kleur en lange vleugels, ideaal voor het jagen op kleine dieren.\n" +
                                    "Deze vogel is zeer behendig en maakt scherpe bochten in de lucht.\n" +
                                    "Grijze Wouwen leven in bossen en open graslanden.",
                            "GrijzeWouw.png",
                            Weight(Range(0.9, 2.2), Range(0.8, 2.0)),
                            Range(15.0, 25.0),
                            Range(5.0, 10.0))
                    )
                },
                Habitat("Gieren", this, GeoPoint(52.365553709795655, 4.918178625888208)).apply {
                    animals = listOf(
                        Animal("Lammergier", this,
                            "De Lammergier is een grote gier die bekendstaat om zijn indrukwekkende snavel.\n" +
                                    "Deze vogel eet voornamelijk botten en kan de botten uit de lucht laten vallen.\n" +
                                    "Lammergieren hebben een karakteristieke lichtbruine kleur met witte veren.\n" +
                                    "Ze leven in de bergen van Zuid-Europa en Azië.",
                            "Lammergier.png",
                            Weight(Range(3.5, 8.0), Range(3.0, 7.0)),
                            Range(10.0, 30.0),
                            Range(10.0, 20.0))
                    )
                },
                Habitat("Roofvogels", this).apply {
                    animals = listOf(
                        Animal("Steenarend", this,
                            "De Steenarend is een van de grootste roofvogels die in bergen en kliffen leeft.\n" +
                                    "Ze hebben scherpe klauwen en een sterke snavel, waarmee ze prooi vangen.\n" +
                                    "Deze arend heeft een indrukwekkend spanwijdte en krachtige vleugels.\n" +
                                    "Steenarenden leven solitair en jagen vaak op kleine zoogdieren.",
                            "Steenarend.png",
                            Weight(Range(3.0, 6.0), Range(2.5, 5.0)),
                            Range(15.0, 35.0),
                            Range(10.0, 18.0))
                    )
                },
                Habitat("Dwergaars", this).apply {
                    animals = listOf(
                        Animal("Rode Wouw", this,
                            "De Rode Wouw is een middelgrote roofvogel met een opvallend rode kleur.\n" +
                                    "Ze jagen voornamelijk op kleine zoogdieren en vogels.\n" +
                                    "Rode Wouwen leven vaak in bosrijke gebieden en graslanden.\n" +
                                    "Deze vogels maken gebruik van thermiek om lange afstanden te vliegen.",
                            "RodeWouw.png",
                            Weight(Range(1.2, 2.5), Range(1.0, 2.2)),
                            Range(10.0, 30.0),
                            Range(8.0, 15.0))
                    )
                },
                Habitat("Aasgieren", this).apply {
                    animals = listOf(
                        Animal("Witkopgier", this,
                            "De Witkopgier is een grote gier die bekendstaat om zijn indrukwekkende witte kop.\n" +
                                    "Ze eten voornamelijk kadavers en dragen bij aan het opruimen van het ecosysteem.\n" +
                                    "Witkopgieren zijn inheemse vogels van Zuid-Afrika en hebben een krachtige snavel.\n" +
                                    "Ze leven in groepen en gebruiken thermiek om lange afstanden te vliegen.",
                            "Witkopgier.png",
                            Weight(Range(6.0, 12.0), Range(5.0, 10.0)),
                            Range(12.0, 30.0),
                            Range(10.0, 20.0))
                    )
                }
            )
        },

        Zone(name = "Grote Miereneters", color = "#332288", location = GeoPoint(52.36593840505595, 4.914823269353447), textColor = "#FFFFFF").apply {
            habitats = listOf(
                Habitat("Miereneters", this, GeoPoint(52.365948733143355, 4.915146236991895)).apply {
                    animals = listOf(
                        Animal("Grote Miereneter", this,
                            "De Grote Miereneter is een opmerkelijk dier dat zijn lange tong gebruikt om mieren te vangen.\n" +
                                    "Ze hebben een sterk ontwikkeld reukvermogen en een dik vacht die bescherming biedt.\n" +
                                    "Grote Miereneters leven in tropische bossen en graslanden in Zuid-Amerika.\n" +
                                    "Ze voeden zich voornamelijk met mieren en termieten.",
                            "GroteMiereneter.png",
                            Weight(Range(35.0, 55.0), Range(25.0, 50.0)),
                            Range(15.0, 25.0),
                            Range(10.0, 20.0))
                    )
                },
                Habitat("Insectenetende Zoogdieren", this).apply {
                    animals = listOf(
                        Animal("Ant Bear", this,
                            "De Ant Bear is een zoogdier dat veel lijkt op de Miereneter maar kleiner is.\n" +
                                    "Ze gebruiken hun scherpe klauwen om in de grond te graven en insecten te vinden.\n" +
                                    "Ze leven in open gebieden zoals graslanden en gebruiken hun geur om mieren te vinden.\n" +
                                    "Het dieet bestaat voornamelijk uit insecten zoals mieren en termieten.",
                            "AntBear.png",
                            Weight(Range(6.0, 10.0), Range(5.0, 8.0)),
                            Range(8.0, 20.0),
                            Range(4.0, 10.0))
                    )
                },
                Habitat("Tropische Grondzoogdieren", this).apply {
                    animals = listOf(
                        Animal("Neushoornmiereneter", this,
                            "De Neushoornmiereneter heeft een stevige snuit en lange klauwen.\n" +
                                    "Ze graven in de grond om mieren en termieten te vinden.\n" +
                                    "Deze dieren zijn inheems in de bossen van Zuid-Amerika.\n" +
                                    "Ze gebruiken hun scherpe klauwen om in nesten te breken en bij hun voedsel te komen.",
                            "Neushoornmiereneter.png",
                            Weight(Range(15.0, 30.0), Range(10.0, 25.0)),
                            Range(10.0, 25.0),
                            Range(8.0, 16.0))
                    )
                },
                Habitat("Ondergrondse Levens", this).apply {
                    animals = listOf(
                        Animal("Echte Miereneter", this,
                            "De Echte Miereneter leeft in de bossen en graslanden van Zuid-Amerika.\n" +
                                    "Ze gebruiken hun lange tong en scherpe klauwen om mieren en termieten te vangen.\n" +
                                    "Deze dieren hebben een robuust en felgekleurd uiterlijk.\n" +
                                    "Ze leven in grote gebieden en kunnen zich goed aanpassen aan verschillende omgevingen.",
                            "EchteMiereneter.png",
                            Weight(Range(25.0, 50.0), Range(20.0, 45.0)),
                            Range(10.0, 25.0),
                            Range(5.0, 15.0))
                    )
                },
                Habitat("Insectenvangers", this).apply {
                    animals = listOf(
                        Animal("Miereneter Vrouw", this,
                            "De vrouwelijke miereneter heeft dezelfde kenmerken als de mannelijke miereneter.\n" +
                                    "Ze is kleiner maar even effectief in het vangen van mieren en termieten.\n" +
                                    "Ze heeft een uitstekende geurzin en een sterke klauw om hun voedsel te vangen.\n" +
                                    "De miereneter is een belangrijk dier in het ecosysteem vanwege zijn voedselkeuze.",
                            "MiereneterVrouw.png",
                            Weight(Range(30.0, 50.0), Range(20.0, 45.0)),
                            Range(10.0, 25.0),
                            Range(7.0, 15.0))
                    )
                }
            )
        },

        Zone(name = "Heimans-Eik", color = "#8F4007", location = GeoPoint(0.0,0.0), textColor = "#FFFFFF").apply {
            habitats = listOf(
                Habitat("Bosdieren", this, GeoPoint(52.36494428041399, 4.91863971526674)).apply {
                    animals = listOf(
                        Animal("Hert", this,
                            "Het Hert is een prachtig dier dat voorkomt in bossen en graslanden.\n" +
                                    "Ze hebben een imposante set gewei, die mannen gebruiken tijdens de paartijd.\n" +
                                    "Herten eten gras, bladeren en fruit, afhankelijk van het seizoen.\n" +
                                    "Ze zijn snel en kunnen grote afstanden afleggen op zoek naar voedsel.",
                            "Hert.png",
                            Weight(Range(50.0, 130.0), Range(45.0, 110.0)),
                            Range(10.0, 30.0),
                            Range(8.0, 15.0))
                    )
                },
                Habitat("Eekhoorns", this, GeoPoint(52.36494428041399, 4.918135459997081)).apply {
                    animals = listOf(
                        Animal("Eekhoorn", this,
                            "Eekhoorns zijn kleine zoogdieren die bekend staan om hun behendigheid en snelheid.\n" +
                                    "Ze verzamelen noten en zaden om op te slaan voor de winter.\n" +
                                    "Eekhoorns hebben een lange, pluizige staart en een scherpe geurzin.\n" +
                                    "Ze leven voornamelijk in bomen, maar kunnen ook op de grond voedsel zoeken.",
                            "Eekhoorn.png",
                            Weight(Range(0.1, 0.5), Range(0.05, 0.4)),
                            Range(3.0, 10.0),
                            Range(5.0, 8.0))
                    )
                },
                Habitat("Bosvolgers", this).apply {
                    animals = listOf(
                        Animal("Vos", this,
                            "De Vos is een slimme en wendbare carnivoor die leeft in bossen en open gebieden.\n" +
                                    "Ze hebben een dikke vacht en een scherpe neus om prooi te vinden.\n" +
                                    "Vossen jagen meestal 's nachts en eten kleine zoogdieren, vogels en fruit.\n" +
                                    "Ze zijn zeer flexibel en kunnen zich snel aanpassen aan verschillende omgevingen.",
                            "Vos.png",
                            Weight(Range(3.5, 9.0), Range(3.0, 8.0)),
                            Range(10.0, 20.0),
                            Range(7.0, 12.0))
                    )
                },
                Habitat("Nachtdieren", this).apply {
                    animals = listOf(
                        Animal("Uil", this,
                            "De Uil is een nachtdier dat bekend staat om zijn scherpe ogen en gehoor.\n" +
                                    "Uilen jagen voornamelijk op kleine zoogdieren en andere vogels.\n" +
                                    "Ze gebruiken hun scherpe klauwen en snavel om prooi te vangen.\n" +
                                    "Uilen zijn uitstekende jagers door hun stille vlucht en scherpe zintuigen.",
                            "Uil.png",
                            Weight(Range(0.2, 0.7), Range(0.3, 1.5)),
                            Range(15.0, 40.0),
                            Range(10.0, 20.0))
                    )
                },
                Habitat("Herten", this).apply {
                    animals = listOf(
                        Animal("Damhert", this,
                            "Het Damhert is een soort hert die vaak wordt aangetroffen in bossen en open vlaktes.\n" +
                                    "Damherten hebben een mooi gewei en leven vaak in kleine kuddes.\n" +
                                    "Ze eten gras, kruiden en jonge boompjes in de lente en zomer.\n" +
                                    "Damherten hebben een rustig temperament en kunnen snel rennen bij gevaar.",
                            "Damhert.png",
                            Weight(Range(40.0, 80.0), Range(35.0, 70.0)),
                            Range(10.0, 30.0),
                            Range(6.0, 15.0))
                    )
                }
            )
        },

        Zone(name= "Lemurenland", color = "#00FCCF", location = GeoPoint(52.36680296849226, 4.915292097393541), textColor = "#000000").apply {
            habitats = listOf(
                Habitat("Madagaskar Lemuren", this, GeoPoint(52.3667167567413, 4.9155444461975515)).apply {
                    animals = listOf(
                        Animal("Ringstaartmaki", this,
                            "De Ringstaartmaki is een vrolijke lemuur die bekend staat om zijn gekleurde staart.\n" +
                                    "Deze dieren leven in sociale groepen en communiceren via geluiden en geuren.\n" +
                                    "Ze eten fruit, bladeren en bloemen, en zijn vaak te vinden in de bossen van Madagaskar.\n" +
                                    "Ringstaartmaki's zijn actieve dieren die veel in bomen springen.",
                            "Ringstaartmaki.png",
                            Weight(Range(1.0, 2.5), Range(1.0, 2.3)),
                            Range(5.0, 15.0),
                            Range(8.0, 12.0))
                    )
                },
                Habitat("Indri's", this, GeoPoint(52.36643505922804, 4.915056284181179)).apply {
                    animals = listOf(
                        Animal("Indri", this,
                            "De Indri is de grootste lemuur van Madagaskar en staat bekend om zijn krachtige roep.\n" +
                                    "Ze leven in de bossen van Madagaskar en eten voornamelijk fruit en bladeren.\n" +
                                    "Indri's hebben een opvallend zwart-witte vacht en zijn uitstekende klimmers.\n" +
                                    "Ze hebben sterke sociale banden en communiceren via luide roepen.",
                            "Indri.png",
                            Weight(Range(7.0, 9.0), Range(6.5, 8.5)),
                            Range(15.0, 20.0),
                            Range(12.0, 18.0))
                    )
                },
                Habitat("Sifakas", this).apply {
                    animals = listOf(
                        Animal("Sifaka", this,
                            "De Sifaka is een lemuur die bekendstaat om zijn elegante sprongen en dansbewegingen.\n" +
                                    "Ze leven in de bossen van Madagaskar en eten fruit, bladeren en bloemen.\n" +
                                    "Sifaka's hebben een opvallend wit en bruin vachtpatroon en zijn zeer behendig.\n" +
                                    "Ze springen van boom naar boom en kunnen lange afstanden afleggen.",
                            "Sifaka.png",
                            Weight(Range(4.0, 7.0), Range(4.5, 6.5)),
                            Range(10.0, 18.0),
                            Range(9.0, 14.0))
                    )
                },
                Habitat("Dwarf Lemuren", this).apply {
                    animals = listOf(
                        Animal("Dwerglemuur", this,
                            "De Dwerglemuur is de kleinste lemuursoort en komt voor in de bossen van Madagaskar.\n" +
                                    "Ze zijn nachtactief en voeden zich met fruit, insecten en bloemen.\n" +
                                    "Dwerglemuren hebben een lange staart die hen helpt bij het balanceren.\n" +
                                    "Ze leven meestal solitair, maar kunnen ook in kleine groepen worden aangetroffen.",
                            "Dwerglemuur.png",
                            Weight(Range(0.3, 0.5), Range(0.3, 0.5)),
                            Range(4.0, 10.0),
                            Range(6.0, 9.0))
                    )
                },
                Habitat("Lemuren Woud", this).apply {
                    animals = listOf(
                        Animal("Lemuridae", this,
                            "Lemuren van verschillende soorten delen het bos van Madagaskar, hun thuisbasis.\n" +
                                    "Deze dieren zijn bekend om hun nieuwsgierigheid en sociale gedrag.\n" +
                                    "Ze eten voornamelijk fruit, bloemen en insecten, en brengen veel tijd door in bomen.\n" +
                                    "Lemuren communiceren via geluiden en geurmarkeringen.",
                            "Lemuridae.png",
                            Weight(Range(0.5, 2.0), Range(0.3, 1.8)),
                            Range(10.0, 15.0),
                            Range(7.0, 12.0))
                    )
                }
            )
        },

        Zone(name = "Micropia", color= "#E03009", location = GeoPoint(52.36691900881773, 4.912739209833912), textColor = "#FFFFFF").apply {
            habitats = listOf(
                Habitat("Bacteriën", this, GeoPoint(52.366556175080575, 4.912293476644154)).apply {
                    animals = listOf(
                        Animal("E. coli", this,
                            "Escherichia coli is een bacterie die vaak voorkomt in de darmen van mensen en dieren.\n" +
                                    "Sommige stammen kunnen ziekten veroorzaken, terwijl andere onschadelijk zijn.\n" +
                                    "Deze bacteriën spelen een belangrijke rol in de spijsvertering en het afweersysteem.\n" +
                                    "E. coli is een belangrijke onderzoeksonderwerp in microbiologie.",
                            "Ecoli.png",
                            Weight(Range(0.00000002, 0.00000004), Range(0.00000002, 0.00000003)),
                            Range(0.0, 0.0),
                            Range(0.0, 0.0))
                    )
                },
                Habitat("Schimmels", this, GeoPoint(52.36671340139007, 4.91246513801255)).apply {
                    animals = listOf(
                        Animal("Paddenstoel", this,
                            "Paddenstoelen zijn schimmels die belangrijke rol spelen in ecosystemen als afbrekers.\n" +
                                    "Ze helpen bij de afbraak van organisch materiaal en hebben een essentiële rol in de natuur.\n" +
                                    "Paddenstoelen zijn er in veel verschillende vormen en maten, van eetbare tot giftige varianten.\n" +
                                    "Ze worden gebruikt in medicijnen en spelen een cruciale rol in de natuur.",
                            "Paddenstoel.png",
                            Weight(Range(0.005, 1.5), Range(0.003, 1.2)),
                            Range(5.0, 15.0),
                            Range(3.0, 10.0))
                    )
                },
                Habitat("Virussen", this).apply {
                    animals = listOf(
                        Animal("HIV", this,
                            "Het HIV-virus beïnvloedt het immuunsysteem van mensen en kan leiden tot AIDS.\n" +
                                    "Het virus wordt voornamelijk verspreid via bloed, sperma en moedermelk.\n" +
                                    "Er zijn verschillende vormen van HIV, waarvan sommige resistenter zijn tegen behandeling.\n" +
                                    "Hoewel er geen genezing is, kan HIV beheerd worden met antivirale medicatie.",
                            "HIV.png",
                            Weight(Range(0.00000001, 0.00000002), Range(0.00000001, 0.000000015)),
                            Range(0.0, 0.0),
                            Range(0.0, 0.0))
                    )
                },
                Habitat("Archaea", this).apply {
                    animals = listOf(
                        Animal("Methanogen", this,
                            "Methanogenen zijn archaea die methaan produceren als bijproduct van hun metabolisme.\n" +
                                    "Ze komen vaak voor in moerassen, afvalwaterbehandelingsinstallaties en de darmen van dieren.\n" +
                                    "Deze microben spelen een rol in het koolstofcyclus en zijn belangrijk voor de afbraak van organisch materiaal.\n" +
                                    "Methanogenen kunnen extreme omgevingen overleven, zoals hete bronnen en zoutmeren.",
                            "Methanogen.png",
                            Weight(Range(0.00000005, 0.00000008), Range(0.00000004, 0.00000007)),
                            Range(0.0, 0.0),
                            Range(0.0, 0.0))
                    )
                },
                Habitat("Micro-organismen", this).apply {
                    animals = listOf(
                        Animal("Bacteriofaag", this,
                            "Bacteriofagen zijn virussen die bacteriën infecteren en vernietigen.\n" +
                                    "Ze zijn overal in het milieu aanwezig en spelen een belangrijke rol in de natuur.\n" +
                                    "Bacteriofagen kunnen worden gebruikt voor medische toepassingen zoals antibiotica.\n" +
                                    "Ze zijn de kleinste organismen op aarde en beïnvloeden talloze bacteriën.",
                            "Bacteriofaag.png",
                            Weight(Range(0.00000001, 0.00000005), Range(0.00000002, 0.00000005)),
                            Range(0.0, 0.0),
                            Range(0.0, 0.0))
                    )
                }
            )
        },

        Zone(name = "Planetarium",color = "#00143A", location = GeoPoint(52.36754995343493, 4.913336327096881), textColor = "#FFFFFF").apply {
            habitats = listOf(
                Habitat("Planeten", this, GeoPoint(52.36760051020056, 4.913417546920645)).apply {
                    animals = listOf(
                        Animal("Aarde", this,
                            "De Aarde is de planeet waarop wij leven, met een rijke biodiversiteit.\n" +
                                    "De planeet heeft een atmosfeer die het leven ondersteunt, met zuurstof en water.\n" +
                                    "Aarde draait om de zon en heeft een dynamisch klimaat met verschillende ecosystemen.\n" +
                                    "Het is de enige bekende planeet die leven herbergt, van microscopisch klein tot gigantisch groot.",
                            "Aarde.png",
                            Weight(Range(5.97E24, 5.97E24), Range(5.97E24, 5.97E24)),
                            Range(0.0, 0.0),
                            Range(0.0, 0.0))
                    )
                },
                Habitat("Sterren", this, GeoPoint(52.36731279163096, 4.913044844749464)).apply {
                    animals = listOf(
                        Animal("Zon", this,
                            "De Zon is een ster die het centrum van ons zonnestelsel vormt.\n" +
                                    "Het is een hete bol van plasma die licht en warmte uitzendt naar de planeten.\n" +
                                    "De zon heeft een enorme invloed op het klimaat en het leven op aarde.\n" +
                                    "Zonder de Zon zou er geen leven op onze planeet zijn.",
                            "Zon.png",
                            Weight(Range(1.989E30, 1.989E30), Range(1.989E30, 1.989E30)),
                            Range(0.0, 0.0),
                            Range(0.0, 0.0))
                    )
                },
                Habitat("Maan", this).apply {
                    animals = listOf(
                        Animal("Maan", this,
                            "De Maan is de natuurlijke satelliet van de Aarde en speelt een cruciale rol in onze getijden.\n" +
                                    "De Maan beïnvloedt ook het klimaat en heeft een aantrekkingskracht op de Aarde.\n" +
                                    "De Maan is het resultaat van een botsing met een ander hemellichaam miljoenen jaren geleden.\n" +
                                    "Het oppervlak van de Maan is bezaaid met kraters en het is een belangrijk onderzoeksobject.",
                            "Maan.png",
                            Weight(Range(7.35E22, 7.35E22), Range(7.35E22, 7.35E22)),
                            Range(0.0, 0.0),
                            Range(0.0, 0.0))
                    )
                },
                Habitat("Asteroïden", this).apply {
                    animals = listOf(
                        Animal("Ceres", this,
                            "Ceres is de grootste planeetachtige asteroïde in ons zonnestelsel.\n" +
                                    "Het bevindt zich in de asteroïdengordel tussen Mars en Jupiter.\n" +
                                    "Ceres wordt beschouwd als een dwergplaneet en bevat waterijs in zijn ondergrond.\n" +
                                    "Ceres is een belangrijke focus voor onderzoek naar het ontstaan van het zonnestelsel.",
                            "Ceres.png",
                            Weight(Range(9.39E20, 9.39E20), Range(9.39E20, 9.39E20)),
                            Range(0.0, 0.0),
                            Range(0.0, 0.0))
                    )
                },
                Habitat("Galaxieën", this).apply {
                    animals = listOf(
                        Animal("Melkweg", this,
                            "De Melkweg is het sterrenstelsel waarin ons zonnestelsel zich bevindt.\n" +
                                    "Het is een spiraalvormig sterrenstelsel met honderden miljarden sterren.\n" +
                                    "De Melkweg is slechts een van de vele sterrenstelsels in het heelal.\n" +
                                    "Onderzoekers bestuderen het heelal om de oorsprong van sterrenstelsels en planeten te begrijpen.",
                            "Melkweg.png",
                            Weight(Range(1.5E42, 1.5E42), Range(1.5E42, 1.5E42)),
                            Range(0.0, 0.0),
                            Range(0.0, 0.0))
                    )
                }
            )
        },

        Zone(name="Savannah", color= "#FFC33B", location = GeoPoint(52.36663663098758, 4.917910870995459), textColor = "#000000").apply {
            habitats = listOf(
                Habitat("Giraffen", this, GeoPoint(52.36660445135341, 4.918210310760499)).apply {
                    animals = listOf(
                        Animal("Giraffe", this,
                            "De giraffe is het hoogste landdier en komt voor in de savannes van Afrika.\n" +
                                    "Ze voeden zich met de toppen van bomen en hebben een lange nek om bij het voedsel te komen.\n" +
                                    "Giraffen leven in kleine groepen en zijn vaak te vinden in open graslanden.\n" +
                                    "Hun vacht is bedekt met unieke vlekken die hen helpen zich te camoufleren.",
                            "Giraffe.png",
                            Weight(Range(800.0, 1200.0), Range(600.0, 800.0)),
                            Range(24.0, 28.0),
                            Range(18.0, 24.0)),
                        Animal("Zebra", this,
                            "Zebra's zijn wilde dieren die bekend staan om hun zwart-witte strepen.\n" +
                                    "Deze dieren leven in kuddes en eten gras uit de open vlaktes van de savanne.\n" +
                                    "Zebra's communiceren door geluiden te maken en door hun lichaamstaal.\n" +
                                    "Ze gebruiken hun strepen om zich te camoufleren en worden vaak beschermd door andere dieren.",
                            "Zebra.png",
                            Weight(Range(300.0, 400.0), Range(250.0, 350.0)),
                            Range(12.0, 18.0),
                            Range(10.0, 14.0)),
                        Animal("Joey", this,
                            "De Joey is een indrukwekkende antilope die voorkomt in de droogste savannes van Afrika.\n" +
                                    "Ze hebben lange, rechte hoorns die hen helpen zich te verdedigen tegen roofdieren.\n" +
                                    "Gemsbokken kunnen lange periodes zonder water overleven door vocht uit gras te halen.\n" +
                                    "Ze leven in kleine kuddes en gebruiken hun scherpe zintuigen om gevaar te detecteren.",
                            "Gemsbok.png",
                            Weight(Range(220.0, 240.0), Range(150.0, 190.0)),
                            Range(15.0, 20.0),
                            Range(10.0, 18.0)),
                        Animal("Gemsbok", this,
                            "De gemsbok is een indrukwekkende antilope die voorkomt in de droogste savannes van Afrika.\n" +
                                    "Ze hebben lange, rechte hoorns die hen helpen zich te verdedigen tegen roofdieren.\n" +
                                    "Gemsbokken kunnen lange periodes zonder water overleven door vocht uit gras te halen.\n" +
                                    "Ze leven in kleine kuddes en gebruiken hun scherpe zintuigen om gevaar te detecteren.",
                            "Gemsbok.png",
                            Weight(Range(220.0, 240.0), Range(150.0, 190.0)),
                            Range(15.0, 20.0),
                            Range(10.0, 18.0)),


                    )
                },
                Habitat("Leeuwen", this).apply {
                    animals = listOf(
                        Animal("Leeuw", this,
                            "Leeuwen zijn sociale katten die in troepen leven, bekend als een 'troep'.\n" +
                                    "Ze jagen in groepsverband en voeden zich met grotere herbivoren zoals zebra's.\n" +
                                    "Leeuwen hebben een prachtige manen, die de mannelijke exemplaren onderscheiden van de vrouwtjes.\n" +
                                    "Ze komen voor in Afrika en enkele delen van Azië, vooral in open savannes.",
                            "leeuw.png",
                            Weight(Range(150.0, 250.0), Range(120.0, 180.0)),
                            Range(12.0, 16.0),
                            Range(9.0, 15.0))
                    )
                },
                Habitat("Wildebeesten", this).apply {
                    animals = listOf(
                        Animal("Wildebeest", this,
                            "Wildebeesten, of gnoes, zijn grote herbivoren die in kuddes leven.\n" +
                                    "Ze migreren grote afstanden en vormen grote kuddes in de savanne.\n" +
                                    "Deze dieren hebben een robuuste bouw en hun hoorns helpen hen zich te verdedigen.\n" +
                                    "Wildebeesten vormen een belangrijk onderdeel van de voedselketen in de savanne.",
                            "Wildebeest.png",
                            Weight(Range(150.0, 250.0), Range(120.0, 180.0)),
                            Range(18.0, 22.0),
                            Range(15.0, 20.0))
                    )
                },
                Habitat("Neushoorns", this).apply {
                    animals = listOf(
                        Animal("Neushoorn", this,
                            "Neushoorns zijn grote, zwaar gebouwde herbivoren met een of twee hoorns op hun neus.\n" +
                                    "Ze leven in graslanden en savannes in Afrika en Azië.\n" +
                                    "Neushoorns hebben een dikke huid en worden bedreigd door stroperij.\n" +
                                    "Ze zijn solitair en gebruiken hun uitstekende reukzin om gevaar te detecteren.",
                            "Neushoorn.png",
                            Weight(Range(1400.0, 2000.0), Range(1800.0, 2500.0)),
                            Range(16.0, 20.0),
                            Range(12.0, 16.0))
                    )
                },

                Habitat("Kangaroes", this).apply {
                    animals = listOf(
                        Animal("Kangaroe", this,
                            "Kangaroes zijn buideldieren afkomstig uit Australië, maar leven soms ook in savanneachtige omgevingen.\n" +
                                    "Ze gebruiken hun krachtige achterpoten om zich voort te bewegen door te springen.\n" +
                                    "Kangaroes leven in groepen en eten voornamelijk gras.\n" +
                                    "Ze hebben een buidel waarin de jongen worden gedragen na de geboorte.",
                            "Kangaroe.png",
                            Weight(Range(18.0, 40.0), Range(30.0, 90.0)),
                            Range(12.0, 16.0),
                            Range(8.0, 12.0))
                    )
                },

                Habitat("Olifanten", this, GeoPoint(52.36686298978526, 4.917497043738762)).apply {
                    animals = listOf(
                        Animal("Olifant", this,
                            "Olifanten zijn de grootste landdieren op aarde en komen voor in Afrika en Azië.\n" +
                                    "Ze leven in familiegroepen en zijn zeer intelligent.\n" +
                                    "Olifanten gebruiken hun slurf voor communicatie, voedsel, water en verzorging.\n" +
                                    "Ze spelen een cruciale rol in het ecosysteem door bomen om te duwen en paden te creëren.",
                            "Olifant.png",
                            Weight(Range(2700.0, 3500.0), Range(4000.0, 6000.0)),
                            Range(20.0, 24.0),
                            Range(16.0, 20.0))
                    )
                },

                Habitat("Tijgers", this).apply {
                    animals = listOf(
                        Animal("Tijger", this,
                            "Tijgers zijn solitaire roofdieren en staan bekend om hun oranje vacht met zwarte strepen.\n" +
                                    "Ze leven voornamelijk in bossen, maar worden soms gezien in savannegebieden in India.\n" +
                                    "Tijgers zijn uitstekende jagers en gebruiken hun kracht en camouflage om prooien te besluipen.\n" +
                                    "Ze zijn bedreigd door habitatverlies en stroperij.",
                            "Tijger.png",
                            Weight(Range(100.0, 160.0), Range(180.0, 310.0)),
                            Range(14.0, 18.0),
                            Range(10.0, 14.0))
                    )
                }
            )
        },

        Zone(name="Vlinderpaviljoen", color="#FF5AAF", location = GeoPoint(52.36533169295975, 4.920478939982467), textColor = "#000000").apply {
            habitats = listOf(
                Habitat("Vlinders", this, GeoPoint(52.3654214543753, 4.920599511781214)).apply {
                    animals = listOf(
                        Animal("Monarchvlinder", this,
                            "De monarchvlinder is beroemd om zijn lange migraties over duizenden kilometers.\n" +
                                    "Deze vlinder komt voor in Noord-Amerika en reist naar Mexico om de winter door te brengen.\n" +
                                    "De monarchvlinder heeft opvallende oranje en zwarte vleugels.\n" +
                                    "Het is een van de weinige vlinders die zich wagen aan zulke lange migraties.",
                            "Monarchvlinder.png",
                            Weight(Range(0.0001, 0.0005), Range(0.0001, 0.0004)),
                            Range(0.0, 0.0),
                            Range(0.0, 0.0))
                    )
                },
                Habitat("Goudsbloemvlinder", this, GeoPoint(52.36512087239515, 4.920293645999312)).apply {
                    animals = listOf(
                        Animal("Goudsbloemvlinder", this,
                            "De goudsbloemvlinder is een zeldzame soort die vaak te vinden is in tuinen en bossen.\n" +
                                    "Zijn vleugels zijn felgekleurd met een schitterend patroon van oranje en zwart.\n" +
                                    "Deze vlinder voedt zich voornamelijk met nectar uit bloemen.\n" +
                                    "Ze zijn vaak te zien rond de lente en zomer wanneer bloemen bloeien.",
                            "Goudsbloemvlinder.png",
                            Weight(Range(0.00005, 0.0001), Range(0.00003, 0.00009)),
                            Range(0.0, 0.0),
                            Range(0.0, 0.0))
                    )
                },
                Habitat("Buitenwensvlinder", this).apply {
                    animals = listOf(
                        Animal("Buitenwensvlinder", this,
                            "De buitenwensvlinder is een mystieke soort die voorkomt in bepaalde bosgebieden.\n" +
                                    "Ze hebben een subtiel patroon op hun vleugels dat hen helpt zich te camoufleren.\n" +
                                    "Deze vlinders hebben een delicate levensstijl en voeden zich met nectar en sap.\n" +
                                    "Ze worden beschouwd als een symbool van verandering en transformatie.",
                            "Buitenwensvlinder.png",
                            Weight(Range(0.00005, 0.00008), Range(0.00004, 0.00007)),
                            Range(0.0, 0.0),
                            Range(0.0, 0.0))
                    )
                },
                Habitat("Dagpauwvleugel", this).apply {
                    animals = listOf(
                        Animal("Dagpauwvleugel", this,
                            "De dagpauwvleugel is een vlinder die bekend staat om zijn grote, oogachtige vlekken op de vleugels.\n" +
                                    "Deze vlinder komt voor in bossen en weilanden, waar hij zich voedt met nectar.\n" +
                                    "De vleugels van de dagpauwvleugel kunnen tot wel 6 cm in spanwijdte bereiken.\n" +
                                    "Ze worden vaak geassocieerd met de zomer en kunnen een indrukwekkend gezicht zijn in tuinen.",
                            "Dagpauwvleugel.png",
                            Weight(Range(0.0001, 0.0003), Range(0.0001, 0.0002)),
                            Range(0.0, 0.0),
                            Range(0.0, 0.0))
                    )
                },
                Habitat("Kolibrivlinder", this).apply {
                    animals = listOf(
                        Animal("Kolibrivlinder", this,
                            "De kolibrivlinder heeft de mogelijkheid om op één plek te blijven hangen door zijn vleugels snel te bewegen.\n" +
                                    "Deze vlinder is zeer klein en komt voor in bossen en tuinachtige omgevingen.\n" +
                                    "De kolibrivlinder voedt zich voornamelijk met nectar en heeft een lange proboscis.\n" +
                                    "Zijn bewegingen zijn snel en acrobatisch, wat hen helpt om snel van bloem naar bloem te gaan.",
                            "Kolibrivlinder.png",
                            Weight(Range(0.00005, 0.00012), Range(0.00004, 0.0001)),
                            Range(0.0, 0.0),
                            Range(0.0, 0.0))
                    )
                }
            )
        },

        Zone(name="Vogelhuis", color="#68089D", location= GeoPoint(52.36753506412197, 4.914149350717092), textColor = "#FFFFFF").apply {
            habitats = listOf(
                Habitat("Tropische Vogels", this, GeoPoint(52.367822055885085, 4.913383211986248)).apply {
                    animals = listOf(
                        Animal("Ara", this,
                            "De ara is een kleurrijke papegaai die voorkomt in tropische regenwouden.\n" +
                                    "Ze hebben lange staarten en een indrukwekkende verenpracht, vaak in groene, rode en blauwe kleuren.\n" +
                                    "Aras zijn zeer sociaal en leven in groepen die communiceren via luidruchtige kreten.\n" +
                                    "Ze eten voornamelijk fruit, zaden en noten, en gebruiken hun sterke snavel om voedsel open te breken.",
                            "Ara.png",
                            Weight(Range(1.5, 1.8), Range(0.9, 1.3)),
                            Range(30.0, 50.0),
                            Range(20.0, 40.0))
                    )
                },
                Habitat("Pauw", this, GeoPoint(52.36759649042251, 4.914082270501576)).apply {
                    animals = listOf(
                        Animal("Pauw", this,
                            "De pauw is beroemd om zijn prachtige en kleurrijke staart, die ze gebruiken om indruk te maken.\n" +
                                    "Pauwen komen voor in Zuid-Azië en worden vaak gehouden in tuinen en parken.\n" +
                                    "Ze voeden zich met zaden, insecten en kleine dieren.\n" +
                                    "De pauw heeft een opvallend gedrag waarbij hij zijn staart opzet om indruk te maken op andere vogels.",
                            "Pauw.png",
                            Weight(Range(4.0, 6.0), Range(3.5, 5.5)),
                            Range(15.0, 25.0),
                            Range(12.0, 18.0))
                    )
                },
                Habitat("Uilen", this).apply {
                    animals = listOf(
                        Animal("Oehoe", this,
                            "De oehoe is een van de grootste uilen ter wereld en komt voor in bossen en bergen.\n" +
                                    "Ze hebben grote oren en een indrukwekkende blik, die hen helpt hun prooi te vangen.\n" +
                                    "Oehoe's zijn nachtdieren en jagen voornamelijk op kleine zoogdieren, vogels en insecten.\n" +
                                    "Ze zijn te herkennen aan hun grote omvang en hun karakteristieke hoornachtige veren.",
                            "Oehoe.png",
                            Weight(Range(2.5, 4.0), Range(1.5, 3.0)),
                            Range(10.0, 15.0),
                            Range(8.0, 12.0))
                    )
                },
                Habitat("Flamingo's", this).apply {
                    animals = listOf(
                        Animal("Flamingo", this,
                            "Flamingo's zijn elegant gekleurde vogels die bekend staan om hun lange nek en dunne poten.\n" +
                                    "Ze voeden zich met algen en kleine ongewervelden die ze filteren uit het water.\n" +
                                    "Flamingo's gebruiken hun opvallende roze kleur om indruk te maken op andere flamingo's.\n" +
                                    "Ze leven in grote kolonies en zijn te vinden in tropische gebieden over de hele wereld.",
                            "Flamingo.png",
                            Weight(Range(3.5, 4.5), Range(2.5, 3.5)),
                            Range(12.0, 18.0),
                            Range(10.0, 15.0))
                    )
                },
                Habitat("Kraanvogels", this).apply {
                    animals = listOf(
                        Animal("Kraanvogel", this,
                            "De kraanvogel is een grote vogel die voorkomt in moerassige gebieden en graslanden.\n" +
                                    "Ze hebben lange poten en een lange nek en zijn vaak te zien tijdens de paarseizoen.\n" +
                                    "Kraanvogels hebben een indrukwekkende dansritueel dat deel uitmaakt van hun paarproces.\n" +
                                    "Ze voeden zich met gras, zaden en kleine ongewervelden.",
                            "Kraanvogel.png",
                            Weight(Range(5.0, 7.0), Range(4.0, 6.0)),
                            Range(20.0, 30.0),
                            Range(15.0, 25.0))
                    )
                }
            )
        },

        Zone(name="Zeeleeuwen",color= "#6588BD", location = GeoPoint(52.36531368849919, 4.920123008675861), textColor = "#000000").apply {
            habitats = listOf(
                Habitat("Zeeleeuwen", this, GeoPoint(52.36528923714854, 4.919939862742657)).apply {
                    animals = listOf(
                        Animal("Zeeleeuw", this,
                            "Zeeleeuwen zijn uitstekende zwemmers die zich vooral voeden met vis en inktvis.\n" +
                                    "Ze hebben een gestroomlijnd lichaam en een dikke laag vet die hen helpt drijven.\n" +
                                    "Zeeleeuwen leven vaak in kolonies en kunnen geluiden maken die lijken op geblaf.\n" +
                                    "Ze zijn te vinden in de koude wateren van de oceaan en op rotsachtige kusten.",
                            "Zeeleeuw.png",
                            Weight(Range(200.0, 400.0), Range(50.0, 100.0)),
                            Range(18.0, 24.0),
                            Range(14.0, 20.0))
                    )
                },
                Habitat("Zeekoeten", this).apply {
                    animals = listOf(
                        Animal("Zeekoet", this,
                            "Zeekoeten zijn zeevogels die bekend staan om hun vermogen om lange afstanden te zwemmen.\n" +
                                    "Ze hebben een stevig, gestroomlijnd lichaam en kunnen diep duiken om vis te vangen.\n" +
                                    "Deze vogels zijn te vinden in kusten en oceaanwateren, vooral in de wintermaanden.\n" +
                                    "Ze hebben een zwart-witte vacht die hen helpt te camoufleren in het water.",
                            "Zeekoet.png",
                            Weight(Range(1.5, 2.5), Range(0.8, 1.5)),
                            Range(8.0, 15.0),
                            Range(6.0, 12.0))
                    )
                },
                Habitat("Oorkonde Zeeleeuwen", this).apply {
                    animals = listOf(
                        Animal("Oorkonde Zeeleeuw", this,
                            "De oorkonde zeeleeuw is een grote soort zeeleeuw die bekend staat om zijn grote oren.\n" +
                                    "Deze zeeleeuwen kunnen zowel op het land als in het water snel bewegen.\n" +
                                    "Ze worden vaak gezien op rotsen of zandstranden, waar ze zich in grote kolonies verzamelen.\n" +
                                    "Ze jagen voornamelijk op vis en hebben een dikke vacht die hen beschermt tegen kou.",
                            "OorkondeZeeleeuw.png",
                            Weight(Range(400.0, 700.0), Range(200.0, 350.0)),
                            Range(20.0, 25.0),
                            Range(15.0, 22.0))
                    )
                },
                Habitat("Pinguïns", this).apply {
                    animals = listOf(
                        Animal("Pinguïn", this,
                            "Pinguïns zijn niet-vliegende vogels die voornamelijk in koude wateren leven.\n" +
                                    "Ze zijn uitstekende zwemmers, maar zijn minder goed in het lopen op land.\n" +
                                    "Pinguïns vormen grote kolonies en hebben vaak een zwart-witte vacht om zich te camoufleren.\n" +
                                    "Ze voeden zich met vis, krill en andere kleine zeeorganismen.",
                            "Pinguin.png",
                            Weight(Range(1.0, 5.0), Range(0.8, 2.5)),
                            Range(15.0, 25.0),
                            Range(10.0, 20.0))
                    )
                },
                Habitat("Zeewolf", this).apply {
                    animals = listOf(
                        Animal("Zeewolf", this,
                            "De zeewolf is een krachtige roofvis die te vinden is in de oceaan.\n" +
                                    "Ze hebben scherpe tanden en zijn uitstekende jagers die grote scholen vissen kunnen vangen.\n" +
                                    "Zeewolven zijn te vinden in koude wateren en hebben een krachtige lichaamsbouw.\n" +
                                    "Ze communiceren met luidruchtige geluiden die onder water te horen zijn.",
                            "Zeewolf.png",
                            Weight(Range(15.0, 40.0), Range(10.0, 25.0)),
                            Range(10.0, 15.0),
                            Range(8.0, 14.0))
                    )
                }
            )
        },

        Zone(name="Micropia", color="#E03009", location = GeoPoint(52.36691900881773, 4.912739209833912), textColor = "#FFFFFF").apply {
            habitats = listOf(
                Habitat("Bacteriën", this).apply {
                    animals = listOf(
                        Animal("Bacterie", this,
                            "Bacteriën zijn microscopisch kleine organismen die overal om ons heen te vinden zijn.\n" +
                                    "Ze spelen een cruciale rol in de ecosystemen, van het afbreken van organisch materiaal tot het helpen van de spijsvertering.\n" +
                                    "Bacteriën zijn vaak onzichtbaar voor het blote oog, maar kunnen in enorme aantallen voorkomen.\n" +
                                    "Ze kunnen zowel nuttig als schadelijk zijn voor andere organismen.",
                            "Bacterie.png",
                            Weight(Range(0.0000001, 0.00000001), Range(0.0000002, 0.00000003)),
                            Range(0.0, 0.0),
                            Range(0.0, 0.0))
                    )
                },
                Habitat("Schimmels", this).apply {
                    animals = listOf(
                        Animal("Schimmel", this,
                            "Schimmels zijn een ander type micro-organisme dat veel voorkomt in de natuur.\n" +
                                    "Ze breken organisch materiaal af en spelen een belangrijke rol in het ecosysteem.\n" +
                                    "Schimmels kunnen zich verspreiden via sporen die in de lucht terechtkomen.\n" +
                                    "Sommige schimmels zijn nuttig voor de mens, zoals bij de productie van voedsel en medicijnen.",
                            "Schimmel.png",
                            Weight(Range(0.00000001, 0.0000001), Range(0.00000002, 0.0000001)),
                            Range(0.0, 0.0),
                            Range(0.0, 0.0))
                    )
                },
                Habitat("Virussen", this).apply {
                    animals = listOf(
                        Animal("Virus", this,
                            "Virussen zijn de kleinste micro-organismen die kunnen bestaan.\n" +
                                    "Ze kunnen alleen in levende cellen reproduceren en zijn verantwoordelijk voor verschillende ziekten.\n" +
                                    "Virussen kunnen zich op allerlei manieren verspreiden, vaak via lucht of direct contact.\n" +
                                    "Hoewel ze schadelijk kunnen zijn, spelen sommige virussen ook een rol in ecosystemen.",
                            "Virus.png",
                            Weight(Range(0.00000001, 0.0000001), Range(0.00000003, 0.0000001)),
                            Range(0.0, 0.0),
                            Range(0.0, 0.0))
                    )
                },
                Habitat("Planten", this).apply {
                    animals = listOf(
                        Animal("Plant", this,
                            "Planten zijn de basis van het voedselweb en spelen een cruciale rol in het leven op aarde.\n" +
                                    "Ze nemen koolstofdioxide op en produceren zuurstof via fotosynthese.\n" +
                                    "Planten variëren van kleine bloemen tot enorme bomen, en sommige hebben medicinale eigenschappen.\n" +
                                    "Zonder planten zouden de meeste levensvormen op aarde niet kunnen overleven.",
                            "Plant.png",
                            Weight(Range(0.01, 0.5), Range(0.02, 0.3)),
                            Range(20.0, 40.0),
                            Range(15.0, 30.0))
                    )
                },
                Habitat("Protozoa", this).apply {
                    animals = listOf(
                        Animal("Protozoa", this,
                            "Protozoa zijn eencellige organismen die in water of in het lichaam van andere organismen leven.\n" +
                                    "Ze zijn vaak onzichtbaar voor het blote oog, maar spelen een cruciale rol in het voedselweb.\n" +
                                    "Protozoa kunnen zich snel vermenigvuldigen en worden vaak gegeten door grotere dieren.\n" +
                                    "Sommige protozoa kunnen ziekten veroorzaken, terwijl andere belangrijk zijn voor de afbraak van organisch materiaal.",
                            "Protozoa.png",
                            Weight(Range(0.000001, 0.0000001), Range(0.00000005, 0.0000005)),
                            Range(0.0, 0.0),
                            Range(0.0, 0.0))
                    )
                }
            )
        },

        Zone(name="Heimans-Eik", color="#8F4007", location = GeoPoint(52.36508920699156, 4.918312803321043), textColor = "#FFFFFF").apply {
            habitats = listOf(
                Habitat("Bosdieren", this, GeoPoint(52.36494428041399, 4.91863971526674)).apply {
                    animals = listOf(
                        Animal("Hert", this,
                            "Het Hert is een prachtig dier dat voorkomt in bossen en graslanden.\n" +
                                    "Ze hebben een imposante set gewei, die mannen gebruiken tijdens de paartijd.\n" +
                                    "Herten eten gras, bladeren en fruit, afhankelijk van het seizoen.\n" +
                                    "Ze zijn snel en kunnen grote afstanden afleggen op zoek naar voedsel.",
                            "Hert.png",
                            Weight(Range(50.0, 130.0), Range(45.0, 110.0)),
                            Range(10.0, 30.0),
                            Range(8.0, 15.0))
                    )
                },
                Habitat("Eekhoorns", this, GeoPoint(52.36494428041399, 4.918135459997081)).apply {
                    animals = listOf(
                        Animal("Eekhoorn", this,
                            "Eekhoorns zijn kleine zoogdieren die bekend staan om hun behendigheid en snelheid.\n" +
                                    "Ze verzamelen noten en zaden om op te slaan voor de winter.\n" +
                                    "Eekhoorns hebben een lange, pluizige staart en een scherpe geurzin.\n" +
                                    "Ze leven voornamelijk in bomen, maar kunnen ook op de grond voedsel zoeken.",
                            "Eekhoorn.png",
                            Weight(Range(0.1, 0.5), Range(0.05, 0.4)),
                            Range(3.0, 10.0),
                            Range(5.0, 8.0))
                    )
                },
                Habitat("Eikenbos", this).apply {
                    animals = listOf(
                        Animal("Eekhoorn", this,
                            "De eekhoorn is een kleine, behendige zoogdier die vaak in bossen voorkomt.\n" +
                                    "Ze verzamelen noten en zaden om voor de winter op te slaan, en zijn bekend om hun snelle bewegingen.\n" +
                                    "Eekhoorns leven meestal in bomen en bouwen nesten van takken en bladeren.\n" +
                                    "Ze communiceren met piepende geluiden en maken soms acrobatische sprongen tussen de bomen.",
                            "Eekhoorn.png",
                            Weight(Range(0.2, 0.3), Range(0.3, 0.4)),
                            Range(5.0, 10.0),
                            Range(3.0, 6.0))
                    )
                },
                Habitat("Vossen", this).apply {
                    animals = listOf(
                        Animal("Vos", this,
                            "De vos is een slimme en behendige roofdier die vaak in bossen en graslanden leeft.\n" +
                                    "Ze jagen op kleine zoogdieren, vogels en insecten, en kunnen zich goed aanpassen aan verschillende omgevingen.\n" +
                                    "Vossen hebben een dichte vacht die hen beschermt tegen kou en hun oren zijn opvallend groot.\n" +
                                    "Ze zijn bekend om hun luidruchtige gekrijs en kunnen vaak 's nachts actief zijn.",
                            "Vos.png",
                            Weight(Range(5.0, 10.0), Range(5.5, 9.5)),
                            Range(15.0, 20.0),
                            Range(10.0, 15.0))
                    )
                },
                Habitat("Reeën", this).apply {
                    animals = listOf(
                        Animal("Ree", this,
                            "Reeën zijn sierlijke en schuwe herten die vaak in bossen en graslanden worden aangetroffen.\n" +
                                    "Ze hebben een bruinachtige vacht en witte vlekken, wat hen helpt om zich in hun omgeving te camoufleren.\n" +
                                    "Reeën grazen op gras, kruiden en schors en zijn vaak te zien bij zonsopgang of zonsondergang.\n" +
                                    "Ze hebben uitstekende oren en kunnen snel rennen als ze zich bedreigd voelen.",
                            "Ree.png",
                            Weight(Range(15.0, 25.0), Range(10.0, 20.0)),
                            Range(7.0, 14.0),
                            Range(4.0, 8.0))
                    )
                },
                Habitat("Mollen", this).apply {
                    animals = listOf(
                        Animal("Mol", this,
                            "Mollen zijn ondergrondse zoogdieren die bekend staan om hun graafvermogen.\n" +
                                    "Ze hebben krachtige voorpoten die hen helpen om tunnels in de grond te maken.\n" +
                                    "Mollen voeden zich met insecten, wormen en andere kleine ongewervelden die ze in de bodem vinden.\n" +
                                    "Ze worden vaak geassocieerd met tuinen, waar ze holen maken die de grasmat verstoren.",
                            "Mol.png",
                            Weight(Range(0.1, 0.2), Range(0.1, 0.2)),
                            Range(5.0, 10.0),
                            Range(10.0, 15.0))
                    )
                },
                Habitat("Eikenhagen", this).apply {
                    animals = listOf(
                        Animal("Hert", this,
                            "Herten zijn grote herbivoren die veel voorkomen in bossen en natuurgebieden.\n" +
                                    "Ze hebben een sterke bouw en zijn bekend om hun gewei dat jaarlijks opnieuw uitgroeit.\n" +
                                    "Herten eten gras, bladeren en schors, en kunnen grote afstanden afleggen op zoek naar voedsel.\n" +
                                    "Ze zijn vaak 's nachts actief en gebruiken hun scherpe zintuigen om zich te beschermen tegen roofdieren.",
                            "Hert.png",
                            Weight(Range(60.0, 150.0), Range(50.0, 100.0)),
                            Range(15.0, 25.0),
                            Range(10.0, 18.0))
                    )
                }
            )
        },

        Zone(name="Lemurenland", color="#00FCCF", location = GeoPoint(52.36680296849226, 4.915292097393541), textColor = "#000000").apply {
            habitats = listOf(
                Habitat("Madagascar", this).apply {
                    animals = listOf(
                        Animal("Ringstaartmaki", this,
                            "Ringstaartmaki's zijn sociale primaten die bekend staan om hun lange, gestreepte staarten.\n" +
                                    "Ze leven in groepen en communiceren via geluiden en lichaamstaal.\n" +
                                    "Ringstaartmaki's eten fruit, bladeren en bloemen en besteden veel tijd aan het schoonmaken van hun vacht.\n" +
                                    "Ze worden vaak gezien in bossen of savannes van Madagascar, hun natuurlijke habitat.",
                            "Ringstaartmaki.png",
                            Weight(Range(1.0, 2.5), Range(0.8, 1.5)),
                            Range(15.0, 25.0),
                            Range(12.0, 22.0))
                    )
                },
                Habitat("Lemuren", this).apply {
                    animals = listOf(
                        Animal("Lemuur", this,
                            "Lemuren zijn een groep primaten die endemisch zijn voor Madagascar.\n" +
                                    "Ze hebben grote ogen en een uitstekend gezichtsvermogen, waarmee ze zich kunnen aanpassen aan het leven in de bomen.\n" +
                                    "Lemuren eten een gevarieerd dieet van fruit, bladeren en bloemen.\n" +
                                    "Ze zijn sociale dieren en leven in hechte groepen die met elkaar communiceren via geurmarkeringen.",
                            "Lemuur.png",
                            Weight(Range(1.5, 3.0), Range(1.0, 2.0)),
                            Range(10.0, 20.0),
                            Range(8.0, 18.0))
                    )
                },
                Habitat("Indri", this).apply {
                    animals = listOf(
                        Animal("Indri", this,
                            "De Indri is een van de grootste lemuren en leeft voornamelijk in de bossen van Madagascar.\n" +
                                    "Ze hebben een zwart-witte vacht en produceren luidruchtige roepen die door het bos echoën.\n" +
                                    "Indri's eten voornamelijk fruit, maar ook bladeren en bloemen maken deel uit van hun dieet.\n" +
                                    "Ze leven in kleine sociale groepen die vaak in de hogere boomtoppen te vinden zijn.",
                            "Indri.png",
                            Weight(Range(6.0, 8.0), Range(5.0, 7.0)),
                            Range(15.0, 30.0),
                            Range(12.0, 25.0))
                    )
                },
                Habitat("Aye-Aye", this).apply {
                    animals = listOf(
                        Animal("Aye-Aye", this,
                            "De Aye-Aye is een nachtactieve lemurensoort die bekend staat om zijn lange, dunne middelste vinger.\n" +
                                    "Ze gebruiken deze vinger om insecten uit bomen te halen, waarmee ze hun dieet aanvullen.\n" +
                                    "Aye-Aye's leven alleen of in kleine groepen in de bossen van Madagascar.\n" +
                                    "Ze zijn zeldzaam en worden vaak geassocieerd met bijgeloof door de lokale bevolking.",
                            "AyeAye.png",
                            Weight(Range(2.0, 3.0), Range(1.5, 2.5)),
                            Range(10.0, 15.0),
                            Range(8.0, 15.0))
                    )
                },
                Habitat("Sifakas", this).apply {
                    animals = listOf(
                        Animal("Sifaka", this,
                            "Sifaka's zijn lemuren die bekend staan om hun indrukwekkende springvaardigheden.\n" +
                                    "Ze springen vaak van boom tot boom in de bossen van Madagascar.\n" +
                                    "Sifaka's eten voornamelijk bladeren, bloemen en fruit.\n" +
                                    "Ze communiceren via geluiden en geur, en leven in kleine sociale groepen.",
                            "Sifaka.png",
                            Weight(Range(3.0, 4.5), Range(2.0, 3.5)),
                            Range(15.0, 30.0),
                            Range(12.0, 22.0))
                    )
                }
            )
        }

    )

}