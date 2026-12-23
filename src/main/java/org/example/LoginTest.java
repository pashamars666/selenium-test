package org.example;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.TimeoutException;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class LoginTest {

    private static int failedChecks = 0;

    // Website URLs
    private static final String SAUCEDEMO_URL =
            "https://www.saucedemo.com/";

    private static final String DYNAMIC_LOADING_URL =
            "https://the-internet.herokuapp.com/dynamic_loading/1";


    // Expected page title
    // Здесь можно менять ожидаемый текст
    private static final String EXPECTED_TITLE_TEXT =
            "Swag Labs";


    // Maximum waiting time
    private static final Duration TIMEOUT =
            Duration.ofSeconds(10);


    // Locator 1: ID
    private static final By USERNAME_BY_ID =
            By.id("user-name");


    // Locator 2: ClassName
    private static final By LOGO_BY_CLASS =
            By.className("login_logo");


    // Locator 3: XPath
    private static final By PASSWORD_BY_XPATH =
            By.xpath("//input[@id='password']");


    // Locator 4: CSS Selector
    private static final By LOGIN_BUTTON_BY_CSS =
            By.cssSelector("input[data-test='login-button']");


    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {

            // SauceDemo checks
            runSauceDemoChecks(driver);

            // Dynamic Loading check
            runDynamicLoadingCheck(driver);

            System.out.println();
            System.out.println("=================================");
            if (failedChecks == 0) {
                System.out.println("ALL CHECKS COMPLETED SUCCESSFULLY");
            } else {
                System.out.println("CHECKS COMPLETED WITH " + failedChecks + " FAILURE(S)");
            }
            System.out.println("=================================");

        } finally {

            // Always close browser session
            driver.quit();

            System.out.println("Browser session closed.");

        }
    }


    // ==========================================
    // SAUCEDEMO
    // ==========================================

    private static void runSauceDemoChecks(WebDriver driver) {

        System.out.println("\n===== SAUCEDEMO CHECKS =====");

        driver.get(SAUCEDEMO_URL);

        WebDriverWait wait =
                new WebDriverWait(driver, TIMEOUT);


        // Verify page title
        verifyTitleContains(
                driver,
                wait
        );


        // Verify four locator types

        verifyElement(
                driver,
                wait,
                USERNAME_BY_ID,
                "Username input - ID"
        );


        verifyElement(
                driver,
                wait,
                LOGO_BY_CLASS,
                "Swag Labs logo - ClassName"
        );


        verifyElement(
                driver,
                wait,
                PASSWORD_BY_XPATH,
                "Password input - XPath"
        );


        verifyElement(
                driver,
                wait,
                LOGIN_BUTTON_BY_CSS,
                "Login button - CSS Selector"
        );

    }


    // ==========================================
    // UNIVERSAL PAGE TITLE CHECK
    // ==========================================

    private static void verifyTitleContains(
            WebDriver driver,
            WebDriverWait wait
    ) {
        try {
            wait.until(
                    ExpectedConditions.titleContains(EXPECTED_TITLE_TEXT)
            );

            System.out.println(
                    "[PASS] Expected title: " + EXPECTED_TITLE_TEXT +
                    " | Actual title: " + driver.getTitle()
            );

        } catch (TimeoutException e) {
            check(
                    false,
                    "Title verification failed! Expected title to contain: " +
                            EXPECTED_TITLE_TEXT + " | Actual title: " + driver.getTitle()
            );
        }
    }
    // ==========================================
    // ELEMENT VERIFICATION
    // ==========================================

    private static void verifyElement(
            WebDriver driver,
            WebDriverWait wait,
            By locator,
            String description
    ) {

        WebElement element;
        try {
            element = wait.until(
                    ExpectedConditions.presenceOfElementLocated(locator)
            );
        } catch (TimeoutException e) {
            check(false, description + " was not found before timeout");
            return;
        }


        // Find all matching elements
        List<WebElement> elements =
                driver.findElements(locator);


        // Check that locator finds exactly one element
        check(
                elements.size() == 1,
                description + " is unique"
        );


        // Check element visibility
        check(
                element.isDisplayed(),
                description + " is visible"
        );

    }


    // ==========================================
    // DYNAMIC LOADING
    // ==========================================

    private static void runDynamicLoadingCheck(WebDriver driver) {

        System.out.println("\n===== DYNAMIC LOADING CHECK =====");

        driver.get(DYNAMIC_LOADING_URL);

        WebDriverWait wait =
                new WebDriverWait(driver, TIMEOUT);


        // Locator of the Start button
        By startButton =
                By.cssSelector("#start button");


        // Locator of the delayed element
        By resultLocator =
                By.cssSelector("#finish h4");


        System.out.println("Waiting for Start button...");


        WebElement button;
        try {
            button = wait.until(
                    ExpectedConditions.elementToBeClickable(startButton)
            );
        } catch (TimeoutException e) {
            check(false, "Start button did not become clickable before timeout");
            return;
        }


        // Click Start
        button.click();

        System.out.println("Start button clicked.");


        // Wait until delayed element becomes visible
        WebElement result;
        try {
            result = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(resultLocator)
            );
        } catch (TimeoutException e) {
            check(false, "Dynamic result did not become visible before timeout");
            return;
        }


        // Get actual text
        String actualText = result.getText().trim();

        System.out.println("Received text: " + actualText);


        // Verify expected text
        check(
                actualText.equals("Hello World!"),
                "Dynamic element contains Hello World!"
        );

    }


    // ==========================================
    // GENERAL CHECK METHOD
    // ==========================================

    private static void check(
            boolean condition,
            String description
    ) {

        if (!condition) {

            System.err.println("[FAIL] " + description);
            failedChecks++;
            return;

        }

        System.out.println("[PASS] " + description);

    }

}
