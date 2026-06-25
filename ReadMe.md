# SpecTrans Driver

Демо версия Android-приложения для водителей мусоровозов для отчетности факта, объемов загрузки.
## Возможности

- получение маршрута с backend
- отображение точек загрузки
- звонок клиенту
- ввод фактического объема
- ввод фактического количества баков
- фото ДО и ПОСЛЕ
- завершение точки
- синхронизация с backend

## Backend

Spring Boot REST API

Функции:

- выдача маршрута
- чтение маршрута из Excel
- запись фактических данных обратно в Excel

## Stack

Android (Java)

Spring Boot

REST API

OkHttp

Gson

Apache POI

Excel

## Screenshots

| Main | Loading Point |
|------|---------------|
| ![](screenshots/main_screen.png) | ![](screenshots/loading_point.png) |

| Complete | Photo |
|----------|-------|
| ![](screenshots/complete_point.png) | ![](screenshots/photo_preview.png) |
