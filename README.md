# Reading diary for Android

[![tests](https://github.com/mlinac234/reading-diary-android/actions/workflows/tests.yml/badge.svg)](https://github.com/mlinac234/reading-diary-android/actions/workflows/tests.yml)

An Android app for keeping track of books you have read. University project by
**Luka Mlinac** (main author) and a fellow student. The app is in Croatian.

<p>
  <img src="docs/login.png" width="19%" alt="Login screen">
  <img src="docs/books.png" width="19%" alt="List of books">
  <img src="docs/book.png" width="19%" alt="Details of one book">
  <img src="docs/statistics.png" width="19%" alt="Reading statistics">
  <img src="docs/challenge.png" width="19%" alt="Yearly reading challenge">
</p>

## Features

- Registration, login and password reset with email
- Every user has their own books, protected by database rules
- Add, edit and delete books with pages, genre, month, year, rating and a note
- Favourite books
- Yearly reading challenge with progress
- Statistics: total books, average pages, a chart by month, books by year and top three genres

## How it is built

Kotlin, Android Views with Material components, Firebase Authentication and Cloud
Firestore. Lists update in real time when the data changes.

- **Data:** each book is stored at `users/{uid}/books/{id}`.
- **Security:** [`firestore.rules`](firestore.rules) lets a user read and change
  only their own books. The database checks this, so it does not depend on the app.
- **Tests:** JUnit and Espresso tests run on every change in GitHub Actions, on an
  Android emulator with local Firebase emulators. They cover login errors, two users
  on one device, and attempts to read another user's books.

## Run

1. Create a Firebase project and add an Android app with the package name
   `com.example.dnevnikcitanja`.
2. In Authentication, turn on the Email/Password sign-in method.
3. Create a Cloud Firestore database and publish the rules from `firestore.rules`.
4. Save the project's `google-services.json` in the `app` folder. Git ignores this file.
5. Open the project in Android Studio and run it on a device with Android 11 or newer.

## Run the tests

Install Node.js, Java 21 and the [Firebase CLI](https://firebase.google.com/docs/cli),
start an Android emulator, and run:

```
firebase emulators:exec --project demo-reading-diary "./gradlew connectedDebugAndroidTest"
```

On Windows, use `gradlew.bat` instead of `./gradlew`. The tests need a
`google-services.json`. The made-up one in `.github` is enough.

## Limitations

- Email addresses are not verified.
- The switches for dark theme, notifications and reminders in the settings are not
  connected to anything yet.
- Books saved by the first version, in one shared collection, are not moved to accounts.
