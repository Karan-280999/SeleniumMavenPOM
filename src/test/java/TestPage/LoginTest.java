package TestPage;

import Base.BaseTest;
import org.testng.annotations.Test;


public class LoginTest extends BaseTest {

    @Test
    public void LoginTest() throws InterruptedException {
        LoginPage loginpagedata = new LoginPage(driver);

        loginpagedata.enterusername("Enter your mail");
        loginpagedata.eneterpassword("Enter your passowrd");
        loginpagedata.login();
        loginpagedata.Searchitem("Motorola Edge 60 Fusion ");

        ProductPage productpagedata = new ProductPage(driver);
        productpagedata.switchtoNewTab();
        productpagedata.gotToCart();

        ProocedToBuy checkbuy =new  ProocedToBuy(driver);
        checkbuy.checkoutBUY();
        checkbuy.getDeleiveryIntruction();
        checkbuy.setDeliveryday();
        checkbuy.setInstrucyionadding("Deliver ih hand and ring bell , if not available give to Flat 103");
        checkbuy.setSaveinstruction();
        checkbuy.setPaymentcode("Karancode");
        checkbuy.setPaymentcodeApply();


    }

}
