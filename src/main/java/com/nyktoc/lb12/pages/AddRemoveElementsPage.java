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

    private final By pageTitleLocator = By.tagName("h3");

    // Конструктор
    public AddRemoveElementsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // Методы
    public void navigate() {
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
        wait.until(ExpectedConditions.presenceOfElementLocated(pageTitleLocator));
    }

    public void clickAddElement() {
        wait.until(ExpectedConditions.elementToBeClickable(addElementButton));
        addElementButton.click();
    }

    public void clickDeleteButton(int index) {
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.xpath("//button[text()='Delete']"), index
        ));
        if (index < deleteButtons.size()) {
            deleteButtons.get(index).click();
        }
    }

    public int getDeleteButtonsCount() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.xpath("//button[text()='Delete']")
        ));
        return deleteButtons.size();
    }

    public void addMultipleElements(int count) {
        for (int i = 0; i < count; i++) {
            clickAddElement();
            try {
                Thread.sleep(200); // Небольшая пауза для визуализации
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public String getPageTitle() {
        return driver.findElement(pageTitleLocator).getText();
    }
}