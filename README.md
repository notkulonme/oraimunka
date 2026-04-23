# Oraimunka Movie Demo

A small Jetpack Compose demo app for the Fresh Potatoes API.

## What it includes

- Movie list from `GET /api/movie`
- Search bar using `GET /api/movie/search/{name}`
- Movie details from `GET /api/movie/{id}`
- Poster image loading from `posterPath`
- Trailer button that opens YouTube/browser
- Material 3 UI and a simple MVVM-style structure

## Project structure

- `app/src/main/java/com/example/oraimunka/data` - API, DTOs, models, repository
- `app/src/main/java/com/example/oraimunka/di` - lightweight app container + ViewModel factory
- `app/src/main/java/com/example/oraimunka/ui` - screens, view models, navigation

## Run

```bash
cd /home/notkulonme/AndroidStudioProjects/oraimunka
./gradlew :app:assembleDebug
```

## Notes

- Base URL is `https://notkulonme.hu/`.
- If backend response fields change, update DTOs in `data/remote/dto`.

