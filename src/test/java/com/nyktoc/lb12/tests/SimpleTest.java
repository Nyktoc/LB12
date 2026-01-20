package com.nyktoc.lb12.tests;

import com.nyktoc.lb12.tests.base.TestBase;
import org.testng.annotations.Test;

public class SimpleTest extends TestBase {

    @Test
    public void testOpenBrowser() {
        System.out.println("=== Начало теста: Открытие браузера ===");

        driver.get(BASE_URL);

        System.out.println("Заголовок страницы: " + driver.getTitle());
        System.out.println("URL: " + driver.getCurrentUrl());
        System.out.println("Размер окна: " + driver.manage().window().getSize());

        // Проверки
        String expectedTitle = "The Internet";
        String actualTitle = driver.getTitle();

        assert actualTitle.equals(expectedTitle) :
                "Неправильный заголовок. Ожидалось: " + expectedTitle + ", получено: " + actualTitle;

        assert driver.getCurrentUrl().equals(BASE_URL + "/") :
                "Неправильный URL";

        System.out.println("✓ Все проверки пройдены!");
        System.out.println("=== Тест завершен успешно ===");
    }

    @Test
    public void testNavigation() {
        System.out.println("=== Тест навигации ===");

        driver.get(BASE_URL + "/add_remove_elements/");
        System.out.println("Открыта страница: " + driver.getTitle());

        sleep(1000); // Пауза для наглядности

        driver.get(BASE_URL + "/checkboxes");
        System.out.println("Открыта страница: " + driver.getTitle());

        sleep(1000);

        driver.navigate().back();
        System.out.println("Вернулись назад: " + driver.getTitle());

        System.out.println("✓ Навигация работает!");
    }
}