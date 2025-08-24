package com.fast.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FastAutomation {
    public static void main(String[] args) {
        ChromeOptions chromeOptions=new ChromeOptions();
        chromeOptions.addArguments("--start-maximized");
        WebDriver driver=new ChromeDriver(chromeOptions);

        driver.get("https://fast.com/");
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
        By speedValueLoCATOR= By.id("speed-value");
        By speedUnitLocator=By.id("speed-units");

        String className;

        while (true) {
            WebElement speedValueElement = wait.until(ExpectedConditions.visibilityOfElementLocated(speedValueLoCATOR));
            WebElement speedUnitElement = wait.until(ExpectedConditions.visibilityOfElementLocated(speedUnitLocator));
            System.out.println(speedValueElement.getText() + "   " + speedUnitElement.getText());
            className = speedValueElement.getAttribute("class");
            if (className != null && className.contains("succeeded"))
            {
                break;
            }

        }
        WebElement speedValueElement= wait.until(ExpectedConditions.visibilityOfElementLocated(speedValueLoCATOR));
        WebElement speedUnitElement= wait.until(ExpectedConditions.visibilityOfElementLocated(speedUnitLocator));
        System.out.println("-----------------final speed------------------");
        System.out.println(speedValueElement.getText()+"   "+ speedUnitElement.getText());
        }
}
