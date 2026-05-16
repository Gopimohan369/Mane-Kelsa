# 🏠 Mane-Kelsa (ಮನೆ ಕೆಲಸ)
### Hyper-Local Work Directory — Digital Naka for Domestic Workers

> **Mane-Kelsa** means *"Home Work"* in Kannada. It is a mobile application that connects domestic workers, gardeners, and daily-wage labourers with nearby residents in small towns and Tier-3 cities across Karnataka — in real time.

---

## 📌 The Problem

Domestic workers in small towns depend entirely on *word of mouth* to find work. When their regular employer is unavailable, they lose an entire day's income with no way to find alternative work nearby. Residents, on the other hand, have no reliable platform to find available help quickly.

**Mane-Kelsa solves this** by acting as a Digital Naka — a real-time, hyper-local directory of available workers in your neighbourhood.

---

## ✨ Features

| Feature | Description |
|---|---|
| 👤 **Worker Profile** | Register with name, photo, skill category, locality, and daily wage rate |
| 🟢 **Availability Toggle** | "I am available today" toggle — syncs instantly across all users via Firebase |
| 📋 **Nearby Worker Directory** | Browse available workers sorted by nearest street or area |
| 📞 **One-Tap Calling** | Call a worker directly using Android's native dialler (ACTION_DIAL) |
| 👍 **Thumbs Up Rating** | Employers can endorse workers to build community trust |
| 🔍 **Skill Filtering** | Filter workers by category — Cleaning, Gardening, Cooking, Plumbing |
| 🇮🇳 **Kannada Localisation** | Fully localised in Kannada for semi-literate and rural users |

---

## 🛠️ Tech Stack

| Component | Technology |
|---|---|
| Language | Java |
| UI / Layout | XML (Android Views) |
| IDE | Android Studio |
| Database | Firebase Realtime Database |
| Authentication | Firebase Authentication |
| Image Loading | Glide Library |
| Calling | Android Intent (ACTION_DIAL) |
| Navigation | Android Navigation Component |
| UI Components | RecyclerView, CardView, ToggleButton |
| Localisation | Kannada String Resources (strings.xml) |

---

## 📱 Screenshots

> *(Add screenshots of the app here)*

---

## 🚀 Getting Started

### Prerequisites
- Android Studio (latest stable)
- Android device or emulator running **Android 8.0 (API 26)** or higher
- A Firebase project with Realtime Database and Authentication enabled

### Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/YOUR_USERNAME/Mane-Kelsa.git
   cd Mane-Kelsa
   ```

2. **Connect Firebase**
   - Go to [Firebase Console](https://console.firebase.google.com/) and create a project
   - Add an Android app and download the `google-services.json` file
   - Place it in the `/app` directory of the project

3. **Open in Android Studio**
   - Open the project folder in Android Studio
   - Let Gradle sync complete

4. **Run the app**
   - Connect your Android device or start an emulator
   - Click **Run ▶**

---

## 🗂️ Project Structure

```
Mane-Kelsa/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/         # Java source files
│   │       ├── res/
│   │       │   ├── layout/   # XML layouts
│   │       │   └── values/
│   │       │       └── strings.xml   # Kannada localisations
│   │       └── AndroidManifest.xml
│   └── build.gradle
└── build.gradle
```

---

## 🔮 Future Enhancements

- 💳 UPI-based in-app wage payment
- 🤖 GenAI-powered job matching engine
- 🌐 Multi-language support (Tamil, Telugu, Hindi)
- ✅ Aadhaar-linked Verified Worker Badge
- 📅 Scheduled booking for future dates
- 📲 SMS / WhatsApp alerts for new job requests
- 📊 Analytics dashboard for NGOs and government bodies

---

## 👤 Author

**Gopimohan Mukherjee**
- USN: 1AM22CS065
- College: AMC Engineering College
- Email: gopimohan1212@gmail.com

---

## 📄 License

This project was built as part of the **MindMatrix VTU Internship Program** (Project No. 20).

---

> *Mane-Kelsa is built to empower the unorganised domestic labour force of Karnataka — giving every worker a digital identity, a real-time presence, and a direct connection to opportunity.*
