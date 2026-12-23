package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class CartPage extends BaseTest {

    public CartPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    public WebElement cartHeading;

    @FindBy(className = "cart_list")
    public WebElement cartList;

    @FindBy(id = "checkout")
    public WebElement checkoutButton;

    @FindBy(id = "continue-shopping")
    public WebElement continueShoppingButton;

    @FindBy(className = "inventory_item_name")
    public WebElement cartProductName;


    //---------------------------------

    public void clickCheckoutButton() {
        checkoutButton.click();
    }
}

