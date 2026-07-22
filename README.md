# MVICompose

Android sample app built with Jetpack Compose, MVI-style state handling, Hilt, Retrofit, OkHttp, Gson, and a Clean Architecture-inspired package structure.

The app loads users from JSONPlaceholder and displays them in a Compose UI.

## Tech Stack

- Kotlin
- Jetpack Compose + Material 3
- Lifecycle ViewModel + StateFlow
- Hilt for dependency injection
- Retrofit + Gson for API calls
- OkHttp + HttpLoggingInterceptor
- Timber for logging
- Gradle Version Catalog
- Product flavors for environment configuration

## Architecture

Current flow:

```text
UserScreen
    -> UserViewModel
        -> GetUsersUseCase
            -> UserRepository
                -> UserRepositoryImpl
                    -> UserApiService
```

Package layout:

```text
com.example.mvicompose
├── data
│   ├── dto
│   ├── mapper
│   ├── network
│   └── repository
├── di
├── domain
│   ├── model
│   ├── repository
│   └── usecase
├── presentation
└── ui.theme
```

Layer responsibilities:

- `presentation`: Compose UI, UI state, user intents, ViewModel.
- `domain`: business-facing models, use cases, repository contracts.
- `data`: DTOs, API service, repository implementation, DTO-to-domain mapping.
- `di`: Hilt modules for dependency binding and network setup.

This is currently a single-module project. The package structure follows Clean Architecture direction, but compiler-enforced boundaries would require splitting into modules such as `:domain`, `:data`, and `:app`.

## Build Variants

The project uses one flavor dimension:

```kotlin
flavorDimensions += "env"
```

Available flavors:

| Flavor | Purpose | Application ID |
| --- | --- | --- |
| `dev` | Local/dev environment | `com.example.mvicompose.dev` |
| `production` | Production environment | `com.example.mvicompose` |

Available build types:

| Build type | Purpose |
| --- | --- |
| `debug` | Debuggable build, no minify |
| `release` | Non-debuggable build, minify + shrink resources |

Common variants:

```text
devDebug
devRelease
productionDebug
productionRelease
```

Both flavors currently use JSONPlaceholder:

```text
https://jsonplaceholder.typicode.com/
```

Replace the `production` flavor `BASE_URL` when a real production endpoint exists.

## Run And Build

Build dev debug:

```bash
./gradlew :app:assembleDevDebug
```

Install dev debug:

```bash
./gradlew :app:installDevDebug
```

Build production release:

```bash
./gradlew :app:assembleProductionRelease
```

Compile Kotlin for dev debug:

```bash
./gradlew :app:compileDevDebugKotlin
```

Run Android lint:

```bash
./gradlew :app:lint
```

## Environment Notes

The project expects a full JDK 21 with `jlink` available. If VS Code or Gradle reports a missing `jlink`, point the Java/Gradle runtime to a real JDK instead of a bundled JRE.

Find a local JDK 21 on macOS:

```bash
/usr/libexec/java_home -v 21
```

Example VS Code settings:

```json
{
  "java.import.gradle.java.home": "<JDK_21_HOME>",
  "java.jdt.ls.java.home": "<JDK_21_HOME>"
}
```

## Compose Preview

`UserScreen` is split into:

- `UserScreen`: production wrapper that collects state from `UserViewModel`.
- `UserScreenContent`: stateless UI content used by previews.

Available previews:

- Users state
- Loading state
- Error state

## Current Clean Architecture Status

Good foundations:

- UI depends on ViewModel, not directly on repositories or Retrofit.
- ViewModel depends on use case.
- Use case depends on domain repository contract.
- Data repository implements domain contract.
- DTO mapping is separated in `data.mapper`.
- API contract is explicit with `@SerializedName`.

Known improvement areas:

- Replace raw `Result`/`Throwable.message` flow with a domain error model.
- Use a sealed UI state instead of `isLoading + users + error`.
- Guard duplicate `LoadUsers` intents to avoid parallel requests.
- Add unit tests for mapper, repository, use case, and ViewModel state transitions.
- Split layers into Gradle modules if stricter Clean Architecture boundaries are needed.

## Ktlint Compose Config

The project includes `.editorconfig` config so ktlint allows PascalCase names for composable functions:

```ini
ktlint_function_naming_ignore_when_annotated_with = Composable
```
