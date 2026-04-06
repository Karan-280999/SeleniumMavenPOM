package TestPage;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.Set;

public class ProductPage {
    private WebDriver driver;

    public ProductPage(WebDriver driver){
        this.driver=driver;

    }
public void switchtoNewTab() {

// 1. Store the ID of the current (Main) window
    String mainWindow = driver.getWindowHandle();

// 3. Get all open window handles (IDs)
    Set<String> allWindows = driver.getWindowHandles();

// 4. Loop through them to find the new window
    for (String window : allWindows) {
        if (!window.equals(mainWindow)) {
            // Switch to the new product page
            driver.switchTo().window(window);
            System.out.println("Switched to Product Page: " + driver.getTitle());
            break;
        }
    }
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    String entryphone =driver.findElement(By.xpath("//span[@id='productTitle']")).getText();
    String phonename="Motorola Edge 60 Fusion";

    if (entryphone.contains(phonename)){

        WebElement addToCart = driver.findElement(By.xpath("//span[@id='submit.add-to-cart']"));

        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);",addToCart);

        addToCart.click();
        System.out.println("Product added ToCart");


    }
    else {
            System.out.println("Product name not match with actual product");
        };

    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

}
    private By GoTocart = By.xpath("//span[contains(@class,'a-button a-button-primary attach-button-large attach-primary-cart-button')]//input[@type='submit']");

    public void gotToCart (){
        driver.findElement(GoTocart).click();

    }
    // 5. (Optional) Close the product page and go back to search results
    // driver.close();
    //driver.switchTo().window(mainWindow);
}
