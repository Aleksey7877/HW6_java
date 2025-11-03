# HW5_java — Spring Data JPA (H2)

Скелет проекта для ДЗ «Работа с БД. Часть 2».

## Быстрый старт
1) Добавь gradle-wrapper в корень (копией из другого проекта) **или** используй установленный Gradle.
2) `./gradlew clean bootRun`
3) Эндпоинты:
   - GET  http://localhost:8080/api/messages/optimized
   - GET  http://localhost:8080/api/messages/nplus1
   - POST http://localhost:8080/api/messages  (body: { "content": "...", "username": "..." })
   - GET  http://localhost:8080/api/messages/fail/1  (демо LazyInitializationException)
