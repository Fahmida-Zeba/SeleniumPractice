package Selenium.class2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class NavigateTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://parabank.parasoft.com/parabank/");
       Thread.sleep(3000);
       //driver.navigate().to("https://www.saucedemo.com/");
       //Thread.sleep(2000);
       //driver.navigate().back();
       //Thread.sleep(2000);
       //driver.navigate().forward();
       //Thread.sleep(2000);
       //driver.navigate().refresh();
       //Thread.sleep(2000);

        WebDriver.Navigation nav = driver.navigate();
        nav.to("https://www.saucedemo.com/");
        Thread.sleep(2000);
        System.out.println("Current URL" + driver.getCurrentUrl());
        nav.back();
        Thread.sleep(2000);
        System.out.println("Current URL" + driver.getCurrentUrl());

        nav.forward();
        Thread.sleep(2000);
        System.out.println("Current URL" + driver.getCurrentUrl());

        nav.refresh();
        Thread.sleep(2000);
        System.out.println("Current URL" + driver.getCurrentUrl());



        driver.quit();


    }

}

