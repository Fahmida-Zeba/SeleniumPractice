package Selenium.class2;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class AlertTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.tutorialspoint.com/selenium/practice/alerts.php");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        Thread.sleep(3000);


        driver.findElement(By.cssSelector("button[onclick='showAlert()']")).click();
        Thread.sleep(3000);
        driver.switchTo().alert().accept();
        Thread.sleep(3000);

        driver.findElement(By.xpath("//button[@onclick='myDesk()']")).click();
        Thread.sleep(3000);
        driver.switchTo().alert().dismiss();
        Thread.sleep(6000);

        driver.findElement(By.cssSelector("button[onclick='myPromp()']")).click();
        Thread.sleep(3000);

        Alert alrt = driver.switchTo().alert();
        alrt.sendKeys("Selenium Alert Test");
        System.out.println("Alert test:" + alrt.getText());
        Thread.sleep(3000);
        alrt.accept();
        Thread.sleep(3000);

        driver.quit();

    }

}
