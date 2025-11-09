# OpenWeatherMap SDK for Java

A professional Java SDK for accessing OpenWeatherMap API with built-in caching, multiple operation modes, and easy integration with Spring Boot applications.

## 🌟 Features

- **Dual API Support**: Compatible with both API 2.5 (free) and API 3.0 (subscription required)
- **Smart Caching**: Configurable TTL and cache size with two operation modes
- **Spring Boot Auto-configuration**: Zero-config setup with properties
- **Exception Handling**: Comprehensive error handling with meaningful exceptions
- **Thread-safe**: Designed for concurrent usage

## 📦 Installation

### Gradle
Add to your `build.gradle.kts`:

```kotlin
dependencies {
    implementation("com.greatstep:openweather-starter:1.0")
}