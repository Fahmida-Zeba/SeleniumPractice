package Selenium.class2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class newTabTest {

    public static void main(String[] args) throws InterruptedException{

        WebDriver driver= new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.tutorialspoint.com/selenium/practice/browser-windows.php");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        Thread.sleep(2000);

        String originalWindow = driver.getWindowHandle();
        System.out.println("Main window Title: " + driver.getTitle());
        System.out.println("Main window Url: " + driver.getCurrentUrl());
        System.out.println("window button: " + driver.findElement(By.cssSelector("button[title='New Tab']")).getText());

        driver.switchTo().newWindow(WindowType.TAB);
        driver.navigate().to("https://www.tutorialspoint.com/selenium/practice/new-tab-sample.php");
        Thread.sleep(2000);
        System.out.println("New tab Title: " + driver.getTitle());
        System.out.println("Url Title: " + driver.getCurrentUrl());
        driver.close();
        driver.switchTo().window(originalWindow);

        Thread.sleep(2000);


        driver.quit();
    }
}
