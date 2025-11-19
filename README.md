🌟 StressBuddy – Your Personal Stress Relief Companion

A modern Android application built with Jetpack Compose, Hilt, Room, and a beautifully animated UI. StressBuddy helps users manage stress, track moods, perform guided sessions, earn rewards, and unlock premium features

🚀 Features

🧘 Stress Management Tools
	•	Guided breathing exercises
	•	Relaxation sessions
	•	Meditation timers
	•	Positive affirmation cards

📊 Dashboard & Tracking
	•	Track moods, sessions, and activity
	•	Beautiful Compose charts
	•	Local database powered by Room

💳 Wallet & Payments
	•	In-app wallet
	•	Coins, streaks & rewards
	•	Ready for integration with payment gateways (PayU / RazorPay / Stripe)

👤 User Features
	•	Login & account handling
	•	Referral system
	•	Personal progress history

🎨 Beautiful UI

Built completely with Jetpack Compose:
	•	Smooth animations
	•	Dark/Light themes
	•	Modern Material 3 components
	•	Custom app theme Theme.StressBuddy



🏗 Tech Stack

Layer	Technology
UI	Jetpack Compose, Material 3
DI	Hilt
State	ViewModel, Kotlin Coroutines
DB	Room
Architecture	MVVM
Build System	Gradle (KTS soon)
Language	Kotlin 100%




📁 Project Structure

app/
 ├─ data/
 │   ├─ model/       # Room models
 │   ├─ dao/         # Room DAO interfaces
 │   ├─ AppDatabase  # Room Database
 ├─ ui/
 │   ├─ screens/     # Compose screens
 │   ├─ viewmodel/   # ViewModels
 │   ├─ theme/       # App theme
 │   ├─ PaymentActivity
 │   ├─ DbCheckActivity
 ├─ StressBuddyApp.kt


🛠 Setup & Installation

git clone https://github.com/codedbynav/stressbuddy.git
cd stressbuddy/android
./gradlew clean build


📦 APK Build

To create the debug APK:

./gradlew assembleDebug

APK will be generated at:

app/build/outputs/apk/debug/app-debug.apk


📲 Future Integrations
	•	PayU Money Gateway
	•	Email/password login (Firebase or custom API)
	•	Mood analytics with graph history
	•	Cloud sync
	•	More animations & micro-interactions


🤝 Contributing

Pull requests are welcome!
Open an issue for feature requests or bugs.

📜 License

MIT License

