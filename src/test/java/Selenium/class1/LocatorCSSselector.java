package Selenium.class1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorCSSselector {

    public static void main(String[] args) throws InterruptedException{
        WebDriver driver= new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.cssSelector("#user-name")).sendKeys("standard_user");
        driver.findElement(By.cssSelector("#password")).sendKeys("secret_sauce");
        driver.findElement(By.cssSelector("#login-button")).click();

     Thread.sleep(2000);

        driver.findElement(By.name("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.cssSelector("#add-to-cart-sauce-labs-bike-light")).click();

        Thread.sleep(3000);
        driver.findElement(By.cssSelector(".shopping_cart_link")).click();

        driver.findElement(By.cssSelector("#checkout")).click();

     Thread.sleep(3000);

        driver.quit();


    }

}
