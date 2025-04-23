# Accessibility: Navbar

## WCAG A
### Content descriptions
Om de navigatie toegankelijk te maken voor screenreaders (zoals TalkBack), is elk icoon in de navigatiebalk voorzien van een duidelijke beschrijving.

In plaats van alleen een afbeelding zonder betekenis, wordt er nu een tekstlabel gekoppeld aan elk pictogram. Deze tekst wordt voorgelezen door ondersteunende technologieën, zodat ook gebruikers met een visuele beperking kunnen navigeren.

De beschrijvingen zijn gebaseerd op het doel van elke pagina, zoals “Home” of “Kaart”. Dit voldoet aan de minimale toegankelijkheidseis volgens WCAG niveau A.


### Touch target size
Om de navigatie goed bruikbaar te maken op mobiele apparaten, is het belangrijk dat de aanraakbare gebieden (touch targets) groot genoeg zijn.

De richtlijn van WCAG niveau A vereist dat deze minimaal 48x48 dp zijn. In de huidige implementatie zijn de navigatie-items ingesteld op 64x56 dp, waarmee ruimschoots aan deze eis wordt voldaan.

Gebruikers kunnen hierdoor eenvoudig en nauwkeurig op de juiste knop tikken zonder per ongeluk een ander item te selecteren.


### Contrast
Voor een goed leesbare interface is voldoende contrast tussen tekst/iconen en de achtergrond essentieel.

De actieve navigatie items gebruiken witte tekst en een wit icoon op een zwarte achtergrond. De inactieve items gebruiken zwarte tekst en een zwart icoon op een witte achtergrond.

Beide combinaties voldoen ruim aan de vereiste contrastratio van 4.5:1 volgens WCAG niveau A. Dit maakt de tekst en iconen goed zichtbaar voor gebruikers met een visuele beperking.


### Focusvolgorde

Een logische en consistente focusvolgorde is belangrijk voor gebruikers die navigeren met behulp van een schermlezer of via swipe bewegingen. Binnen de navigatiebalk is de volgorde van de knoppen bepaald door hun positionering in een horizontale rij (Row).

De elementen worden aangeboden in de visuele volgorde waarin ze op het scherm verschijnen. Hierdoor ontstaat een voorspelbare navigatie ervaring voor gebruikers die vertrouwen op hulpmiddelen zoals TalkBack of toetsenbordnavigatie.

Deze aanpak voldoet aan de WCAG niveau A richtlijnen voor focusvolgorde.

## WCAG AA

### Tekst vergrootbaar

Voor gebruikers met een visuele beperking is het belangrijk dat tekst mee schaalt met de systeeminstellingen voor lettergrootte.

In de navigatiebalk is de tekstgrootte ingesteld met schaalbare eenheden (`sp`). Hierdoor kan de gebruiker de tekst vergroten of verkleinen via de toegankelijkheidsinstellingen van het apparaat, zonder verlies van functionaliteit of layout.

Deze aanpak voldoet aan de WCAG niveau AA-richtlijn voor schaalbare tekst.

### Hulptekst of hints

Voor gebruikers die navigeren met een schermlezer is het belangrijk dat knoppen niet alleen kort benoemd worden, maar ook extra context geven over hun functie. In de navigatiebalk is dit opgelost door elk icoon te voorzien van een uitgebreidere `contentDescription`.

In plaats van enkel de zichtbare labeltekst (zoals “Kaart” of “Home”), krijgt elke knop een beschrijvende zin zoals “Toon de kaart van het park” of “Navigeer naar de startpagina”. Deze teksten zijn opgeslagen in `strings.xml`, wat het beheer en eventuele vertalingen vereenvoudigt.

Deze aanpak verhoogt de begrijpelijkheid en voldoet aan de WCAG AA-richtlijn voor aanvullende hulpteksten.
