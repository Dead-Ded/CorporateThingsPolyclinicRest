# Автор

Мусаилов Д.Р.
ПМИ: 6132-010402D

# Поликлиника - RESTful веб-сервис

Практическая работа 3: REST API поверх приложения из ЛР2 (Spring Boot).
База: https://github.com/Dead-Ded/CorporateThingsPolyclinicSpring

## Стек

- Java 17+, Spring Boot (Spring MVC, Spring Data JPA)
- Jackson (JSON) + jackson-dataformat-xml (XML)
- XSLT 1.0 для отображения XML в браузере
- PostgreSQL, Maven

## Выбор технологии (задание 1)

| Критерий | JAX-RS (Jakarta RS) | Spring REST |
|---|---|---|
| Статус | стандарт Jakarta EE (Jersey, RESTEasy) | часть Spring MVC |
| Аннотации | @Path, @GET, @Produces | @RestController, @GetMapping |
| Сервер | нужен контейнер (GlassFish и т.п.) | встроенный Tomcat |
| JSON/XML | провайдеры подключаются отдельно | Jackson из коробки, XML - одна зависимость |
| Интеграция с БД | CDI/EJB, мост к Spring | Spring Data JPA уже в приложении |

Выбран Spring REST, а не JAX-RS
- У меня на работе применяется именно Spring REST
- ЛР2 **уже** написана на Spring Boot, сервисы и БД переиспользуются;
- есть встроенный Tomcat, не нужен контейнер по типу GlassFish;
- JSON и XML из коробки (Jackson + одна зависимость для XML);

## API (задание 2)

Базовый префикс /api. Ресурсы: patients, doctors, rooms.

| Метод | URL | Действие |
|---|---|---|
| GET | /api/{resource} | список |
| GET | /api/{resource}/{id} | один объект |
| POST | /api/{resource} | создать (201 + Location) |
| PUT | /api/{resource}/{id} | обновить |
| DELETE | /api/{resource}/{id} | удалить (204) |

Ошибки: 404 (не найдено), 400 (нарушено бизнес-правило).
Тело ошибки: {"message":"..."} / <error><message>...</message></error>.

## Форматы (задание 3)

Один URL отдает JSON и XML:
- по умолчанию XML (удобно для браузера и XSLT);
- JSON: параметр ?format=json или заголовок Accept: application/json;
- параметр ?format=xml / ?format=json имеет приоритет над Accept;
- POST/PUT принимают Content-Type: application/json или application/xml.

## XSL (задания 4-5)

- static/xsl/*.xsl - преобразования XML -> HTML с навигацией;
- XslXmlConverter добавляет <?xml-stylesheet ...?> в начало XML-ответов;
- браузер сам применяет XSL и рисует HTML-страницу.

Внимание: Chrome 158+ и Edge 159+ отключили XSLT (конец 2026).
Демонстрация в Firefox, либо политика XSLTEnabled для Chrome/Edge.

## Запуск

БД та же, что в ЛР2 (polyclinic), пересоздавать не нужно.

    mvn spring-boot:run

http://localhost:8080 - веб-интерфейс, /api/... - REST.

## Соответствие заданиям

| Задание | Где |
|---|---|
| 1. Сравнение и выбор | раздел выше |
| 2. REST API | пакет rest |
| 3. JSON + XML | WebConfig, XslXmlConverter |
| 4. XSL в статике | static/xsl |
| 5. xml-stylesheet в ответе | XslXmlConverter.writeInternal |
| 6. Всё вместе работает | раздел запуска и проверки |