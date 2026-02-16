import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Iterator;
import java.util.Set;

public class Demo {

    public static void main(String[] args) {

        ChromeOptions options1 = new ChromeOptions();
        //Opening Chrome in Private Window
        // options1.addArguments("--incognito");
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
        WebDriver driver = new ChromeDriver(options1);
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/angularpractice/");


    }
}
