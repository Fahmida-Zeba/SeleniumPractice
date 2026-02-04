package Selenium.class2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Tagname {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://parabank.parasoft.com/parabank/");
        List<WebElement> webElements = driver.findElements(By.tagName("a"));

        System.out.println("Total links " + webElements.size());

        for (WebElement element: webElements){
            System.out.println(element.getText() + "-" + element.getAttribute("href"));

        }

        driver.quit();


    }
}
