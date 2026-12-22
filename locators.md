# SauceDemo — Locators

Website: https://www.saucedemo.com/

## 1. ID

Locator:
`By.id("user-name")`

Element:
Username input field

Description:
The locator finds the username input field using
its unique ID attribute.

HTML attribute:
`id="user-name"`


## 2. ClassName

Locator:
`By.className("login_logo")`

Element:
Swag Labs logo

Description:
The locator finds the application logo using
its class attribute.

HTML attribute:
`class="login_logo"`


## 3. XPath

Locator:
`By.xpath("//input[@id='password']")`

Element:
Password input field

Description:
The locator finds the input element whose ID
attribute equals "password".

HTML attribute:
`id="password"`


## 4. CSS Selector

Locator:
`By.cssSelector("input[data-test='login-button']")`

Element:
Login button

Description:
The locator finds the input element using its
data-test attribute.

HTML attribute:
`data-test="login-button"`