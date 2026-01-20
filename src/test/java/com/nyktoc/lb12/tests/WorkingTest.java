package com.nyktoc.lb12.tests;

import com.nyktoc.lb12.tests.base.TestBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class WorkingTest extends TestBase {

    @Test
    public void testWorkingAddRemoveElements() {
        System.out.println("\n=== РАБОЧИЙ ТЕСТ: Add/Remove Elements ===");

        // 1. Открываем страницу
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");

        // 2. Ждем загрузки
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//h3[text()='Add/Remove Elements']")
        ));

        // 3. Находим кнопку Add Element
        WebElement addButton = driver.findElement(By.xpath("//button[text()='Add Element']"));
        Assert.assertTrue(addButton.isDisplayed(), "Кнопка Add Element не найдена");
        System.out.println("✓ Кнопка Add Element найдена");

        // 4. Проверяем начальное состояние
        List<WebElement> deleteButtons = driver.findElements(By.xpath("//button[text()='Delete']"));
        System.out.println("Кнопок Delete при загрузке: " + deleteButtons.size());

        // Если есть кнопки - удаляем их
        for (WebElement button : deleteButtons) {
            if (button.isDisplayed()) {
                button.click();
                System.out.println("Удалена существующая кнопка");
                sleep(500);
            }
        }

        // 5. Теперь добавляем 2 новые кнопки
        addButton.click();
        sleep(500);
        addButton.click();
        sleep(500);

        // 6. Проверяем что добавилось 2 кнопки
        deleteButtons = driver.findElements(By.xpath("//button[text()='Delete']"));
        int visibleCount = 0;
        for (WebElement button : deleteButtons) {
            if (button.isDisplayed()) {
                visibleCount++;
            }
        }

        System.out.println("Видимых кнопок Delete после добавления: " + visibleCount);
        Assert.assertEquals(visibleCount, 2, "Должно быть 2 видимых кнопки");

        // 7. Удаляем первую кнопку
        if (visibleCount > 0) {
            deleteButtons.get(0).click();
            sleep(500);
        }

        // 8. Проверяем что осталась 1 кнопка
        deleteButtons = driver.findElements(By.xpath("//button[text()='Delete']"));
        visibleCount = 0;
        for (WebElement button : deleteButtons) {
            if (button.isDisplayed()) {
                visibleCount++;
            }
        }

        System.out.println("Осталось кнопок после удаления: " + visibleCount);
        Assert.assertEquals(visibleCount, 1, "Должна остаться 1 кнопка");

        // 9. Удаляем последнюю кнопку
        if (visibleCount > 0) {
            deleteButtons.get(0).click();
            sleep(500);
        }

        // 10. Проверяем что кнопок нет
        deleteButtons = driver.findElements(By.xpath("//button[text()='Delete']"));
        visibleCount = 0;
        for (WebElement button : deleteButtons) {
            if (button.isDisplayed()) {
                visibleCount++;
            }
        }

        System.out.println("Кнопок после удаления всех: " + visibleCount);
        Assert.assertEquals(visibleCount, 0, "Не должно быть кнопок");

        System.out.println("✓ Тест пройден успешно!");
        System.out.println("=== ТЕСТ ЗАВЕРШЕН ===\n");
    }

    @Test
    public void testWorkingCheckboxes() {
        System.out.println("\n=== РАБОЧИЙ ТЕСТ: Checkboxes ===");

        driver.get("https://the-internet.herokuapp.com/checkboxes");

        List<WebElement> checkboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
        Assert.assertEquals(checkboxes.size(), 2, "Должно быть 2 чекбокса");

        // Первый чекбокс должен быть unchecked
        Assert.assertFalse(checkboxes.get(0).isSelected(), "Первый чекбокс должен быть unchecked");

        // Второй чекбокс должен быть checked
        Assert.assertTrue(checkboxes.get(1).isSelected(), "Второй чекбокс должен быть checked");

        System.out.println("✓ Начальное состояние проверено");

        // Изменяем состояния
        checkboxes.get(0).click(); // Отмечаем первый
        checkboxes.get(1).click(); // Снимаем второй

        sleep(500);

        // Проверяем изменения
        Assert.assertTrue(checkboxes.get(0).isSelected(), "Первый чекбокс должен быть checked");
        Assert.assertFalse(checkboxes.get(1).isSelected(), "Второй чекбокс должен быть unchecked");

        System.out.println("✓ Изменения состояния проверены");
        System.out.println("=== ТЕСТ ЗАВЕРШЕН ===\n");
    }

    @Test
    public void testWorkingDropdown() {
        System.out.println("\n=== РАБОЧИЙ ТЕСТ: Dropdown ===");

        driver.get("https://the-internet.herokuapp.com/dropdown");

        // Находим dropdown
        WebElement dropdown = driver.findElement(By.id("dropdown"));
        Assert.assertTrue(dropdown.isDisplayed(), "Dropdown не найден");

        // Создаем объект Select
        org.openqa.selenium.support.ui.Select select = new org.openqa.selenium.support.ui.Select(dropdown);

        // Проверяем количество опций
        List<WebElement> options = select.getOptions();
        System.out.println("Количество опций в dropdown: " + options.size());
        Assert.assertTrue(options.size() >= 3, "Должно быть минимум 3 опции");

        // Выбираем Option 1
        select.selectByVisibleText("Option 1");
        Assert.assertEquals(select.getFirstSelectedOption().getText(), "Option 1",
                "Должен быть выбран Option 1");
        System.out.println("✓ Выбран Option 1");

        // Выбираем Option 2
        select.selectByVisibleText("Option 2");
        Assert.assertEquals(select.getFirstSelectedOption().getText(), "Option 2",
                "Должен быть выбран Option 2");
        System.out.println("✓ Выбран Option 2");

        System.out.println("=== ТЕСТ ЗАВЕРШЕН ===\n");
    }

    @Test
    public void testWorkingInputs() {
        System.out.println("\n=== РАБОЧИЙ ТЕСТ: Inputs ===");

        driver.get("https://the-internet.herokuapp.com/inputs");

        // Находим поле ввода
        WebElement inputField = driver.findElement(By.tagName("input"));
        Assert.assertTrue(inputField.isDisplayed(), "Поле ввода не найдено");

        // Проверяем что поле пустое
        Assert.assertEquals(inputField.getAttribute("value"), "", "Поле должно быть пустым");

        // Вводим число
        inputField.sendKeys("123");
        Assert.assertEquals(inputField.getAttribute("value"), "123", "Должно быть введено 123");
        System.out.println("✓ Введено число 123");

        // Очищаем поле
        inputField.clear();
        Assert.assertEquals(inputField.getAttribute("value"), "", "Поле должно быть очищено");

        // Используем стрелки
        inputField.sendKeys("5");

        // Стрелка вверх
        inputField.sendKeys(org.openqa.selenium.Keys.ARROW_UP);
        Assert.assertEquals(inputField.getAttribute("value"), "6", "Должно быть 6 после стрелки вверх");
        System.out.println("✓ Стрелка вверх работает");

        // Стрелка вниз
        inputField.sendKeys(org.openqa.selenium.Keys.ARROW_DOWN);
        inputField.sendKeys(org.openqa.selenium.Keys.ARROW_DOWN);
        Assert.assertEquals(inputField.getAttribute("value"), "4", "Должно быть 4 после двух стрелок вниз");
        System.out.println("✓ Стрелка вниз работает");

        System.out.println("=== ТЕСТ ЗАВЕРШЕН ===\n");
    }
}