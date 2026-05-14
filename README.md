# Expense Tracker App 💸

[![GitHub license](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)

Expense Tracker App is a modern Android finance app for tracking income and expenses, reviewing your balance, filtering transaction history, visualizing monthly spending, and exporting records as CSV.

Built with Kotlin, Room, and MVVM, it keeps the experience simple while showing a clean offline-first Android architecture.

The codebase focuses on the following:

- Clean code structure
- Offline-first local storage with Room
- Kotlin + Coroutines
- MVVM architecture
- Charts for monthly spending insights
- CSV export for sharing records

The goal is to keep the app small and practical while showing a modern Android architecture that is easy to understand and extend.

## Screenshots 📸

<p align="center">
	<img src="art/screenshot-1.jpg" alt="Expense Tracker screenshot 1" width="240" />
	<img src="art/screenshot-2.jpg" alt="Expense Tracker screenshot 2" width="240" />
	<img src="art/screenshot-3.jpg" alt="Expense Tracker screenshot 3" width="240" />
</p>

Image files:

- [art/screenshot-1.jpg](art/screenshot-1.jpg)
- [art/screenshot-2.jpg](art/screenshot-2.jpg)
- [art/screenshot-3.jpg](art/screenshot-3.jpg)

## Features ✨

- Add income and expense transactions
- Delete transactions from history
- Filter by transaction type, category, and date range
- View overview totals for income, expense, and balance
- See a monthly spending chart
- Export transactions to CSV

## Development Setup 🖥

You will need Android Studio with a recent Android SDK installed.

### Open the project

1. Open Android Studio.
2. Choose **Open** and select the project folder.
3. Wait for Gradle sync to finish.

### Run the app

Use either Android Studio's Run button or the terminal:

```bash
./gradlew assembleDebug
./gradlew installDebug
```

If you are on Windows PowerShell, use:

```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat installDebug
```

Then launch the app on a connected device or emulator.

## Libraries and Tools 🛠

This app uses Android Jetpack and related libraries:

- Kotlin
- Coroutines
- Room
- ViewModel and LiveData
- RecyclerView
- Material Design Components
- MPAndroidChart

## Architecture

The app follows an MVVM-style structure with a local Room database.

- `MainActivity` handles the UI and user actions
- `TransactionViewModel` manages screen state and business logic
- `TransactionRepository` coordinates data access
- `TransactionDao` and `AppDatabase` persist data locally

## Project Structure

- `app/src/main/java/com/example/expensetracker/ui` - UI, adapter, and ViewModel classes
- `app/src/main/java/com/example/expensetracker/data` - local data layer and repository
- `app/src/main/java/com/example/expensetracker/util` - date and CSV helpers
- `app/src/main/res/layout` - app layouts

## Testing

The project is set up for unit and instrumented testing with JUnit and Espresso. Manual verification is also useful for checking add, delete, filter, chart, and export flows.

## Notes

- Data is stored locally on the device.
- CSV export uses the Android document picker.
- The app target and compile SDK are set to 34.

## License

MIT License. See [LICENSE](LICENSE) if present in the project.