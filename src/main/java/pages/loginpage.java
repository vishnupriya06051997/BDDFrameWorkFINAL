package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.driverFactory;
import utilities.utilityFetchProperty;

import java.io.IOException;

public class loginpage {
    static WebDriver driver;
    public static void setup() throws IOException {
        // driver=new ChromeDriver();
        driverFactory.initializeddriver();
        // driver.get("https://www.saucedemo.com/");
        driverFactory.getDriver().get(utilityFetchProperty.fetchPropertyValue("url"));
//        driver.manage().window().maximize();
        driverFactory.getDriver().manage().window().maximize();
    }
    public static void logintest(String Username,String Password  ) throws InterruptedException {

        driverFactory.getDriver().findElement(By.xpath("//input[@id='user-name']")).sendKeys(Username);
        driverFactory.getDriver().findElement(By.xpath("//input[@id='password']")).sendKeys(Password);
        driverFactory.getDriver().findElement(By.xpath("//input[@id='login-button']")).click();
        Thread.sleep(3000);
    }
    public static void productpage() {

        String actual =   driverFactory.getDriver().findElement(By.xpath("//span[text()='Products']")).getText();
        //String actual = driver.findElement(By.xpath("//span[text()='Products']")).getText();
        String expected = "Products";

        if (actual.equals(expected)) {

            System.out.println("login successful on the product v1 page");
        } else {
            System.out.println("Login failed or not on the product page");
        }

    }
}


