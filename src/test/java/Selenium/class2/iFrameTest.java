package Selenium.class2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class iFrameTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.tutorialspoint.com/selenium/practice/frames.php");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        System.out.println("main page outside of iFrame: " + driver.findElement(By.cssSelector("a[href='/selenium/index.htm']")).getText());


        driver.switchTo().frame(0);
        System.out.println("Inside of iFrame one: " + driver.findElement(By.cssSelector("a[href='/selenium/index.htm']")).getText());
        driver.switchTo().defaultContent();
        System.out.println("Default iFrame: " + driver.findElement(By.cssSelector("a[href='/selenium/index.htm']")).getText());

        driver.switchTo().frame(1);
        System.out.println("Inside of iFrame two: " + driver.findElement(By.cssSelector("header[class='header selenium bg-white p-3 '] div h1")).getText());
        driver.switchTo().defaultContent();
        System.out.println("Default iFrame: " + driver.findElement(By.cssSelector("a[href='/selenium/index.htm']")).getText());


        driver.quit();

    }

}
