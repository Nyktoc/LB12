package com.nyktoc.lb12.tests;

import com.nyktoc.lb12.pages.CheckboxesPage;
import com.nyktoc.lb12.tests.base.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckboxesTest extends TestBase {

    @Test
    public void testCheckboxesState() {
        System.out.println("\n=== Тест: Проверка состояния чекбоксов ===");

        CheckboxesPage page = new CheckboxesPage(driver);
        page.navigate();

        System.out.println("На странице " + page.getCheckboxesCount() + " чекбокса");
        System.out.println("Заголовок: " + page.getPageTitle());

        // Проверяем состояние первого чекбокса (должен быть unchecked)
        boolean firstChecked = page.isCheckboxSelected(0);
        System.out.println("Первый чекбокс отмечен: " + firstChecked);
        Assert.assertFalse(firstChecked,
                "Первый чекбокс должен быть unchecked по умолчанию");
        System.out.println("✓ Первый чекбокс unchecked");

        // Проверяем состояние второго чекбокса (должен быть checked)
        boolean secondChecked = page.isCheckboxSelected(1);
        System.out.println("Второй чекбокс отмечен: " + secondChecked);
        Assert.assertTrue(secondChecked,
                "Второй чекбокс должен быть checked по умолчанию");
        System.out.println("✓ Второй чекбокс checked");

        System.out.println("=== Начальное состояние проверено ===");
    }

    @Test
    public void testToggleCheckboxes() {
        System.out.println("\n=== Тест: Переключение чекбоксов ===");

        CheckboxesPage page = new CheckboxesPage(driver);
        page.navigate();

        // 1. Отмечаем первый чекбокс
        page.selectCheckbox(0);
        Assert.assertTrue(page.isCheckboxSelected(0),
                "Первый чекбокс должен стать checked после выбора");
        System.out.println("✓ Первый чекбокс отмечен");

        // 2. Снимаем отметку со второго чекбокса
        page.unselectCheckbox(1);
        Assert.assertFalse(page.isCheckboxSelected(1),
                "Второй чекбокс должен стать unchecked после снятия");
        System.out.println("✓ Снята отметка со второго чекбокса");

        // 3. Переключаем обратно
        page.toggleCheckbox(0);
        Assert.assertFalse(page.isCheckboxSelected(0),
                "Первый чекбокс должен стать unchecked после toggle");

        page.toggleCheckbox(1);
        Assert.assertTrue(page.isCheckboxSelected(1),
                "Второй чекбокс должен стать checked после toggle");

        System.out.println("✓ Обратное переключение выполнено");

        System.out.println("=== Тест переключения пройден ===");
    }
}