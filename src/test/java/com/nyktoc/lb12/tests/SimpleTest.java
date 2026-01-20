package com.nyktoc.lb12.tests;

import com.nyktoc.lb12.tests.base.TestBase;
import org.testng.annotations.Test;

public class SimpleTest extends TestBase {

    @Test
    public void testOpenBrowser() {
        System.out.println("\n=== Тест: Открытие браузера ===");

        driver.get(BASE_URL);

        System.out.println("Заголовок страницы: " + driver.getTitle());
        System.out.println("URL: " + driver.getCurrentUrl());

        // Простые проверки
        assert driver.getTitle().contains("The Internet") : "Неправильный заголовок";
        assert driver.getCurrentUrl().startsWith(BASE_URL) : "Неправильный URL";

        System.out.println("✓ Все проверки пройдены!");
        System.out.println("=== Тест завершен успешно ===");
    }
}