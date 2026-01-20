package com.nyktoc.lb12.tests;

import com.nyktoc.lb12.pages.AddRemoveElementsPage;
import com.nyktoc.lb12.tests.base.TestBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class AddRemoveElementsTest extends TestBase {

    @Test
    public void testAddAndRemoveElements() {
        System.out.println("\n=== Тест 1: Добавление и удаление элементов ===");

        // 1. Создаем объект страницы
        AddRemoveElementsPage page = new AddRemoveElementsPage(driver);

        // 2. Переходим на страницу
        page.navigate();
        Assert.assertTrue(page.isPageLoaded(), "Страница не загрузилась");
        System.out.println("✓ Страница загружена: " + page.getPageTitle());

        // 3. Проверяем начальное состояние - ДОЛЖНО БЫТЬ 0
        System.out.println("Проверяем начальное состояние...");
        page.waitForNoDeleteButtons(); // Ждем пока точно не будет кнопок
        int initialCount = page.getDeleteButtonsCount();

        if (initialCount > 0) {
            System.out.println("ВНИМАНИЕ: Найдено " + initialCount + " кнопок при старте!");
            // Покажем что нашли
            List<WebElement> buttons = driver.findElements(By.xpath("//button[text()='Delete']"));
            for (WebElement btn : buttons) {
                System.out.println("Кнопка: " + btn.getText() + ", видима: " + btn.isDisplayed());
            }
        }

        Assert.assertEquals(initialCount, 0,
                "Изначально должно быть 0 кнопок Delete. Найдено: " + initialCount);
        System.out.println("✓ Начальное состояние корректно: 0 кнопок Delete");

        // 4. Добавляем 2 элемента
        System.out.println("Добавляем 2 элемента...");
        page.addMultipleElements(2);

        // Даем время для отображения
        sleep(1000);

        int afterAddCount = page.getDeleteButtonsCount();
        Assert.assertEquals(afterAddCount, 2,
                "После добавления 2 элементов должно быть 2 кнопки. Найдено: " + afterAddCount);
        System.out.println("✓ Добавлено 2 элемента");

        // 5. Удаляем первый элемент
        System.out.println("Удаляем первый элемент...");
        page.clickDeleteButton(0);

        // Даем время для удаления
        sleep(1000);

        int afterFirstDelete = page.getDeleteButtonsCount();
        Assert.assertEquals(afterFirstDelete, 1,
                "После удаления одного элемента должно остаться 1. Найдено: " + afterFirstDelete);
        System.out.println("✓ Первый элемент удален");

        // 6. Удаляем оставшийся элемент
        System.out.println("Удаляем оставшийся элемент...");
        page.clickDeleteButton(0);

        sleep(1000);

        int finalCount = page.getDeleteButtonsCount();
        Assert.assertEquals(finalCount, 0,
                "После удаления всех элементов должно быть 0. Найдено: " + finalCount);
        System.out.println("✓ Все элементы удалены");

        System.out.println("=== Тест 1 пройден успешно ===\n");
    }

    @Test
    public void testMultipleOperations() {
        System.out.println("\n=== Тест 2: Множественные операции ===");

        AddRemoveElementsPage page = new AddRemoveElementsPage(driver);
        page.navigate();

        // Проверяем начальное состояние
        Assert.assertEquals(page.getDeleteButtonsCount(), 0,
                "Должно быть 0 кнопок при старте");

        // Добавляем 5 элементов
        page.addMultipleElements(5);
        sleep(1000);

        Assert.assertEquals(page.getDeleteButtonsCount(), 5,
                "Должно быть 5 кнопок после добавления");
        System.out.println("✓ Добавлено 5 элементов");

        // Удаляем 3 элемента (всегда удаляем первый)
        for (int i = 0; i < 3; i++) {
            page.clickDeleteButton(0);
            sleep(300);
        }

        sleep(1000);
        Assert.assertEquals(page.getDeleteButtonsCount(), 2,
                "Должно остаться 2 кнопки после удаления 3");
        System.out.println("✓ Удалено 3 элемента, осталось 2");

        // Удаляем оставшиеся 2
        page.clickDeleteButton(0);
        page.clickDeleteButton(0);
        sleep(1000);

        Assert.assertEquals(page.getDeleteButtonsCount(), 0,
                "Должно быть 0 кнопок после удаления всех");
        System.out.println("✓ Все элементы удалены");

        System.out.println("=== Тест 2 пройден успешно ===\n");
    }

    @Test
    public void testDiagnostic() {
        System.out.println("\n=== Диагностика страницы ===");

        // Открываем страницу напрямую
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");

        // Ждем загрузки
        sleep(2000);

        // Проверяем заголовок
        String title = driver.getTitle();
        System.out.println("1. Заголовок страницы: " + title);
        Assert.assertTrue(title.contains("The Internet"), "Неверный заголовок");

        // Проверяем наличие кнопки Add Element
        WebElement addButton = driver.findElement(By.xpath("//button[text()='Add Element']"));
        System.out.println("2. Кнопка Add Element найдена: " + addButton.isDisplayed());
        Assert.assertTrue(addButton.isDisplayed(), "Кнопка Add Element не найдена");

        // Проверяем все кнопки на странице
        List<WebElement> allButtons = driver.findElements(By.tagName("button"));
        System.out.println("3. Всего кнопок на странице: " + allButtons.size());

        for (int i = 0; i < allButtons.size(); i++) {
            WebElement btn = allButtons.get(i);
            System.out.println("   Кнопка " + i + ": '" + btn.getText() +
                    "' (видима: " + btn.isDisplayed() + ")");
        }

        // Проверяем кнопки Delete
        List<WebElement> deleteButtons = driver.findElements(By.xpath("//button[text()='Delete']"));
        System.out.println("4. Кнопок Delete найдено: " + deleteButtons.size());

        // Если есть кнопки - покажем детали
        if (!deleteButtons.isEmpty()) {
            System.out.println("   ВНИМАНИЕ: На странице есть кнопки Delete!");
            for (int i = 0; i < deleteButtons.size(); i++) {
                WebElement btn = deleteButtons.get(i);
                System.out.println("   Кнопка Delete " + i + ": " +
                        "видима=" + btn.isDisplayed() + ", " +
                        "активна=" + btn.isEnabled() + ", " +
                        "класс=" + btn.getAttribute("class"));
            }
        } else {
            System.out.println("   ✓ Нет кнопок Delete при загрузке - это правильно!");
        }

        Assert.assertEquals(deleteButtons.size(), 0,
                "При загрузке страницы не должно быть кнопок Delete");

        System.out.println("=== Диагностика завершена успешно ===\n");
    }
}