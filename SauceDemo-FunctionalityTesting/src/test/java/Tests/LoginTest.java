package Tests;

import Base.BaseTest;
import Pages.InventoryPage;
import Pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

import java.time.Duration;

public class LoginTest extends BaseTest {

    // Definišemo DataProvider koji obezbeđuje podatke za testiranje prijave
    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
                {"standard_user", "secret_sauce", true},
                {"locked_out_user", "secret_sauce", false},
                {"problem_user", "secret_sauce", true},
                {"performance_glitch_user", "secret_sauce", true},
                {"error_user", "secret_sauce", true},
                {"visual_user", "secret_sauce", true}
        };
    }
    // Deklarišemo promenljive koje će sadržati ispravnu i neispravne podatke za prijavu
    String validPassword, invalidPassword, invalidUsername;

    @BeforeMethod
    public void pageSetUp() {
        // Pokrećemo novi Firefox browser
        driver = new FirefoxDriver();

        // Maksimizujemo prozor browsera
        driver.manage().window().maximize();

        // Postavljamo implicitno čekanje od 10 sekundi za pronalaženje elemenata na stranici
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Otvaramo SauceDemo stranicu za prijavu
        driver.navigate().to("https://www.saucedemo.com/");

        // Kreiramo objekte klasa LoginPage i InventoryPage kako bismo mogli da pristupimo njihovim elementima i metodama
        loginPage = new LoginPage();
        inventoryPage = new InventoryPage();

        // Dodeljujemo vrednosti promenljivama koje koristimo prilikom testiranja prijave
        validPassword = "secret_sauce";
        invalidPassword = "wrong_password";
        invalidUsername = "wrong_username";

    }

    @AfterMethod
    // Zatvaramo browser nakon završetka svakog testa
    public void tearDown() {
        driver.quit();
    }

    // Koristimo DataProvider kako bi se isti test izvršio sa različitim korisničkim nalozima
    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password, boolean expectedSuccess) {

        // Unosimo korisničko ime i lozinku za prijavu
        loginPage.inputValidUserName(username);
        loginPage.inputValidPassword(password);
        loginPage.clickLoginButton();

        // Proveravamo očekivani rezultat prijave
        if (expectedSuccess) {

            // Proveravamo da li je korisnik uspešno preusmeren na stranicu sa proizvodima
            Assert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/inventory.html");

            // Proveravamo da li je naslov stranice sa proizvodima prikazan
            Assert.assertTrue(inventoryPage.productHeading.isDisplayed());

            // Proveravamo da li je lista proizvoda prikazana
            Assert.assertTrue(inventoryPage.productListDisplay.isDisplayed());

            // Proveravamo da li je ikonica korpe za kupovinu prikazana
            Assert.assertTrue(inventoryPage.shoppingCartIcon.isDisplayed());

        } else {

            // Proveravamo da li je prikazana poruka o grešci prilikom prijave
            Assert.assertTrue(loginPage.errorMessage.isDisplayed());

            // Proveravamo da li tekst poruke odgovara očekivanoj poruci za zaključan korisnički nalog
            Assert.assertEquals(loginPage.getErrorMessage(),
                    "Epic sadface: Sorry, this user has been locked out.");

            // Proveravamo da li je korisnik ostao na početnoj stranici za prijavu
            Assert.assertEquals(driver.getCurrentUrl(),
                    "https://www.saucedemo.com/");
        }
    }

    @Test (priority = 7)
    public void logInWithInvalidPassword() {

        // Unosimo ispravno korisničko ime
        loginPage.inputValidUserName("standard_user");

        // Unosimo neispravnu lozinku
        loginPage.inputInvalidPassword(invalidPassword);

        // Klikćemo na dugme za prijavu
        loginPage.clickLoginButton();

        // Proveravamo da li su polja za unos korisničkog imena i lozinke prikazana
        Assert.assertTrue(loginPage.usernameFiled.isDisplayed());
        Assert.assertTrue(loginPage.passwordField.isDisplayed());

        // Proveravamo da li je dugme za prijavu prikazano
        Assert.assertTrue(loginPage.loginButton.isDisplayed());

        // Proveravamo da li je prikazan element koji sadrži poruku o grešci
        Assert.assertTrue(driver.findElement(By.tagName("h3")).isDisplayed());

        // Proveravamo da li je prikazana očekivana poruka o neispravnim podacima za prijavu
        Assert.assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username and password do not match any user in this service");

        // Proveravamo da li je korisnik ostao na početnoj stranici za prijavu
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
    }

    @Test(priority = 8)
    public void logInWithInvalidUsername() {

        // Unosimo neispravno korisničko ime
        loginPage.inputInvalidUsername(invalidUsername);

        // Unosimo ispravnu lozinku
        loginPage.inputValidPassword(validPassword);

        // Klikćemo na dugme za prijavu
        loginPage.clickLoginButton();

        // Proveravamo da li su polja za unos korisničkog imena i lozinke prikazana
        Assert.assertTrue(loginPage.usernameFiled.isDisplayed());
        Assert.assertTrue(loginPage.passwordField.isDisplayed());

        // Proveravamo da li je dugme za prijavu prikazano
        Assert.assertTrue(loginPage.loginButton.isDisplayed());

        // Proveravamo da li je prikazan element koji sadrži poruku o grešci
        Assert.assertTrue(loginPage.errorMessage.isDisplayed());

        // Proveravamo da li je prikazana očekivana poruka o neispravnim podacima za prijavu
        Assert.assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username and password do not match any user in this service");

        // Proveravamo da li je korisnik ostao na početnoj stranici za prijavu
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
    }

    @Test(priority = 9)
    public void logInWithEmptyUsernameField() {

        // Ostavljamo prazno polje za korisničko ime
        loginPage.emptyUsernameField();

        // Unosimo ispravnu lozinku
        loginPage.inputValidPassword(validPassword);

        // Klikćemo na dugme za prijavu
        loginPage.clickLoginButton();

        // Proveravamo da li su polja za unos korisničkog imena i lozinke prikazana
        Assert.assertTrue(loginPage.usernameFiled.isDisplayed());
        Assert.assertTrue(loginPage.passwordField.isDisplayed());

        // Proveravamo da li je dugme za prijavu prikazano
        Assert.assertTrue(loginPage.loginButton.isDisplayed());

        // Proveravamo da li je prikazan element koji sadrži poruku o grešci
        Assert.assertTrue(loginPage.errorMessage.isDisplayed());

        // Proveravamo da li je prikazana očekivana poruka za prazno polje korisničkog imena
        Assert.assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username is required");

        // Proveravamo da li je korisnik ostao na početnoj stranici za prijavu
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
    }

    @Test(priority = 10)
    public void logInWithEmptyPasswordField() {

        // Unosimo ispravno korisničko ime
        loginPage.inputValidUserName("standardUSer");

        // Ostavljamo prazno polje za lozinku
        loginPage.emptyPasswordField();

        // Klikćemo na dugme za prijavu
        loginPage.clickLoginButton();

        // Proveravamo da li su polja za unos korisničkog imena i lozinke prikazana
        Assert.assertTrue(loginPage.usernameFiled.isDisplayed());
        Assert.assertTrue(loginPage.passwordField.isDisplayed());

        // Proveravamo da li je dugme za prijavu prikazano
        Assert.assertTrue(loginPage.loginButton.isDisplayed());

        // Proveravamo da li je prikazan element koji sadrži poruku o grešci
        Assert.assertTrue(loginPage.errorMessage.isDisplayed());

        // Proveravamo da li je prikazana očekivana poruka za prazno polje lozinke
        Assert.assertEquals(loginPage.getErrorMessage(), "Epic sadface: Password is required");

        // Proveravamo da li je korisnik ostao na početnoj stranici za prijavu
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
    }

    @Test(priority = 11)
    public void verifyUserCanLogOut() {

        // Unosimo korisničko ime i lozinku za standard_user
        loginPage.inputValidUserName("standard_user");
        loginPage.inputValidPassword("secret_sauce");

        // Klikćemo na dugme za prijavu
        loginPage.clickLoginButton();

        // Proveravamo da li je korisnik uspešno prijavljen
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://www.saucedemo.com/inventory.html");

        // Klikćemo na meni u gornjem levom uglu stranice
        inventoryPage.menuButton.click();

        // Klikćemo na opciju za odjavljivanje
        inventoryPage.clickOnLogoutBUtton();

        // Proveravamo da li je korisnik preusmeren na Login stranicu
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://www.saucedemo.com/");

        // Proveravamo da li su polja za unos korisničkog imena i lozinke prikazana
        Assert.assertTrue(loginPage.usernameFiled.isDisplayed());
        Assert.assertTrue(loginPage.passwordField.isDisplayed());

        // Proveravamo da li je dugme za prijavu prikazano
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
    }
}
