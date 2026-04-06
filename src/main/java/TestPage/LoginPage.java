package TestPage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;

    private By homeSigninoption = By.id("nav-link-accountList-nav-line-1");

    private By usernamebox = By.xpath("//input[@id='ap_email_login']");
    private By ContinueBtn =By.xpath("//input[@type='submit']");

    private By passwordbox =By.xpath("//input[@type='password']");
    private By Signinginalbtn = By.xpath("//input[@id='signInSubmit']");

    //Search item
    private By seachItembtn =By.xpath("//input[@id='twotabsearchtextbox']");
    private By ClickonSearch = By.xpath("//input[@id='nav-search-submit-button']");

    private By clickONproductbtn = By.xpath("(//span[contains(text(),'Edge 60 Fusion')])[2]");

        public  LoginPage (WebDriver driver) {
            this.driver = driver;
        }


    public void enterusername(String username){
        driver.findElement(homeSigninoption).click();

        driver.findElement(usernamebox).clear();

        driver.findElement(usernamebox).sendKeys(username);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public void eneterpassword(String password){
        driver.findElement(ContinueBtn).click();

        driver.findElement(passwordbox).clear();

        driver.findElement(passwordbox).sendKeys(password);
    }

    public void login(){
        driver.findElement(Signinginalbtn).click();
    }

    public void Searchitem(String product){
        driver.findElement(seachItembtn).sendKeys(product);
        driver.findElement(ClickonSearch).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        driver.findElement(clickONproductbtn).click();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));




    }


}
