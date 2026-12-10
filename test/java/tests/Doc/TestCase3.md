# Тест-кейс:Вход с валидными данными для заблокированного пользователя в Swag Labs (SauceDemo)

**ID:** TC-CART-003
**Приоритет:** Medium

## Предусловия
1. Открыт браузер Google Chrome.
2. Пользователь находится на странице авторизации: `https://www.saucedemo.com/index.html`.

## Тестовые данные
*   Логин: `locked_out_user`
*   Пароль: `secret_sauce`

## Шаги выполнения (Steps)
| Шаг | Действие | Ожидаемый результат | Фактический результат |
| :--- | :--- | :--- |:---|
| 1 | Ввести логин `locked_out_user` в поле `Username` | В поле отображается введенный текст |
| 2 | Ввести пароль `secret_sauce` в поле `Password` | Текст скрыт точками (маскировка) |
| 3 | Нажать кнопку `Login` | Происходит ошибка о заблокированом пользователе:(`Epic sadface: Sorry, this user has been locked out.`)|Получаем ошибку:`Epic sadface: Sorry, this user has been locked out.`