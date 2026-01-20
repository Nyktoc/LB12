package com.nyktoc.lb12.tests;

import com.nyktoc.lb12.pages.AddRemoveElementsPage;
import com.nyktoc.lb12.tests.base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddRemoveElementsTest extends TestBase {

    @Test
    public void testAddAndRemoveElements() {
        System.out.println("=== Тест 1: Добавление и удаление элементов ===");

        // 1. Создаем объект страницы
        AddRemoveElementsPage page = new AddRemoveElementsPage(driver);

        // 2. Переходим на страницу
        page.navigate();
        System.out.println("Открыта страница: " + page.getPageTitle());

        // 3. Проверяем начальное состояние
        Assert.assertEquals(page.getDeleteButtonsCount(), 0,
                "Изначально не должно быть кнопок Delete");
        System.out.println("✓ Начальное состояние корректно");

        // 4. Добавляем 2 элемента
        page.addMultipleElements(2);
        Assert.assertEquals(page.getDeleteButtonsCount(), 2,
                "После добавления 2 элементов должно быть 2 кнопки Delete");
        System.out.println("✓ Добавлено 2 элемента");

        // 5. Удаляем первый элемент
        page.clickDeleteButton(0);
        Assert.assertEquals(page.getDeleteButtonsCount(), 1,
                "После удаления должно остаться 1 кнопка Delete");
        System.out.println("✓ Первый элемент удален");

        // 6. Удаляем оставшийся элемент
        page.clickDeleteButton(0);
        Assert.assertEquals(page.getDeleteButtonsCount(), 0,
                "После удаления всех элементов не должно быть кнопок Delete");
        System.out.println("✓ Все элементы удалены");

        System.out.println("=== Тест 1 пройден успешно ===");
    }

    @Test
    public void testMultipleOperations() {
        System.out.println("=== Тест 2: Множественные операции ===");

        AddRemoveElementsPage page = new AddRemoveElementsPage(driver);
        page.navigate();

        // Добавляем 5, удаляем 3, проверяем осталось 2
        page.addMultipleElements(5);
        Assert.assertEquals(page.getDeleteButtonsCount(), 5, "Должно быть 5 кнопок");

        for (int i = 0; i < 3; i++) {
            page.clickDeleteButton(0);
        }

        Assert.assertEquals(page.getDeleteButtonsCount(), 2, "Должно остаться 2 кнопки");
        System.out.println("✓ Сложные операции выполнены корректно");

        System.out.println("=== Тест 2 пройден успешно ===");
    }
}