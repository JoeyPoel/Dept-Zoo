# Onderzoek naar kleuren voor toegankelijkheid op een kaart

Bij het ontwerpen van een kaart voor bijvoorbeeld een dierentuin-app is het essentieel dat alle gebruikers — ook mensen met een vorm van kleurenblindheid — zones goed kunnen onderscheiden. Dit betekent dat kleuren duidelijk, contrastrijk en uniek moeten zijn, ongeacht visuele beperkingen.

## Doel van dit onderzoek

Het doel van dit onderzoek is om een kleurenpalet samen te stellen dat:

* Voor mensen met kleurenblindheid goed te onderscheiden is.
* Voldoende contrast biedt.
* Duidelijk af te lezen blijft.

Daarnaast wordt rekening gehouden met toegankelijkheidsrichtlijnen zoals WCAG (Web Content Accessibility Guidelines) en richtlijnen van Apple en Material Design.

---

## Toegankelijkheid & Contrast: Richtlijnen

**Officiële richtlijnen:**

* [WCAG 2.1 Quick Reference](https://www.w3.org/WAI/WCAG21/quickref/)
* [WCAG Contrast Minimum 2.1/2.2](https://www.w3.org/WAI/WCAG22/quickref/?versions=2.1&showtechniques=143#contrast-minimum)

  * Minimaal contrast van **3:1** tussen tekst en achtergrond vereist.
* [Apple Human Interface Guidelines – Color](https://developer.apple.com/design/human-interface-guidelines/color/)
* [Material 3 – Designing Color Contrast](https://m3.material.io/foundations/designing/color-contrast)

Deze bronnen geven aan dat kleuren niet alleen visueel aantrekkelijk moeten zijn, maar ook functioneel, toegankelijk en betrouwbaar in verschillende licht- en zichtomstandigheden.

---

## Testmethodes voor Kleurtoegankelijkheid

Gebruik onderstaande tools om het gekozen kleurenpalet te testen op kleurenzienstoornissen en contrast:

* [Coblis – Color Blindness Simulator](https://www.color-blindness.com/coblis-color-blindness-simulator/)
* [Color Oracle](http://colororacle.org/)
* [ColorBrewer2](https://colorbrewer2.org/)

---

## Gebruik van Kleuren op de Kaart

De volgende elementen gebruiken kleur en moeten getest worden op toegankelijkheid:

* Zonekleuren (belangrijkste focus)
* Icoontjes en symbolen
* Tekstkleur en achtergrondkleur (contrast)
* Randen/borders

---

## Doelstellingen

* Elke zone moet een unieke kleur hebben die voor alle gebruikers (ook bij kleurenblindheid) te onderscheiden is.
* Elke zone krijgt een uniek icoon voor herkenbaarheid.
* Alle teksten hebben minimaal een **3:1 contrastverhouding** met hun achtergrond.

---

## Aanbevolen Toegankelijk Kleurenpalet

Op basis van onderzoek zijn deze 12 kleuren als eerst gebruikt. Deze gaan we testen voor onderscheidbaar bij protanopie, deuteranopie en tritanopie.

| Kleur       | Hex-code | Beschrijving                                        |
| ----------- | -------- | --------------------------------------------------- |
| Blauw       | #5577AA  | Middelblauw; goed contrast op wit/zwart             |
| Helderblauw | #1177DD  | Verzadigd lichtblauw; goed bij protan-/deuteranopie |
| Donkerpaars | #332288  | Diep paarsblauw; hoge contrastwaarde                |
| Rood        | #CC3311  | Donkerrood; onderscheidend van groen                |
| Oranje      | #EE7733  | Briljant oranje; goed op wit én zwart               |
| Fuchsia     | #EE3377  | Fel roze/magenta; goed zichtbaar voor kleurblinden  |
| Violet      | #882255  | Donker magenta/paars; helder voor alle kleurbeelden |
| Geel        | #FFC33B  | Geel-oranje; goed tegen zwart (minder tegen wit)    |
| Turquoise   | #00FCCF  | Aqua/turquoise; zichtbaar tegen donkergroen         |
| Cyaan       | #008DF9  | Fel cyaanblauw; helder op wit/zwart                 |
| Roze        | #FF5AAF  | Helder roze; onderscheidbaar bij deuteranopie       |
| Purper      | #8400CD  | Diep paars; complementair aan blauw en roze         |

---

## Test 1: Onderscheid tussen kleuren

<p align="center">
  <img src="images/colors_start.png" alt="Onderscheidbare kleuren voor alle gebruikers" style="width:100%; margin-bottom: 24px;" />
</p>
Hier zie je de kleuren op volgorde, er is er voor gekozen om geen groen te kiezen omdat de achtergrond ook groen is. Hieronder zie je de kleuren zoals mensen met verschillende types kleurenblindheid deze waarnemen.

<p align="center"><strong>Deuteranopie &nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;&nbsp; Protanopie &nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;&nbsp; Tritanopie</strong></p>

<p align="center">
  <img src="images/colors_deuteranopie.png" alt="Deuteranopie" width="30%" style="margin: 8px;" />
  <img src="images/colors_protanopie.png" alt="Protanopie" width="30%" style="margin: 8px;" />
  <img src="images/colors_tritanopie.png" alt="Tritanopie" width="30%" style="margin: 8px;" />
</p>


Met kleine aanpassingen is een palet gekozen dat bij alle drie de types kleurenzienstoornissen onderscheidend blijft.

---

## Test 2: Op de kaart
 <img src="images/colors_before_map.png" alt="Onderscheidbare kleuren voor alle gebruikers" style="width:100%; margin-bottom: 24px;" />
Dit is hoe het er op de kaart uit gaat zien, de tekst is ook veranderd op basis van de achtergrond ratio. Het is getest met een contrast checker[7].
Om het verschil met de zones en de kaart nog beter te zien ben ik er achter gekomen om er borders om heen te doen in de kleur van de tekst en om schaduw toe te voegen.

 <img src="images/colors_after_map.png" alt="Onderscheidbare kleuren voor alle gebruikers" style="width:100%; margin-bottom: 24px;" />
---

## Bronnen

1. [WCAG Contrast Richtlijnen](https://www.w3.org/WAI/WCAG21/quickref/)
2. [WCAG 2.2 Contrast Minimum](https://www.w3.org/WAI/WCAG22/quickref/?versions=2.1&showtechniques=143#contrast-minimum)
3. [Apple Human Interface Guidelines – Color](https://developer.apple.com/design/human-interface-guidelines/color/)
4. [Material Design – Color Contrast](https://m3.material.io/foundations/designing/color-contrast)
5. [Nielsen Norman Group – Accessibility](https://www.nngroup.com/topic/accessibility/)
6. Testtools:

   * [Coblis](https://www.color-blindness.com/coblis-color-blindness-simulator/)
   * [Color Oracle](http://colororacle.org/)
   * [ColorBrewer2](https://colorbrewer2.org/)
7. [Contrast Checker (WebAIM)](https://webaim.org/resources/contrastchecker/)
8. Onderzoek & Paletadvies:

   * Martin Krzywinski – Designing for Color Blindness
   * Paul Tol’s Color Schemes – CRAN R Project
   * NCEAS – Colorblind Safe Color Schemes
