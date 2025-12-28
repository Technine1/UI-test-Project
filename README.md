# Проект автоматизированных UI-тестов (Web + Mobile)

Проект содержит автоматизированные тесты пользовательского интерфейса для:
- веб-сайта `https://books.toscrape.com/` (на базе Selenium + TestNG);
- мобильного Android-приложения Wikipedia (на базе Appium + TestNG).

Это учебный проект, но все сценарии реализованы с учётом реальных практик автоматизации.

## Требования к окружению

- Java 11 или выше (рекомендуется актуальная LTS-версия)
- Maven 3.x или выше
- Google Chrome (актуальная версия)
- Android SDK (с эмулятором или подключённым реальным устройством)
- Appium Server (локально запущенный, версия 1.x или 2.x)

## Структура проекта

- `src/test/java/com/example/tests/web/pages` — Page Object'ы для сайта books.toscrape.com
- `src/test/java/com/example/tests/web/tests` — веб-тесты (TestNG, группы `web` и `web-legacy`)
- `src/test/java/com/example/tests/mobile/pages` — Page Object'ы для экранов приложения Wikipedia
- `src/test/java/com/example/tests/mobile/tests` — мобильные тесты (TestNG, группа `mobile`)
- `src/test/java/com/example/tests/common` — общие утилиты (чтение конфига, фабрики драйверов и т.д.)
- `src/test/resources/config.properties` — файл конфигурации (URL сайта, параметры Appium, устройство)

## Веб-тесты (Selenium + TestNG)

Тесты работают с сайтом `https://books.toscrape.com/`. Реализованы Page Object'ы (`HomePage`, `CategoryPage`, `BookPage`, `MainPage`, `ProductPage`) и набор сценариев.

**Основные сценарии (группа `web`):**

- `travelCategoryHeaderShouldBeCorrect` — переход в категорию Travel и проверка заголовка.
- `firstBookDetailsShouldBeDisplayed` — открытие первой книги в категории Travel, проверка названия, цены, наличия и кнопки Add to basket.
- `bookTitleShouldMatchBetweenListAndDetails` — сравнение названия книги в списке и на детальной странице.
- `paginationShouldChangeBooksList` — проверка изменения списка книг при переходе на следующую страницу пагинации.

**Дополнительные (legacy) сценарии (группа `web-legacy`):**

- `NavigationTest` — переход в категорию по имени и проверка заголовка.
- `ProductDetailsTest` — проверка деталей продукта при переходе из категории и с главной страницы.
- `PaginationTest` — проверка пагинации в категории Mystery (где есть вторая страница).

Все веб-тесты используют явные ожидания (`WebDriverWait` + `ExpectedConditions`) и паттерн Page Object Model.

### Как запустить веб-тесты

Все тесты проекта:

```bash
mvn test
Только основные веб-тесты:
Bashmvn -Dgroups=web test
Дополнительные (legacy) веб-тесты:
Bashmvn -Dgroups=web-legacy test
Мобильные тесты (Appium + TestNG для Android)
Мобильная часть тестирует официальное Android-приложение Wikipedia с использованием Appium Java Client и драйвера UiAutomator2.
Параметры подключения берутся из src/test/resources/config.properties:

mobile.platformName — Android
mobile.deviceName — имя эмулятора/устройства (видно в adb devices)
mobile.automationName — UiAutomator2
mobile.appPackage — org.wikipedia
mobile.appActivity — org.wikipedia.main.MainActivity
mobile.appiumServerUrl — адрес запущенного Appium-сервера (например, http://127.0.0.1:4723)

На устройстве/эмуляторе должно быть установлено приложение Wikipedia.
Реализованные сценарии (группа mobile):

SearchArticleTest
Запуск приложения, пропуск онбординга, поиск по слову Selenium, открытие первой статьи и проверка наличия заголовка.
ArticleScrollTest
Поиск статьи Selenium, запоминание заголовка, скролл страницы вниз жестом mobile: scrollGesture, проверка, что заголовок остался прежним.
ThemeDialogTest
Открытие статьи, нажатие кнопки Theme в нижнем тулбаре, появление диалога тем и проверка наличия переключателя системной темы.

Онбординг ("Skip") и возможные попапы автоматически закрываются в соответствующих Page Object'ах.
Как запустить мобильные тесты

Подготовьте окружение:
Установите и настройте Android SDK (переменные окружения ANDROID_HOME / ANDROID_SDK_ROOT).
adb devices должен показывать ваше устройство/эмулятор в статусе device.
Запустите Appium-сервер (команда appium) на адресе из config.properties.
Установите приложение Wikipedia (пакет org.wikipedia).

Запуск:

Bashmvn -Dgroups=mobile test
Технические детали

Язык: Java (целевая версия 11, но совместимо с более новыми)
Сборка: Maven
Веб: Selenium WebDriver 4.x + TestNG + WebDriverManager (автоматическое управление драйверами)
Мобильное: Appium Java Client + TestNG
Архитектура: Page Object Model для веб- и мобильных страниц

Утилита Config читает config.properties, фабрики WebDriverFactory и MobileDriverFactory создают соответствующие драйверы.
Команды запуска (коротко)

Все тесты: mvn test
Только веб (основные): mvn -Dgroups=web test
Только мобильные: mvn -Dgroups=mobile test
Дополнительные веб-тесты: mvn -Dgroups=web-legacy test
