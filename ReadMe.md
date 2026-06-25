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

https://github.com/grandfourmi/spec-trans-driver-backend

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

| Main                             | Loading Point |
|----------------------------------|---------------|
| ![](screenshots/main_screen.jpg) | ![](screenshots/loading_point.jpg) |

| Complete | Photo |
|----------|-------|
| ![](screenshots/complete_point.jpg) | ![](screenshots/photo_preview.jpg) |


