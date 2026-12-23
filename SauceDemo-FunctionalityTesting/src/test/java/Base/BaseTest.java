package Base;

import Pages.CartPage;
import Pages.CheckoutPage;
import Pages.LoginPage;
import Pages.InventoryPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;

public class BaseTest {


    public static WebDriver driver;
    public LoginPage loginPage;
    public InventoryPage inventoryPage;
    public CartPage cartPage;
    public CheckoutPage checkoutPage;

    @BeforeClass
    public void setUp() {
        WebDriverManager.firefoxdriver().setup();
    }
}
