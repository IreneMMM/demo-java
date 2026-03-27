package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Demo {
    public static void main(String[] args) {
        // создать открыть браузер chrome
        WebDriver driver = new ChromeDriver();

        // перейти на сайт
        driver.get("https://www.onliner.by");
        WebElement element = driver.findElement(By.id("submit-button"));
        element.click();


    }
}
