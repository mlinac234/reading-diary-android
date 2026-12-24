# Reading diary for Android

An Android app for keeping track of books you have read. University project by
**Luka Mlinac** (main author) and a fellow student. The app is in Croatian.

## Features

- Add, edit and delete books with pages, genre, month, year, rating and a note
- Favourite books
- Yearly reading challenge with progress
- Statistics: total books, average pages, a chart by month, books by year and top three genres

## How it is built

Kotlin, Android Views with Material components, and Cloud Firestore. Lists update
in real time when the data changes. Tests use JUnit and Espresso.

## Run

1. Create a Firebase project with Cloud Firestore and add an Android app with the
   package name `com.example.dnevnikcitanja`.
2. Save its `google-services.json` in the `app` folder. Git ignores this file.
3. Open the project in Android Studio and run it on a device with Android 11 or newer.

## Limitations

The login and registration screens are a prototype: they check that the fields are
filled in, but not who the user is. All books are stored in one shared collection.
