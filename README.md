# Lion Kings - Zoo App 🦁

## Description
**Lion Kings** is an Android app designed to enhance the visitor experience at the Artis Zoo. The app provides real-time information about the latest news, activities, blogs, an interactive map, AI features, and notifications in one place. Built with Jetpack Compose and following the MVVM architecture to retrieve and store data in a firestore database, the app is efficient, responsive and accessible.

Accessibility was a key focus throughout development. The app was designed to be inclusive for users with visual, motor, or cognitive impairments. The app fully supports clear contrast ratios, intuitive navigation, content descriptions, and screen reader text wherever possible.

## Built with
- Kotlin
- Jetpack Compose
- Firebase Firestore
- MVVM Architecture
- Mapbox SDK
- OpenAI API
- Custom CNN Model trained separately 

## Installation
Follow the steps below to set up the project locally:

### Prerequisites
- Android Studio (Electric Eel or newer recommended)
- Android SDK 34+
- Minimum SDK version: 24
- Active internet connection (required for firestore and AI features)
- A device or emulator with sufficient free storage space

### Steps
1. Clone this repository: `git clone` **git@uva-hva.gitlab.host:pmd-march-2025/dept-marco/dept-zoo.git**
2. Open the project with Android Studio.
3. Make sure an emulator or physical device is connected and has enough free space.
4. Run the app.

## Usage
Once the application is running, you can:

1. 🏠 **Explore the homepage:** 
    - View the latest news articles
    - See today’s upcoming activities
    - Access blog content and FAQs

2. 🗺️ **Use the interactive zoo map:**
    - Filter map markers by Animals, Zones, Restaurants, and Toilets
    - Tap on animal habitats to view which animals are living there
    - Navigate to animal detail pages
    - See your current location on the map
    - Use the search bar to search animals

3. 📅 **Browse and plan activities:**
    - See all activities for today, sorted by start time
    - Change the date to view upcoming activities
    - Tap on an activity to view it's details 
    - Set a notification for an activity (get notified 15 minutes before it starts)

4. 🤖 **Use the AI Chatbot:**
    - Ask any zoo-related question to the AI chatbot
    - Non-relevant questions get politely rejected

5. 📸 **Try animal recognition:**
    - Upload or take a picture to identify an animal using AI
    - If recognized, you’re redirected to that animal’s detail page
    - When no animal is recognised, you will be notified and get to try again.

6. 📰 **Read all news:**
    - Browse through all news articles
    - Tap to read the full article on its detail page

7. 🔔 **Check notifications:**
    - View your saved activity reminders if they start within the next 15 minutes

## Support
If you encounter any issues or have questions, feel free to reach out to us via email at: **lionkings.dept@hotmail.com**.

## Roadmap
Planned future releases and features:
- Expand CNN dataset and retrain for improved accuracy. 
- Add offline support for map and animal database. 
- Support for voice command navigation.
- Multilingual support. 
- Implement routing in the map. 
- Add a list view of the facilities 
- Make notification screen dynamic with read and unread and linking to the activity 

## Authors and acknowledgment
- Achraf El Khaoui
- Jasper Schilder
- Joey van der Poel
- Soumaya Ikli
- Rowen Zaal

## Project status
Development is ongoing, with periodic updates and new features planned.
