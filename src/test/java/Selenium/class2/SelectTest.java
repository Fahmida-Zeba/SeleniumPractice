package Selenium.class2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class SelectTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        Thread.sleep(3000);

        WebElement element = driver.findElement(By.id("state"));
        Select sl = new Select(element);
        sl.selectByIndex(1);
        Thread.sleep(3000);

        List<WebElement> opstn = sl.getOptions();
        System.out.println("total option: " + opstn.size());
        for (WebElement option: opstn) {
            System.out.println(option.getText() + "" + option.getAttribute("value"));

        }




        driver.quit();


    }

}
