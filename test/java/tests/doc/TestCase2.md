# Тест-кейс:Вход с невалидными данными пользователя в Swag Labs (SauceDemo)

**ID:** TC-CART-002
**Приоритет:** High

## Предусловия
1. Открыт браузер Google Chrome.
2. Пользователь находится на странице авторизации: `https://www.saucedemo.com/index.html`.

## Тестовые данные
*   Логин: `standard_userrr`
*   Пароль: `secret_sauce`

## Шаги выполнения (Steps)
| Шаг | Действие | Ожидаемый результат | Фактический результат |
| :--- | :--- | :--- |  :--- |
| 1 | Ввести логин `standard_userrr` в поле `Username` | В поле отображается введенный текст | 
| 2 | Ввести пароль `secret_sauce` в поле `Password` | Текст скрыт точками (маскировка) |
| 3 | Нажать кнопку `Login` | Происходит ошибка о некоррктных данных пользователя(`Epic sadface: Username and password do not match any user in this service`) | Наблюдаем об ошибке веденных не коректнных данных пользователя (`Epic sadface: Username and password do not match any user in this service`)|
