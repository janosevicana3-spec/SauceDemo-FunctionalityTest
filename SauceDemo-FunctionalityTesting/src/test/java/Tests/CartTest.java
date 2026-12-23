
package Tests;

import Base.BaseTest;
import Pages.CheckoutPage;
import Pages.LoginPage;
import Pages.InventoryPage;
import Pages.CartPage;
import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;


public class CartTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {

        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://www.saucedemo.com/");

        loginPage = new LoginPage();
        inventoryPage = new InventoryPage();
        cartPage = new CartPage();
        checkoutPage = new CheckoutPage();

    }

    // Testiramo da li se stranica korpe za kupovinu pravilno prikazuje
    @Test (priority = 1)
    public void verifyShoppingCartPage() {

        // Unosimo korisničko ime i lozinku standard_user naloga
        loginPage.inputValidUserName("standard_user");
        loginPage.inputValidPassword("secret_sauce");

        // Klikom na dugme za prijavu pristupamo aplikaciji
        loginPage.clickLoginButton();

        // Otvaramo stranicu korpe za kupovinu
        inventoryPage.openShoppingCart();

        // Proveravamo da li je naslov korpe prikazan
        Assert.assertTrue(cartPage.cartHeading.isDisplayed());

        // Proveravamo da li naslov korpe sadrži očekivani tekst
        Assert.assertEquals(cartPage.cartHeading.getText(), "Your Cart");

        // Proveravamo da li je lista proizvoda u korpi prikazana
        Assert.assertTrue(cartPage.cartList.isDisplayed());

        // Proveravamo da li je dugme za nastavak kupovine prikazano
        Assert.assertTrue(cartPage.checkoutButton.isDisplayed());

        // Proveravamo da li je dugme za povratak na listu proizvoda prikazano
        Assert.assertTrue(cartPage.continueShoppingButton.isDisplayed());
    }

    // Testiramo da li se izabrani proizvod uspešno dodaje u korpu
    @Test (priority = 2)
    public void verifyProductAddedToCart() {

        // Prijavljujemo se na standard_user nalog
        loginPage.inputValidUserName("standard_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Dodajemo proizvod Sauce Labs Bike Light u korpu
        inventoryPage.addBikeLightToCart();

        // Otvaramo korpu za kupovinu
        inventoryPage.openShoppingCart();

        // Proveravamo da li je naziv proizvoda prikazan u korpi
        Assert.assertTrue(cartPage.cartProductName.isDisplayed());

        // Proveravamo da li naziv proizvoda odgovara očekivanom nazivu
        Assert.assertEquals(cartPage.cartProductName.getText(), "Sauce Labs Bike Light");
    }

    // Testiramo da li je moguće dodati više različitih proizvoda u korpu
    @Test (priority = 3)
    public void verifyMultipleProductsAddedToCart() {

        // Prijavljujemo se na standard_user nalog
        loginPage.inputValidUserName("standard_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Resetujemo stanje aplikacije kako bismo započeli test sa praznom korpom
        inventoryPage.resetAppStateMenu();

        // Dodajemo četiri različita proizvoda u korpu
        inventoryPage.addBackpackToCart();
        inventoryPage.addBikeLightToCart();
        inventoryPage.addBoltTShirtToCart();
        inventoryPage.addFleeceJacketToCart();

        // Proveravamo da li je oznaka sa brojem proizvoda u korpi prikazana
        Assert.assertTrue(inventoryPage.shoppingCartBadge.isDisplayed());

        // Proveravamo da li oznaka prikazuje očekivani broj proizvoda, odnosno 4
        Assert.assertEquals(inventoryPage.shoppingCartBadge.getText(), "4");
    }

    // Testiramo da li se stranica za unos podataka prilikom kupovine pravilno prikazuje
    @Test(priority = 4)
    public void verifyCheckoutInformationPage() {

        // Prijavljujemo se na standard_user nalog
        loginPage.inputValidUserName("standard_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Dodajemo proizvod u korpu
        inventoryPage.addBikeLightToCart();

        // Otvaramo korpu za kupovinu
        inventoryPage.openShoppingCart();

        // Klikom na dugme Checkout prelazimo na stranicu za unos podataka
        cartPage.clickCheckoutButton();

        // Proveravamo da li je naslov stranice prikazan
        Assert.assertTrue(checkoutPage.checkoutHeading.isDisplayed());

        // Proveravamo da li naslov sadrži očekivani tekst
        Assert.assertEquals(checkoutPage.checkoutHeading.getText(), "Checkout: Your Information");

        // Proveravamo da li je polje za unos imena prikazano
        Assert.assertTrue(checkoutPage.firstNameField.isDisplayed());

        // Proveravamo da li je polje za unos prezimena prikazano
        Assert.assertTrue(checkoutPage.lastNameField.isDisplayed());

        // Proveravamo da li je polje za unos poštanskog broja prikazano
        Assert.assertTrue(checkoutPage.postalCodeField.isDisplayed());

        // Proveravamo da li je dugme Continue prikazano
        Assert.assertTrue(checkoutPage.continueButton.isDisplayed());

        // Unosimo ime, prezime i poštanski broj
        checkoutPage.inputFirstName("Mandy");
        checkoutPage.inputLastName("McAllister");
        checkoutPage.inputPostalCode("356");

        // Klikom na dugme Continue nastavljamo proces kupovine
        checkoutPage.clickContinueButton();
    }

    // Testiramo da li se stranica sa pregledom porudžbine pravilno prikazuje
    @Test(priority = 5)
    public void verifyCheckoutOverviewPage() {

        // Prijavljujemo se na standard_user nalog
        loginPage.inputValidUserName("standard_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Dodajemo proizvod u korpu i otvaramo je
        inventoryPage.addBikeLightToCart();
        inventoryPage.openShoppingCart();

        // Prelazimo na stranicu za unos podataka
        cartPage.clickCheckoutButton();

        // Unosimo podatke potrebne za završetak kupovine
        checkoutPage.inputFirstName("Mandy");
        checkoutPage.inputLastName("McAllister");
        checkoutPage.inputPostalCode("356");

        // Klikom na dugme Continue prelazimo na pregled porudžbine
        checkoutPage.clickContinueButton();

        // Proveravamo da li naslov stranice odgovara očekivanom tekstu
        Assert.assertEquals(checkoutPage.checkoutHeading.getText(), "Checkout: Overview");

        // Proveravamo da li su informacije o načinu plaćanja prikazane
        Assert.assertTrue(checkoutPage.paymentInformation.isDisplayed());

        // Proveravamo da li je prikazana ukupna cena porudžbine
        Assert.assertTrue(checkoutPage.totalPrice.isDisplayed());

        // Proveravamo da li je dugme Finish prikazano
        Assert.assertTrue(checkoutPage.finishButton.isDisplayed());
    }

    // Testiramo da li je moguće uspešno završiti proces kupovine
    @Test(priority = 6)
    public void verifyOrderCompletion() {

        // Prijavljujemo se na standard_user nalog
        loginPage.inputValidUserName("standard_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Dodajemo proizvod u korpu i otvaramo je
        inventoryPage.addBikeLightToCart();
        inventoryPage.openShoppingCart();

        // Prelazimo na stranicu za unos podataka
        cartPage.clickCheckoutButton();

        // Unosimo podatke potrebne za završetak kupovine
        checkoutPage.inputFirstName("Mandy");
        checkoutPage.inputLastName("McAllister");
        checkoutPage.inputPostalCode("356");

        // Nastavljamo na stranicu sa pregledom porudžbine
        checkoutPage.clickContinueButton();

        // Klikom na dugme Finish završavamo proces kupovine
        checkoutPage.finishButton.click();

        // Proveravamo da li je prikazan kontejner koji označava završetak kupovine
        Assert.assertTrue(checkoutPage.checkoutCompleteContainer.isDisplayed());

        // Proveravamo da li je prikazana poruka o uspešno završenoj kupovini
        Assert.assertTrue(checkoutPage.orderConfirmationMessage.isDisplayed());

        // Proveravamo da li poruka sadrži očekivani tekst
        Assert.assertEquals(checkoutPage.orderConfirmationMessage.getText(), "Thank you for your order!");
    }

    // Testiramo da li se izabrani proizvod prikazuje na stranici sa pregledom porudžbine
    @Test(priority = 7)
    public void verifyProductOnCheckoutOverview() {

        // Prijavljujemo se na standard_user nalog
        loginPage.inputValidUserName("standard_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Dodajemo proizvod u korpu i otvaramo je
        inventoryPage.addBikeLightToCart();
        inventoryPage.openShoppingCart();

        // Prelazimo na stranicu za unos podataka
        cartPage.clickCheckoutButton();

        // Unosimo podatke za kupovinu
        checkoutPage.inputFirstName("Mandy");
        checkoutPage.inputLastName("McAllister");
        checkoutPage.inputPostalCode("356");

        // Nastavljamo na stranicu sa pregledom porudžbine
        checkoutPage.clickContinueButton();

        // Proveravamo da li je naziv proizvoda prikazan na stranici
        Assert.assertTrue(checkoutPage.overviewProductName.isDisplayed());

        // Proveravamo da li naziv proizvoda odgovara očekivanom nazivu
        Assert.assertEquals(checkoutPage.overviewProductName.getText(), "Sauce Labs Bike Light");
    }

    // Testiramo da li korisnik može da odustane od procesa kupovine
    @Test(priority = 8)
    public void verifyCancelCheckout() {

        // Prijavljujemo se na standard_user nalog
        loginPage.inputValidUserName("standard_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Dodajemo proizvod u korpu i otvaramo je
        inventoryPage.addBikeLightToCart();
        inventoryPage.openShoppingCart();

        // Prelazimo na stranicu za unos podataka
        cartPage.clickCheckoutButton();

        // Unosimo podatke za kupovinu
        checkoutPage.inputFirstName("Mandy");
        checkoutPage.inputLastName("McAllister");
        checkoutPage.inputPostalCode("356");

        // Nastavljamo na stranicu sa pregledom porudžbine
        checkoutPage.clickContinueButton();

        // Klikom na dugme Cancel odustajemo od procesa kupovine
        checkoutPage.cancelButton.click();

        // Proveravamo da li smo vraćeni na stranicu sa proizvodima
        Assert.assertEquals(inventoryPage.productHeading.getText(), "Products");

        // Proveravamo da li je lista proizvoda ponovo prikazana
        Assert.assertTrue(inventoryPage.productListDisplay.isDisplayed());
    }

    // Testiramo da li dugme Back Home vraća korisnika na stranicu sa proizvodima nakon završene kupovine
    @Test(priority = 9)
    public void verifyBackHomeButton() {

        // Prijavljujemo se na standard_user nalog
        loginPage.inputValidUserName("standard_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Dodajemo proizvod u korpu i otvaramo je
        inventoryPage.addBikeLightToCart();
        inventoryPage.openShoppingCart();

        // Prelazimo na stranicu za unos podataka
        cartPage.clickCheckoutButton();

        // Unosimo podatke za kupovinu
        checkoutPage.inputFirstName("Mandy");
        checkoutPage.inputLastName("McAllister");
        checkoutPage.inputPostalCode("356");

        // Nastavljamo na stranicu sa pregledom porudžbine
        checkoutPage.clickContinueButton();

        // Klikom na dugme Finish završavamo kupovinu
        checkoutPage.finishButton.click();

        // Proveravamo da li je dugme Back Home prikazano
        Assert.assertTrue(checkoutPage.backHomeButton.isDisplayed());

        // Klikom na dugme Back Home vraćamo se na stranicu sa proizvodima
        checkoutPage.backHomeButton.click();

        // Proveravamo da li naslov stranice odgovara očekivanom tekstu
        Assert.assertEquals(inventoryPage.productHeading.getText(), "Products");

        // Proveravamo da li je lista proizvoda prikazana
        Assert.assertTrue(inventoryPage.productListDisplay.isDisplayed());
    }

    // Testiramo da li je moguće ukloniti proizvode iz korpe
    @Test(priority = 10)
    public void verifyRemoveProductsFromCart() {

        // Prijavljujemo se na standard_user nalog
        loginPage.inputValidUserName("standard_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Dodajemo dva proizvoda u korpu
        inventoryPage.addBikeLightToCart();
        inventoryPage.addBoltTShirtToCart();

        // Proveravamo da li je oznaka sa brojem proizvoda prikazana
        Assert.assertTrue(inventoryPage.shoppingCartBadge.isDisplayed());

        // Proveravamo da li oznaka prikazuje broj 2
        Assert.assertEquals(inventoryPage.shoppingCartBadge.getText(), "2");

        // Uklanjamo proizvod Sauce Labs Bike Light iz korpe
        inventoryPage.removeBikeLightFromCart();

        // Proveravamo da li je oznaka i dalje prikazana
        Assert.assertTrue(inventoryPage.shoppingCartBadge.isDisplayed());

        // Proveravamo da li oznaka sada prikazuje broj 1
        Assert.assertEquals(inventoryPage.shoppingCartBadge.getText(), "1");

        // Uklanjamo proizvod Sauce Labs Bolt T-Shirt iz korpe
        inventoryPage.removeBoltTShirtFromCart();

        // Proveravamo da li oznaka sa brojem proizvoda više nije prikazana,
        // odnosno da li je korpa nakon uklanjanja svih proizvoda prazna
        Assert.assertFalse(driver.findElements(By.className("shopping_cart_badge")).size() > 0);
    }

    // Testiramo da li problem_user može da doda više proizvoda u korpu
    @Test(priority = 11)
    public void verifyMultipleProductsCanBeAddedToCartAsProblemUser() {

        // Prijavljujemo se na problem_user nalog
        loginPage.inputValidUserName("problem_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Pretpostavljamo da su svi proizvodi uspešno dodati u korpu
        // Ukoliko neki proizvod ne bude dodat, promenićemo vrednost promenljive u false
        boolean allProductsAdded = true;

        // Pokrećemo for petlju koja prolazi kroz prvih pet elemenata liste dugmadi
        for (int i = 0; i < 5; i++) {

            // Klikćemo na dugme za dodavanje proizvoda u korpu na trenutnoj poziciji
            inventoryPage.addToCartButtons.get(i).click();

            // Proveravamo da li se tekst dugmeta promenio u Remove,
            // što označava da je proizvod dodat u korpu
            if (!inventoryPage.addToCartButtons.get(i).getText().equals("Remove")) {

                // Ako tekst dugmeta nije Remove, smatramo da proizvod nije uspešno dodat
                allProductsAdded = false;

                // Ispisujemo naziv proizvoda koji nije uspešno dodat u korpu
                System.out.println("Product was not added to cart: " + inventoryPage.productNames.get(i).getText());
            }
        }

        // Proveravamo da li oznaka korpe prikazuje očekivani broj od pet proizvoda
        boolean correctCartBadge =
                inventoryPage.shoppingCartBadge.getText().equals("5");

        // Proveravamo da li su svi proizvodi dodati i da li oznaka korpe prikazuje broj 5
        // Test prolazi samo ako su oba uslova ispunjena
        Assert.assertTrue(allProductsAdded && correctCartBadge,
                "Not all selected products were successfully added to the cart.");

        // Test failed because problem_user could not add all five selected products to the shopping cart.
        // Sauce Labs Bolt T-Shirt and Sauce Labs Fleece Jacket were not added,
        // and the cart badge did not display the expected number of products (5).
    }

    // Testiramo da li problem_user može da nastavi proces kupovine nakon dodavanja proizvoda u korpu
    @Test(priority = 12)
    public void verifyUserCanCheckoutAfterAddingItemAsProblemUser() {

        // Prijavljujemo se na problem_user nalog
        loginPage.inputValidUserName("problem_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Dodajemo proizvod Sauce Labs Bike Light u korpu
        inventoryPage.addBikeLightToCart();

        // Otvaramo korpu za kupovinu
        inventoryPage.openShoppingCart();

        // Klikom na dugme Checkout prelazimo na stranicu za unos podataka
        cartPage.clickCheckoutButton();

        // Unosimo ime, prezime i poštanski broj
        checkoutPage.inputFirstName("Mandy");
        checkoutPage.inputLastName("McAllister");
        checkoutPage.inputPostalCode("356");

        // Proveravamo da li je u polju za ime sačuvana uneta vrednost Mandy
        Assert.assertEquals(checkoutPage.firstNameField.getAttribute("value"), "Mandy");

        // Proveravamo da li je u polju za prezime sačuvana uneta vrednost McAllister
        Assert.assertEquals(checkoutPage.lastNameField.getAttribute("value"), "McAllister");

        // Proveravamo da li je u polju za poštanski broj sačuvana uneta vrednost 356
        Assert.assertEquals(checkoutPage.postalCodeField.getAttribute("value"), "356");

        // Klikom na dugme Continue pokušavamo da nastavimo proces kupovine
        checkoutPage.clickContinueButton();

        // Proveravamo da li smo uspešno prešli na stranicu sa pregledom porudžbine
        Assert.assertEquals(checkoutPage.checkoutHeading.getText(), "Checkout: Overview");

        // Test failed because the Last name field does not accept the entered value correctly.
        // Entering the last name also affects the First name field, changing its value from "Mandy" to "r".
        // As a result, the checkout process cannot continue.
    }

        @Test(priority = 13)
    public void verifyMultipleProductsCanBeRemovedFromCartAsProblemUser() {

        loginPage.inputValidUserName("problem_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Dodajemo prvih pet proizvoda u korpu
        for (int i = 0; i < 5; i++) {
            inventoryPage.addToCartButtons.get(i).click();
        }

        boolean allProductsRemoved = true;

        // Pokušavamo da uklonimo proizvode koji su dodati u korpu
        for (int i = 0; i < 5; i++) {

            if (inventoryPage.addToCartButtons.get(i).getText().equals("Remove")) {
                inventoryPage.addToCartButtons.get(i).click();

                if (!inventoryPage.addToCartButtons.get(i).getText().equals("Add to cart")) {
                    allProductsRemoved = false;
                    System.out.println("Product could not be removed: " + inventoryPage.productNames.get(i).getText());
                }

            } else {
                allProductsRemoved = false;
                System.out.println("Product was not added to cart: " + inventoryPage.productNames.get(i).getText());
            }
        }

        Assert.assertTrue(allProductsRemoved, "One or more products could not be removed from the cart.");
        Assert.assertEquals(driver.findElements(By.className("shopping_cart_badge")).size(), 0);

        // Test failed because problem_user cannot remove any of the selected products from the shopping cart.
        // The Remove buttons do not function for the products that were successfully added,
        // while Sauce Labs Bolt T-Shirt and Sauce Labs Fleece Jacket could not be added to the cart in the first place.
    }

    @Test(priority = 14)
    public void verifyMultipleProductsCanBeAddedToCartAsPerformanceGlitchUser() {

        // Prijavljujemo se pomoću performance_glitch_user naloga
        loginPage.inputValidUserName("performance_glitch_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Prolazimo kroz prvih pet proizvoda i dodajemo ih u korpu
        for (int i = 0; i < 5; i++) {

            // Klikćemo na Add to Cart dugme za trenutni proizvod
            inventoryPage.addToCartButtons.get(i).click();
        }

        // Proveravamo da li je bedž korpe prikazan
        Assert.assertTrue(inventoryPage.shoppingCartBadge.isDisplayed());

        // Proveravamo da li bedž prikazuje broj 5
        Assert.assertEquals(inventoryPage.shoppingCartBadge.getText(), "5");
    }

    @Test(priority = 15)
    public void verifyMultipleProductsCanBeRemovedFromCartAsPerformanceGlitchUser() {

        // Prijavljujemo se pomoću performance_glitch_user naloga
        loginPage.inputValidUserName("performance_glitch_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Dodajemo prvih pet proizvoda u korpu
        for (int i = 0; i < 5; i++) {
            inventoryPage.addToCartButtons.get(i).click();
        }

        // Proveravamo da li je svih pet proizvoda dodato u korpu
        Assert.assertEquals(inventoryPage.shoppingCartBadge.getText(), "5");

        // Prolazimo kroz prvih pet proizvoda i uklanjamo ih iz korpe
        for (int i = 0; i < 5; i++) {

            // Klikćemo na Remove dugme za trenutni proizvod
            inventoryPage.addToCartButtons.get(i).click();

            // Proveravamo da li se dugme promenilo nazad u Add to cart
            Assert.assertEquals(inventoryPage.addToCartButtons.get(i).getText(), "Add to cart");

            // Proveravamo da li se broj proizvoda u korpi smanjio
            if (i < 4) {
                Assert.assertEquals(inventoryPage.shoppingCartBadge.getText(), String.valueOf(4 - i));
            }
        }

        // Nakon uklanjanja svih proizvoda proveravamo da li je bedž nestao
        Assert.assertEquals(driver.findElements(By.className("shopping_cart_badge")).size(), 0);
    }


    @Test(priority = 16)
    public void verifyUserCanCheckoutAfterAddingItemAsErrorUser() {

        // Beležimo da li je tokom testa pronađena neka greška
        boolean testFailed = false;

        // Prijavljujemo se pomoću error_user naloga
        loginPage.inputValidUserName("error_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Dodajemo Sauce Labs Bike Light u korpu
        inventoryPage.addBikeLightToCart();

        // Otvaramo korpu i započinjemo proces kupovine
        inventoryPage.openShoppingCart();
        cartPage.clickCheckoutButton();

        // Unosimo podatke za kupovinu
        checkoutPage.inputFirstName("Mandy");
        checkoutPage.inputLastName("McAllister");
        checkoutPage.inputPostalCode("356");

        // Proveravamo da li je ime pravilno uneto
        Assert.assertEquals(checkoutPage.firstNameField.getAttribute("value"), "Mandy");

        // Proveravamo da li je prezime pravilno uneto
        if (!"McAllister".equals(checkoutPage.lastNameField.getAttribute("value"))) {
            System.out.println("Last name field does not accept the entered value correctly.");
            testFailed = true;
        }

        // Proveravamo da li je poštanski broj pravilno unet
        Assert.assertEquals(checkoutPage.postalCodeField.getAttribute("value"), "356");

        // Nastavljamo na Checkout Overview stranicu
        checkoutPage.clickContinueButton();

        // Proveravamo da li je otvorena Checkout Overview stranica
        Assert.assertEquals(checkoutPage.checkoutHeading.getText(), "Checkout: Overview");

        // Proveravamo da li su prikazane informacije o proizvodu i plaćanju
        Assert.assertTrue(checkoutPage.overviewProductName.isDisplayed());
        Assert.assertTrue(checkoutPage.paymentInformation.isDisplayed());
        Assert.assertTrue(checkoutPage.totalPrice.isDisplayed());

        // Klikćemo na Finish dugme kako bismo završili kupovinu
        checkoutPage.finishButton.click();

        // Proveravamo da li se pojavila stranica za potvrdu kupovine
        if (driver.findElements(By.className("checkout_complete_container")).size() == 0) {

            // Ispisujemo poruku ako stranica za potvrdu kupovine nije otvorena
            System.out.println("Checkout could not be completed because the Finish button is not functioning.");
            testFailed = true;

        } else {

            // Proveravamo da li je prikazana očekivana poruka o uspešnoj kupovini
            Assert.assertEquals(checkoutPage.orderConfirmationMessage.getText(), "Thank you for your order!");

        }

            // Proveravamo da li je tokom testa pronađena neka greška
            Assert.assertFalse(testFailed, "Test failed due to detected checkout issues.");

        // The test failed due to two issues with the `error_user` account.
        // The Last Name field did not accept the entered value correctly,
        // and clicking the Finish button did not complete the checkout process.
        // The Checkout Overview page was displayed correctly, but the order confirmation page did not appear.
        //Related bug: BUG-PROD-006
    }


    @Test(priority = 17)
    public void verifyMultipleProductsCanBeRemovedFromCartAsErrorUser() {

        // Prijavljujemo se pomoću error_user naloga
        loginPage.inputValidUserName("error_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        boolean allProductsRemoved = true;

        // Pokušavamo da dodamo prvih pet proizvoda u korpu
        for (int i = 0; i < 5; i++) {
            inventoryPage.addToCartButtons.get(i).click();
        }

        // Prolazimo kroz prvih pet proizvoda i proveravamo da li su dodati u korpu
        for (int i = 0; i < 5; i++) {

            // Proveravamo da li je dugme promenjeno u Remove
            if (inventoryPage.addToCartButtons.get(i).getText().equals("Remove")) {

                // Klikćemo na Remove dugme za trenutni proizvod
                inventoryPage.addToCartButtons.get(i).click();

                // Proveravamo da li je dugme promenjeno nazad u Add to cart
                if (!inventoryPage.addToCartButtons.get(i).getText().equals("Add to cart")) {

                    allProductsRemoved = false;

                    System.out.println("Product could not be removed: " + inventoryPage.productNames.get(i).getText());
                }

            } else {

                allProductsRemoved = false;

                System.out.println("Product was not added to cart: " + inventoryPage.productNames.get(i).getText());
            }
        }

        // Proveravamo da li je bedž korpe uklonjen
        boolean cartBadgeRemoved = driver.findElements(By.className("shopping_cart_badge")).size() == 0;

        // Proveravamo da li su svi proizvodi uklonjeni iz korpe
        Assert.assertTrue(allProductsRemoved && cartBadgeRemoved, "One or more products could not be removed from the cart.");

        // Test failed because error_user could not remove any of the products successfully added to the cart.
        // Sauce Labs Bolt T-Shirt and Sauce Labs Fleece Jacket could not be added to the cart in the first place.
    }

    @Test(priority = 18)
    public void verifyCompleteCheckoutProcessAsVisualUser() {

        // Unosimo korisničko ime i lozinku za visual_user
        loginPage.inputValidUserName("visual_user");
        loginPage.inputValidPassword("secret_sauce");

        // Klikćemo na dugme za prijavu
        loginPage.clickLoginButton();

        // Dodajemo Sauce Labs Bike Light u korpu
        inventoryPage.addBikeLightToCart();

        // Otvaramo korpu
        inventoryPage.openShoppingCart();

        // Klikćemo na Checkout dugme
        cartPage.clickCheckoutButton();

        // Proveravamo da li je otvorena Checkout: Your Information stranica
        Assert.assertTrue(checkoutPage.checkoutHeading.isDisplayed());
        Assert.assertEquals(checkoutPage.checkoutHeading.getText(), "Checkout: Your Information");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-one.html");

        // Unosimo ime, prezime i poštanski broj
        checkoutPage.inputFirstName("Mandy");
        checkoutPage.inputLastName("McAllister");
        checkoutPage.inputPostalCode("356");

        // Klikćemo na Continue dugme
        checkoutPage.clickContinueButton();

        // Proveravamo da li je otvorena Checkout: Overview stranica
        Assert.assertEquals(checkoutPage.checkoutHeading.getText(), "Checkout: Overview");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-two.html");

        // Proveravamo da li su prikazani podaci o proizvodu
        Assert.assertTrue(checkoutPage.overviewProductName.isDisplayed());
        Assert.assertEquals(checkoutPage.overviewProductName.getText(), "Sauce Labs Bike Light");

        // Proveravamo da li su prikazane informacije o plaćanju i ukupnoj ceni
        Assert.assertTrue(checkoutPage.paymentInformation.isDisplayed());
        Assert.assertTrue(checkoutPage.totalPrice.isDisplayed());

        // Proveravamo da li su prikazana Cancel i Finish dugmad
        Assert.assertTrue(checkoutPage.cancelButton.isDisplayed());
        Assert.assertTrue(checkoutPage.finishButton.isDisplayed());

        // Klikćemo na Finish dugme kako bismo završili kupovinu
        checkoutPage.finishButton.click();

        // Proveravamo da li je otvorena stranica za potvrdu završene kupovine
        Assert.assertTrue(checkoutPage.checkoutCompleteContainer.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-complete.html");

        // Proveravamo da li se pojavila poruka o uspešno završenoj kupovini
        Assert.assertTrue(checkoutPage.orderConfirmationMessage.isDisplayed());
        Assert.assertEquals(checkoutPage.orderConfirmationMessage.getText(), "Thank you for your order!");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

    }



