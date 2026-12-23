package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class InventoryPage extends BaseTest {

    public InventoryPage() {
        PageFactory.initElements(driver, this);
    }
    @FindBy(className = "title")
    public WebElement productHeading;

    @FindBy(className = "inventory_list")
    public WebElement productListDisplay;

    @FindBy(className = "shopping_cart_link")
    public WebElement shoppingCartIcon;

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    public WebElement addToCartBackpackButton;

    @FindBy(id = "add-to-cart-sauce-labs-bike-light")
    public WebElement addToCartBikeLightButton;

    @FindBy(id = "add-to-cart-sauce-labs-bolt-t-shirt")
    public WebElement addToCartBoltTShirtButton;

    @FindBy(id = "add-to-cart-sauce-labs-fleece-jacket")
    public WebElement addToCartFleeceJacketButton;

    @FindBy(className = "shopping_cart_badge")
    public WebElement shoppingCartBadge;

    @FindBy(id = "react-burger-menu-btn" )
    public WebElement menuButton;

    @FindBy(id = "reset_sidebar_link")
    public WebElement resetAppState;

    @FindBy(id = "remove-sauce-labs-bike-light")
    public WebElement removeBikeLightButton;

    @FindBy(id = "remove-sauce-labs-bolt-t-shirt")
    public WebElement removeBoltTShirtButton;

    @FindBy(className = "inventory_item")
    public List<WebElement> inventoryItems;

    @FindBy(className = "inventory_item_name")
    public List<WebElement> productNames;

    @FindBy(className = "inventory_item_desc")
    public List<WebElement> productDescriptions;

    @FindBy(className = "inventory_item_price")
    public List<WebElement> productPrices;

    @FindBy(css = ".inventory_item_img img")
    public List<WebElement> productImages;

    @FindBy(className = "btn_inventory")
    public List<WebElement> addToCartButtons;

    @FindBy(className = "product_sort_container")
    public WebElement productSortDropdown;

    @FindBy(id = "logout_sidebar_link")
    public WebElement logoutButton;

    //--------------------------------

    public void openShoppingCart() {
        shoppingCartIcon.click();
    }
    public void addBackpackToCart() {
        addToCartBackpackButton.click();
    }
    public void addBikeLightToCart() {
        addToCartBikeLightButton.click();
    }

    public void addBoltTShirtToCart() {
        addToCartBoltTShirtButton.click();
    }

    public void addFleeceJacketToCart() {
        addToCartFleeceJacketButton.click();
    }
    public void resetAppStateMenu() {
        menuButton.click();
        resetAppState.click();
        driver.navigate().refresh();
    }
    public void removeBikeLightFromCart() {
        removeBikeLightButton.click();
    }

    public void removeBoltTShirtFromCart() {
        removeBoltTShirtButton.click();
    }

    public void selectSortingOption(String option) {
        Select sortOptions = new Select(productSortDropdown);
        sortOptions.selectByVisibleText(option);
    }

    public void clickOnLogoutBUtton() {
        logoutButton.click();
    }
}
