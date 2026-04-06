package TestPage;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class ProocedToBuy {
    private WebDriver driver;

    public ProocedToBuy(WebDriver driver) {
        this.driver = driver;
    }

    private By CheckoutBUY = By.cssSelector("input[name='proceedToRetailCheckout']");
    private By DeleiveryIntruction = By.linkText("Add delivery instructions");
    private By Deliveryday = By.cssSelector("#a-page > div > div.a-row.ma-cdp-form > div.a-section.ma-property-type-form-block.ma-house-form-block");
    private By instrucyionadding = By.xpath("//textarea[@id='freeTextInstruction-HOUSE']");
    private By Saveinstruction = By.xpath("//input[@aria-labelledby='cdp-save-button-announce']");

    private By Paymentcode = By.xpath("//input[@placeholder='Enter Code']");
    private By PaymentcodeApply = By.xpath("//input[@name='ppw-claimCodeApplyPressed']");


    public void checkoutBUY() {
        driver.findElement(CheckoutBUY).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

    }

    public void getDeleiveryIntruction() {
        driver.findElement(DeleiveryIntruction).click();
    }
    public void setDeliveryday() throws InterruptedException {
        driver.findElement(Deliveryday).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        Thread.sleep(5000);
    }
public void setInstrucyionadding(String Intructions){
        driver.findElement(By.xpath("(//a[@class='a-expander-header a-declarative a-expander-section-header a-link-section-expander a-size-medium'])[2]")).click();
        driver.findElement(instrucyionadding).sendKeys(Intructions);


}

public void setSaveinstruction(){
        driver.findElement(Saveinstruction).click();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

}

    public void setPaymentcode(String PaymentCodeCoupn){
        driver.findElement(By.xpath("//input[@placeholder='Enter Code']")).click();

        driver.findElement(Paymentcode).sendKeys(PaymentCodeCoupn);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

    }

    public void setPaymentcodeApply(){
        driver.findElement(PaymentcodeApply).click();
    };

}

