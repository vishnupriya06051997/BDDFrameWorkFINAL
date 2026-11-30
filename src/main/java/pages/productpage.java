package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utilities.driverFactory;

import java.time.Duration;

public class productpage {

    public static void products(){
        //driverFactory.getDriver().manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));

        driverFactory.getDriver().findElement(By.xpath("//div[text()='Sauce Labs Backpack']")).click();
        driverFactory.getDriver().findElement(By.xpath("//button[@id='add-to-cart']")).click();




    }
    public static void cart() throws InterruptedException {
        Thread.sleep(3000);
         driverFactory.getDriver().findElement(By.xpath("//div[@id='shopping_cart_container']")).click();
  Thread.sleep(3000);
  String actual=driverFactory.getDriver().findElement(By.xpath("//div[@id='shopping_cart_container']")).getText();
       Assert.assertEquals(actual, "1", "cart page navigation failed");

        System.out.println("cart page navigated successfully");


    }
//   public static void cart() {
//
//       driverFactory.getDriver().findElement(By.xpath("//a[@data-test='shopping-cart-link']")).click();
//
//       WebDriverWait wait = new WebDriverWait(driverFactory.getDriver(), Duration.ofSeconds(10));
//
//       WebElement cartTitle = wait.until(
//               ExpectedConditions.visibilityOfElementLocated(
//                       By.xpath("//span[@data-test='title']")
//               )
//       );
//
//       String actualTitle = cartTitle.getText();
//
//       Assert.assertEquals(actualTitle, "Your Cart",
//               "Cart page navigation failed");
  // }








}
