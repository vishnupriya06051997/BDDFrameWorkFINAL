package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utilities.driverFactory;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class cartpage {

    public static void removeproduct() {

        WebDriverWait wait = new WebDriverWait(driverFactory.getDriver(), Duration.ofSeconds(10));

        driverFactory.getDriver().findElement(By.xpath("//button[@data-test='remove-sauce-labs-backpack']")).click();
//        String actual = driverFactory.getDriver().findElement(By.xpath("//button[@id='remove-sauce-labs-backpack']")).getText();
//        Assert.assertEquals(actual, "Remove", "product removed successfully");
//        System.out.println("remove successfully");


        boolean actual = driverFactory.getDriver().findElements(By.xpath("//button[@data-test='remove-sauce-labs-backpack']")).isEmpty();

        Assert.assertTrue(actual, "Product removed successfully");

        System.out.println("Remove successfully");


    }

public static void continueshopping()
    {
        driverFactory.getDriver().findElement(By.xpath("//button[@id='continue-shopping']")).click();
        String actual =driverFactory.getDriver().findElement(By.xpath("//span[text()='Products']")).getText();

        String expected = "Products";

        if (actual.equals(expected)) {

            System.out.println("successfully navigated to product page!!!");
        } else {
            System.out.println("not navigating to product page!!!");
        }
    }


    public static void checkout(String firstname,String lastname,String postalcode) throws InterruptedException {
        driverFactory.getDriver().findElement(By.xpath("//button[@id='checkout']")).click();
        Thread.sleep(3000);
        driverFactory.getDriver().findElement(By.xpath("//input[@id='first-name']")).sendKeys(firstname);
        driverFactory.getDriver().findElement(By.xpath("//input[@id='last-name']")).sendKeys(lastname);
        driverFactory.getDriver().findElement(By.xpath("//input[@id='postal-code']")).sendKeys(postalcode);
      //  driverFactory.getDriver().findElement(By.xpath("//button[@id='checkout']")).click();
        Thread.sleep(3000);
        driverFactory.getDriver().findElement(By.xpath("//input[@id='continue']")).click();
        Thread.sleep(3000);
        driverFactory.getDriver().findElement(By.xpath("//button[@id='finish']")).click();
        Thread.sleep(3000);
        driverFactory.getDriver().findElement(By.xpath("//button[@id='generate-pdf-order']")).click();

        Thread.sleep(3000);




//        // download file
//        String downloadFolder = "C:\\downloads";   // create this folder first
//
//        // Tell Chrome where to save files
//        Map<String, Object> pref = new HashMap<>(); //map is used to store key-value pairs,
//        // here used to store the preferences for Chrome browser
//        pref.put("download.default_directory", downloadFolder);
//        ChromeOptions options = new ChromeOptions(); //chromeOptions is used to customize the Chrome browser settings.
//        // here used to set the download directory for Chrome browser
//        options.setExperimentalOption("pref", pref); //setExperimentalOption is used to set the preferences for Chrome browser
//
//        WebDriver driver1 = new ChromeDriver(options);
//        driver1.get("https://the-internet.herokuapp.com/download");
//
//        WebElement link = driver1.findElement(By.cssSelector(".example a"));// find the first link in the download page us`ing CSS selector
//        String fileName = link.getText();   // note the name before clicking
//        link.click();
//
//        Thread.sleep(5000);   // wait for the download (simple way for learning)
//
//        File file = new File(downloadFolder + "\\" + fileName); // create a File object representing the downloaded file
//        System.out.println(file.exists() ? "Download PASSED" : "Download FAILED");

    }


    }














