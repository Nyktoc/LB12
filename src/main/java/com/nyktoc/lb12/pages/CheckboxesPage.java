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

public class CheckboxesPage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(css = "input[type='checkbox']")
    private List<WebElement> checkboxes;

    private final By pageTitleLocator = By.tagName("h3");

    public CheckboxesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void navigate() {
        driver.get("https://the-internet.herokuapp.com/checkboxes");
        wait.until(ExpectedConditions.presenceOfElementLocated(pageTitleLocator));
        wait.until(ExpectedConditions.visibilityOfAllElements(checkboxes));
    }

    public WebElement getCheckbox(int index) {
        wait.until(ExpectedConditions.visibilityOfAllElements(checkboxes));
        if (index >= 0 && index < checkboxes.size()) {
            return checkboxes.get(index);
        }
        throw new IndexOutOfBoundsException("Чекбокс с индексом " + index + " не найден");
    }

    public boolean isCheckboxSelected(int index) {
        return getCheckbox(index).isSelected();
    }

    public void selectCheckbox(int index) {
        WebElement checkbox = getCheckbox(index);
        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }

    public void unselectCheckbox(int index) {
        WebElement checkbox = getCheckbox(index);
        if (checkbox.isSelected()) {
            checkbox.click();
        }
    }

    public void toggleCheckbox(int index) {
        getCheckbox(index).click();
    }

    public int getCheckboxesCount() {
        return checkboxes.size();
    }

    public String getPageTitle() {
        return driver.findElement(pageTitleLocator).getText();
    }
}