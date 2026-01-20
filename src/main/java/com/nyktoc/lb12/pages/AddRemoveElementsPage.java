package com.nyktoc.lb12.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AddRemoveElementsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Локаторы
    @FindBy(xpath = "//button[text()='Add Element']")
    private WebElement addElementButton;

    @FindBy(xpath = "//button[text()='Delete']")
    private List<WebElement> deleteButtons;

    private final By pageTitleLocator = By.xpath("//h3[text()='Add/Remove Elements']");
    private final By deleteButtonsLocator = By.xpath("//button[text()='Delete']");

    public AddRemoveElementsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public void navigate() {
        System.out.println("Переход на страницу Add/Remove Elements...");
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");

        // Ждем заголовок
        wait.until(ExpectedConditions.presenceOfElementLocated(pageTitleLocator));

        // Ждем пока НЕ будет кнопок Delete (0 кнопок)
        wait.until(ExpectedConditions.numberOfElementsToBe(deleteButtonsLocator, 0));

        System.out.println("Страница загружена, кнопок Delete: 0");
    }

    public void clickAddElement() {
        System.out.println("Нажимаем кнопку Add Element");
        wait.until(ExpectedConditions.elementToBeClickable(addElementButton));
        addElementButton.click();
        sleep(500); // Пауза для анимации
    }

    public void clickDeleteButton(int index) {
        System.out.println("Удаляем элемент №" + (index + 1));

        // Ждем пока появится нужное количество элементов
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                deleteButtonsLocator, index
        ));

        List<WebElement> buttons = driver.findElements(deleteButtonsLocator);
        if (index < buttons.size()) {
            buttons.get(index).click();
            sleep(500); // Пауза для анимации
        } else {
            throw new IndexOutOfBoundsException("Элемент с индексом " + index + " не существует");
        }
    }

    public int getDeleteButtonsCount() {
        // Сначала ждем появления элементов
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(deleteButtonsLocator));

        // Теперь считаем
        List<WebElement> buttons = driver.findElements(deleteButtonsLocator);
        int count = 0;

        // Считаем только видимые кнопки
        for (WebElement button : buttons) {
            if (button.isDisplayed()) {
                count++;
            }
        }

        System.out.println("Найдено видимых кнопок Delete: " + count);
        return count;
    }

    public void addMultipleElements(int count) {
        System.out.println("Добавляем " + count + " элементов");
        for (int i = 0; i < count; i++) {
            clickAddElement();
            System.out.println("Добавлен элемент " + (i + 1));
        }
    }

    public String getPageTitle() {
        return driver.findElement(pageTitleLocator).getText();
    }

    public boolean isPageLoaded() {
        try {
            return driver.findElement(pageTitleLocator).isDisplayed() &&
                    driver.findElement(pageTitleLocator).getText().equals("Add/Remove Elements");
        } catch (Exception e) {
            return false;
        }
    }

    public void waitForNoDeleteButtons() {
        // Ждем пока не будет кнопок Delete
        wait.until(ExpectedConditions.numberOfElementsToBe(deleteButtonsLocator, 0));
    }

    private void sleep(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}