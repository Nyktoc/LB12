package com.nyktoc.lb12.tests.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class TestBase {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected final String BASE_URL = "https://the-internet.herokuapp.com";

    @BeforeMethod
    public void setUp() {
        System.out.println("=== Настраиваем драйвер ===");
        WebDriverManager.chromedriver().setup();

        // Опции для Chrome (можно добавить headless для CI)
        ChromeOptions options = new ChromeOptions();
        // options.addArguments("--headless"); // Раскомментировать для запуска без UI
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        System.out.println("✓ Драйвер готов к работе");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        System.out.println("=== Закрываем драйвер ===");
        if (driver != null) {
            driver.quit();
            System.out.println("✓ Драйвер закрыт");
        }
    }

    public void sleep(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}