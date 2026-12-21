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

Демонстрация в Chrome с расширением, позволяющим включать XSLT.

## Запуск

БД та же, что в ЛР2 (polyclinic), пересоздавать не нужно.
Пароль к БД задается в application.properties (spring.datasource.password).

    mvn spring-boot:run

http://localhost:8080 - веб-интерфейс, /api/... - REST.

## Проверка

Браузер (Firefox; в Chrome - с расширением XSLT Polyfill):
- http://localhost:8080/api/patients - HTML-таблица (XML + XSL), навигация по ссылкам;
- http://localhost:8080/api/patients?format=json - тот же список в JSON.

Сырой XML, видно <?xml-stylesheet ...?> в начале ответа:

    curl.exe http://localhost:8080/api/patients

CRUD из PowerShell. Тело запроса лежит в test.json (в корне проекта),
чтобы PowerShell не ломал кавычки в JSON:

    curl.exe -X POST "http://localhost:8080/api/patients?format=json" -H "Content-Type: application/json" -d "@test.json"
    curl.exe -X PUT "http://localhost:8080/api/patients/4?format=json" -H "Content-Type: application/json" -d "@test.json"
    curl.exe -X DELETE http://localhost:8080/api/patients/4

XML на вход:

    curl.exe -X POST "http://localhost:8080/api/patients?format=xml" -H "Content-Type: application/xml" -d "<patient><fullName>Тестов Тест Тестович</fullName><birthDate>2000-01-01</birthDate><doctor><id>1</id></doctor><room><id>2</id></room></patient>"

Ошибки:

    curl.exe -i http://localhost:8080/api/patients/9999

404 - запись не найдена; 400 - нарушено бизнес-правило (пустое ФИО,
переполненная палата), текст ошибки в поле message.

## Соответствие заданиям

| Задание | Где |
|---|---|
| 1. Сравнение и выбор | раздел выше |
| 2. REST API | пакет rest |
| 3. JSON + XML | WebConfig, XslXmlConverter |
| 4. XSL в статике | static/xsl |
| 5. xml-stylesheet в ответе | XslXmlConverter.writeInternal |
| 6. Всё вместе работает | раздел запуска и проверки |

## Скриншоты

XML + XSL в браузере:

![Список пациентов](docs/img/api/patients/list.png)
![Пациент](docs/img/api/patients/single.png)
![Список врачей](docs/img/api/doctors/list.png)
![Врач](docs/img/api/doctors/single.png)
![Список палат](docs/img/api/chambers/list.png)
![Палата](docs/img/api/chambers/single.png)

Сырой XML с xml-stylesheet:

![XML пациентов](docs/img/api/patients/xml.png)
![XML врачей](docs/img/api/doctors/xml.png)
![XML палат](docs/img/api/chambers/xml.png)

JSON и XML на вход и выход:

![Ввод JSON и XML](docs/img/api/XML_JSON_INPUT.png)
![Вывод JSON и XML](docs/img/api/XML_JSON_OUTPUT.png)
![Подтверждение форматов](docs/img/api/XML_JSON_PROOF.png)

Ошибка 404:

![404](docs/img/api/ErrorMessage404.png)