package Tests;

import Base.BaseTest;
import Pages.LoginPage;
import Pages.InventoryPage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;


public class InventoryTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://www.saucedemo.com/");

        loginPage = new LoginPage();
        inventoryPage = new InventoryPage();
    }

    // Testiramo da li su svi proizvodi i njihovi elementi pravilno prikazani na stranici
    @Test(priority = 1)
    public void verifyAllProductsDisplayedCorrectly() {

        // Prijavljujemo se na standard_user nalog
        loginPage.inputValidUserName("standard_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Proveravamo da li je lista proizvoda prikazana
        Assert.assertTrue(inventoryPage.productListDisplay.isDisplayed());

        // Proveravamo da li se na stranici nalazi ukupno šest proizvoda
        Assert.assertEquals(inventoryPage.inventoryItems.size(), 6);

        // Proveravamo da li lista naziva proizvoda sadrži šest elemenata
        Assert.assertEquals(inventoryPage.productNames.size(), 6);

        // Proveravamo da li lista opisa proizvoda sadrži šest elemenata
        Assert.assertEquals(inventoryPage.productDescriptions.size(), 6);

        // Proveravamo da li lista cena proizvoda sadrži šest elemenata
        Assert.assertEquals(inventoryPage.productPrices.size(), 6);

        // Proveravamo da li lista slika proizvoda sadrži šest elemenata
        Assert.assertEquals(inventoryPage.productImages.size(), 6);

        // Proveravamo da li lista dugmadi za dodavanje proizvoda u korpu sadrži šest elemenata
        Assert.assertEquals(inventoryPage.addToCartButtons.size(), 6);

        // Pokrećemo for petlju koja prolazi kroz sve proizvode na stranici
        for (int i = 0; i < inventoryPage.inventoryItems.size(); i++) {

            // Proveravamo da li je naziv trenutnog proizvoda prikazan
            Assert.assertTrue(inventoryPage.productNames.get(i).isDisplayed());

            // Proveravamo da li je opis trenutnog proizvoda prikazan
            Assert.assertTrue(inventoryPage.productDescriptions.get(i).isDisplayed());

            // Proveravamo da li je cena trenutnog proizvoda prikazana
            Assert.assertTrue(inventoryPage.productPrices.get(i).isDisplayed());

            // Proveravamo da li je slika trenutnog proizvoda prikazana
            Assert.assertTrue(inventoryPage.productImages.get(i).isDisplayed());

            // Proveravamo da li je dugme za dodavanje trenutnog proizvoda u korpu prikazano
            Assert.assertTrue(inventoryPage.addToCartButtons.get(i).isDisplayed());
        }
    }

    // Testiramo da li su proizvodi pravilno sortirani po nazivu od A do Z
    @Test(priority = 2)
    public void verifyProductsSortedByNameAtoZ() {

        // Prijavljujemo se na standard_user nalog
        loginPage.inputValidUserName("standard_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Biramo opciju za sortiranje proizvoda po nazivu od A do Z
        inventoryPage.selectSortingOption("Name (A to Z)");

        // Proveravamo da li se prvi proizvod na listi zove Sauce Labs Backpack
        Assert.assertEquals(inventoryPage.productNames.get(0).getText(), "Sauce Labs Backpack");

        // Proveravamo da li se drugi proizvod na listi zove Sauce Labs Bike Light
        Assert.assertEquals(inventoryPage.productNames.get(1).getText(), "Sauce Labs Bike Light");

        // Proveravamo da li se treći proizvod na listi zove Sauce Labs Bolt T-Shirt
        Assert.assertEquals(inventoryPage.productNames.get(2).getText(), "Sauce Labs Bolt T-Shirt");

        // Proveravamo da li se četvrti proizvod na listi zove Sauce Labs Fleece Jacket
        Assert.assertEquals(inventoryPage.productNames.get(3).getText(), "Sauce Labs Fleece Jacket");

        // Proveravamo da li se peti proizvod na listi zove Sauce Labs Onesie
        Assert.assertEquals(inventoryPage.productNames.get(4).getText(), "Sauce Labs Onesie");

        // Proveravamo da li se šesti proizvod na listi zove Test.allTheThings() T-Shirt (Red)
        Assert.assertEquals(inventoryPage.productNames.get(5).getText(), "Test.allTheThings() T-Shirt (Red)");
    }

    // Testiramo da li su proizvodi pravilno sortirani po nazivu od Z do A
    @Test(priority = 3)
    public void verifyProductsSortedByNameZtoA() {

        // Prijavljujemo se na standard_user nalog
        loginPage.inputValidUserName("standard_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Biramo opciju za sortiranje proizvoda po nazivu od Z do A
        inventoryPage.selectSortingOption("Name (Z to A)");

        // Proveravamo da li se prvi proizvod na listi zove Test.allTheThings() T-Shirt (Red)
        Assert.assertEquals(inventoryPage.productNames.get(0).getText(), "Test.allTheThings() T-Shirt (Red)");

        // Proveravamo da li se drugi proizvod na listi zove Sauce Labs Onesie
        Assert.assertEquals(inventoryPage.productNames.get(1).getText(), "Sauce Labs Onesie");

        // Proveravamo da li se treći proizvod na listi zove Sauce Labs Fleece Jacket
        Assert.assertEquals(inventoryPage.productNames.get(2).getText(), "Sauce Labs Fleece Jacket");

        // Proveravamo da li se četvrti proizvod na listi zove Sauce Labs Bolt T-Shirt
        Assert.assertEquals(inventoryPage.productNames.get(3).getText(), "Sauce Labs Bolt T-Shirt");

        // Proveravamo da li se peti proizvod na listi zove Sauce Labs Bike Light
        Assert.assertEquals(inventoryPage.productNames.get(4).getText(), "Sauce Labs Bike Light");

        // Proveravamo da li se šesti proizvod na listi zove Sauce Labs Backpack
        Assert.assertEquals(inventoryPage.productNames.get(5).getText(), "Sauce Labs Backpack");
    }

    // Testiramo da li su proizvodi pravilno sortirani po ceni od najniže ka najvišoj
    @Test(priority = 4)
    public void verifyProductsSortedByPriceLowToHigh() {

        // Prijavljujemo se na standard_user nalog
        loginPage.inputValidUserName("standard_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Biramo opciju za sortiranje proizvoda po ceni od najniže ka najvišoj
        inventoryPage.selectSortingOption("Price (low to high)");

        // Proveravamo da li je cena prvog proizvoda $7.99
        Assert.assertEquals(inventoryPage.productPrices.get(0).getText(), "$7.99");

        // Proveravamo da li je cena drugog proizvoda $9.99
        Assert.assertEquals(inventoryPage.productPrices.get(1).getText(), "$9.99");

        // Proveravamo da li je cena trećeg proizvoda $15.99
        Assert.assertEquals(inventoryPage.productPrices.get(2).getText(), "$15.99");

        // Proveravamo da li je cena četvrtog proizvoda $15.99
        Assert.assertEquals(inventoryPage.productPrices.get(3).getText(), "$15.99");

        // Proveravamo da li je cena petog proizvoda $29.99
        Assert.assertEquals(inventoryPage.productPrices.get(4).getText(), "$29.99");

        // Proveravamo da li je cena šestog proizvoda $49.99
        Assert.assertEquals(inventoryPage.productPrices.get(5).getText(), "$49.99");
    }

    // Testiramo da li su proizvodi pravilno sortirani po ceni od najviše ka najnižoj
    @Test(priority = 5)
    public void verifyProductsSortedByPriceHighToLow() {

        // Prijavljujemo se na standard_user nalog
        loginPage.inputValidUserName("standard_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Biramo opciju za sortiranje proizvoda po ceni od najviše ka najnižoj
        inventoryPage.selectSortingOption("Price (high to low)");

        // Proveravamo da li je cena prvog proizvoda $49.99
        Assert.assertEquals(inventoryPage.productPrices.get(0).getText(), "$49.99");

        // Proveravamo da li je cena drugog proizvoda $29.99
        Assert.assertEquals(inventoryPage.productPrices.get(1).getText(), "$29.99");

        // Proveravamo da li je cena trećeg proizvoda $15.99
        Assert.assertEquals(inventoryPage.productPrices.get(2).getText(), "$15.99");

        // Proveravamo da li je cena četvrtog proizvoda $15.99
        Assert.assertEquals(inventoryPage.productPrices.get(3).getText(), "$15.99");

        // Proveravamo da li je cena petog proizvoda $9.99
        Assert.assertEquals(inventoryPage.productPrices.get(4).getText(), "$9.99");

        // Proveravamo da li je cena šestog proizvoda $7.99
        Assert.assertEquals(inventoryPage.productPrices.get(5).getText(), "$7.99");
    }

    // Testiramo da li su svi proizvodi pravilno prikazani kada koristimo problem_user nalog
    @Test(priority = 6)
    public void verifyAllProductsDisplayedCorrectlyAsProblemUser() {

        // Prijavljujemo se na problem_user nalog
        loginPage.inputValidUserName("problem_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Proveravamo da li je lista proizvoda prikazana
        Assert.assertTrue(inventoryPage.productListDisplay.isDisplayed());

        // Proveravamo da li se na stranici nalazi ukupno šest proizvoda
        Assert.assertEquals(inventoryPage.inventoryItems.size(), 6);

        // Proveravamo da li lista naziva proizvoda sadrži šest elemenata
        Assert.assertEquals(inventoryPage.productNames.size(), 6);

        // Proveravamo da li lista opisa proizvoda sadrži šest elemenata
        Assert.assertEquals(inventoryPage.productDescriptions.size(), 6);

        // Proveravamo da li lista cena proizvoda sadrži šest elemenata
        Assert.assertEquals(inventoryPage.productPrices.size(), 6);

        // Proveravamo da li lista slika proizvoda sadrži šest elemenata
        Assert.assertEquals(inventoryPage.productImages.size(), 6);

        // Proveravamo da li lista dugmadi za dodavanje proizvoda u korpu sadrži šest elemenata
        Assert.assertEquals(inventoryPage.addToCartButtons.size(), 6);

        // Kreiramo niz koji sadrži očekivane nazive datoteka sa slikama za svih šest proizvoda
        String[] expectedImages = {
                "sauce-backpack-1200x1500-CjRW-Djj.jpg",
                "bike-light-1200x1500-DxcZRFOA.jpg",
                "bolt-shirt-1200x1500-mR0ldpVS.jpg",
                "sauce-pullover-1200x1500-BfbI-PSd.jpg",
                "red-onesie-1200x1500-BrSuq0ic.jpg",
                "red-tatt-1200x1500-E-qp6aYf.jpg"
        };

        // Pretpostavljamo da su sve slike ispravne dok se ne pronađe neka koja ne odgovara očekivanoj
        boolean allImagesCorrect = true;

        // Pokrećemo for petlju koja prolazi kroz sve proizvode na stranici
        for (int i = 0; i < inventoryPage.inventoryItems.size(); i++) {

            // Koristimo try blok kako bismo pokušali da proverimo sliku trenutnog proizvoda
            try {

                // Preuzimamo src atribut slike trenutnog proizvoda
                String actualImage = inventoryPage.productImages.get(i).getAttribute("src");

                // Proveravamo da li stvarna putanja slike sadrži očekivani naziv datoteke
                if (!actualImage.contains(expectedImages[i])) {

                    // Ako se putanja slike ne poklapa sa očekivanom, menjamo vrednost promenljive u false
                    allImagesCorrect = false;

                    // Ispisujemo naziv proizvoda čija slika nije ispravna
                    System.out.println("Incorrect image for product: " + inventoryPage.productNames.get(i).getText());
                }

                // Catch blok se izvršava ukoliko dođe do greške tokom provere slike
            } catch (Exception e) {

                // Označavamo da sve slike nisu ispravne
                allImagesCorrect = false;

                // Ispisujemo naziv proizvoda čiju sliku nije bilo moguće proveriti
                System.out.println("Could not verify image for product: " + inventoryPage.productNames.get(i).getText());
            }
        }

        // Proveravamo da li su sve slike ispravne nakon završetka petlje
        // Ako je bar jedna slika neispravna, test će biti označen kao neuspešan
        Assert.assertTrue(allImagesCorrect, "One or more products have incorrect images.");

        // Test failed because problem_user displays incorrect product images.
        // Instead of the images corresponding to the product names and descriptions, all products display the same image of a dog.

        // Koristim boolean promenljivu kako bismo proverili sve slike, bez prekidanja petlje nakon prve pronađene greške.
        // Ako se pronađe neodgovarajuća slika, vrednost se menja u false, a test se označava kao neuspešan tek nakon završetka svih provera.
    }

    // Testiramo da li problem_user može pravilno da sortira proizvode po nazivu od A do Z
    @Test(priority = 7)
    public void verifyProductsSortedByNameAtoZAsProblemUser() {

        // Prijavljujemo se na problem_user nalog
        loginPage.inputValidUserName("problem_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Biramo opciju za sortiranje proizvoda po nazivu od A do Z
        inventoryPage.selectSortingOption("Name (A to Z)");

        // Proveravamo da li je u padajućem meniju izabrana opcija sa vrednošću az
        Assert.assertEquals(inventoryPage.productSortDropdown.getAttribute("value"), "az");

        // Kreiramo niz koji sadrži očekivani redosled naziva proizvoda nakon sortiranja
        String[] expectedNames = {
                "Sauce Labs Backpack",
                "Sauce Labs Bike Light",
                "Sauce Labs Bolt T-Shirt",
                "Sauce Labs Fleece Jacket",
                "Sauce Labs Onesie",
                "Test.allTheThings() T-Shirt (Red)"
        };

        // Pokrećemo for petlju koja prolazi kroz sve elemente niza očekivanih naziva
        for (int i = 0; i < expectedNames.length; i++) {

            // Upoređujemo naziv proizvoda na trenutnoj poziciji sa očekivanim nazivom iz niza
            Assert.assertEquals(inventoryPage.productNames.get(i).getText(), expectedNames[i]);
        }
    }

    // Testiramo da li problem_user može pravilno da sortira proizvode po nazivu od Z do A
    @Test(priority = 8)
    public void verifyProductsSortedByNameZtoAAsProblemUser() {

        // Prijavljujemo se na problem_user nalog
        loginPage.inputValidUserName("problem_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Biramo opciju za sortiranje proizvoda po nazivu od Z do A
        inventoryPage.selectSortingOption("Name (Z to A)");

        // Proveravamo da li je u padajućem meniju izabrana opcija sa vrednošću za sortiranje Z-A
        Assert.assertEquals(inventoryPage.productSortDropdown.getAttribute("value"), "za");

        // Kreiramo niz koji sadrži očekivani redosled naziva proizvoda od Z do A
        String[] expectedNames = {
                "Test.allTheThings() T-Shirt (Red)",
                "Sauce Labs Onesie",
                "Sauce Labs Fleece Jacket",
                "Sauce Labs Bolt T-Shirt",
                "Sauce Labs Bike Light",
                "Sauce Labs Backpack"
        };

        // Pokrećemo for petlju koja prolazi kroz sve elemente niza očekivanih naziva
        for (int i = 0; i < expectedNames.length; i++) {

            // Upoređujemo naziv proizvoda na trenutnoj poziciji sa očekivanim nazivom iz niza
            Assert.assertEquals(inventoryPage.productNames.get(i).getText(), expectedNames[i]);
        }

        // Test failed because problem_user cannot change the sorting option from Name (A-Z) to Name (Z-A).
        // The sorting dropdown remains set to Name (A-Z), and the products are not displayed in the expected Z-A order.
    }

    // Testiramo da li problem_user može pravilno da sortira proizvode po ceni od najniže ka najvišoj
    @Test(priority = 9)
    public void verifyProductsSortedByPriceLowToHighAsProblemUser() {

        // Prijavljujemo se na problem_user nalog
        loginPage.inputValidUserName("problem_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Biramo opciju za sortiranje proizvoda po ceni od najniže ka najvišoj
        inventoryPage.selectSortingOption("Price (low to high)");

        // Proveravamo da li je u padajućem meniju izabrana opcija sa vrednošću lohi
        Assert.assertEquals(inventoryPage.productSortDropdown.getAttribute("value"), "lohi");

        // Kreiramo niz koji sadrži očekivani redosled cena proizvoda od najniže ka najvišoj
        String[] expectedPrices = {
                "$7.99",
                "$9.99",
                "$15.99",
                "$15.99",
                "$29.99",
                "$49.99"
        };

        // Pokrećemo for petlju koja prolazi kroz sve elemente niza očekivanih cena
        for (int i = 0; i < expectedPrices.length; i++) {

            // Upoređujemo cenu proizvoda na trenutnoj poziciji sa očekivanom cenom iz niza
            Assert.assertEquals(inventoryPage.productPrices.get(i).getText(), expectedPrices[i]);
        }

        // Test failed because problem_user cannot change the sorting option from Name (A-Z) to Price (low to high).
        // The sorting dropdown remains set to Name (A-Z), and the products are not displayed in the expected price order.
    }

    // Testiramo da li problem_user može pravilno da sortira proizvode po ceni od najviše ka najnižoj
    @Test(priority = 10)
    public void verifyProductsSortedByPriceHighToLowAsProblemUser() {

        // Prijavljujemo se na problem_user nalog
        loginPage.inputValidUserName("problem_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Biramo opciju za sortiranje proizvoda po ceni od najviše ka najnižoj
        inventoryPage.selectSortingOption("Price (high to low)");

        // Proveravamo da li je u padajućem meniju izabrana opcija sa vrednošću hilo
        Assert.assertEquals(inventoryPage.productSortDropdown.getAttribute("value"), "hilo");

        // Kreiramo niz koji sadrži očekivani redosled cena proizvoda od najviše ka najnižoj
        String[] expectedPrices = {
                "$49.99",
                "$29.99",
                "$15.99",
                "$15.99",
                "$9.99",
                "$7.99"
        };

        // Pokrećemo for petlju koja prolazi kroz sve elemente niza očekivanih cena
        for (int i = 0; i < expectedPrices.length; i++) {

            // Upoređujemo cenu proizvoda na trenutnoj poziciji sa očekivanom cenom iz niza
            Assert.assertEquals(inventoryPage.productPrices.get(i).getText(), expectedPrices[i]);
        }

        //Test failed because problem_user cannot change the sorting option from Name (A-Z) to Price (high to low).
        // The sorting dropdown remains set to Name (A-Z), and the products are not displayed in the expected price order.
    }

    @Test(priority = 11)
    public void verifyAllProductsDisplayedCorrectlyAsPerformanceGlitchUser() {

        // Prijavljujemo se pomoću performance_glitch_user naloga
        loginPage.inputValidUserName("performance_glitch_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Proveravamo da li je lista proizvoda prikazana
        Assert.assertTrue(inventoryPage.productListDisplay.isDisplayed());

        // Proveravamo da li se prikazuje svih šest proizvoda
        Assert.assertEquals(inventoryPage.inventoryItems.size(), 6);

        // Proveravamo da li svaki proizvod ima naziv, opis, cenu, sliku i dugme
        Assert.assertEquals(inventoryPage.productNames.size(), 6);
        Assert.assertEquals(inventoryPage.productDescriptions.size(), 6);
        Assert.assertEquals(inventoryPage.productPrices.size(), 6);
        Assert.assertEquals(inventoryPage.productImages.size(), 6);
        Assert.assertEquals(inventoryPage.addToCartButtons.size(), 6);

        // Prolazimo kroz sve proizvode i proveravamo vidljivost njihovih elemenata
        for (int i = 0; i < inventoryPage.inventoryItems.size(); i++) {

            Assert.assertTrue(inventoryPage.productNames.get(i).isDisplayed());
            Assert.assertTrue(inventoryPage.productDescriptions.get(i).isDisplayed());
            Assert.assertTrue(inventoryPage.productPrices.get(i).isDisplayed());
            Assert.assertTrue(inventoryPage.productImages.get(i).isDisplayed());
            Assert.assertTrue(inventoryPage.addToCartButtons.get(i).isDisplayed());
        }
    }

    @Test(priority = 12)
    public void verifyAllProductsDisplayedCorrectlyAsErrorUser() {

        // Prijavljujemo se pomoću error_user naloga
        loginPage.inputValidUserName("error_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Proveravamo da li je lista proizvoda prikazana
        Assert.assertTrue(inventoryPage.productListDisplay.isDisplayed());

        // Proveravamo da li se prikazuje svih šest proizvoda
        Assert.assertEquals(inventoryPage.inventoryItems.size(), 6);

        // Proveravamo da li svaki proizvod ima svih pet potrebnih elemenata
        Assert.assertEquals(inventoryPage.productNames.size(), 6);
        Assert.assertEquals(inventoryPage.productDescriptions.size(), 6);
        Assert.assertEquals(inventoryPage.productPrices.size(), 6);
        Assert.assertEquals(inventoryPage.productImages.size(), 6);
        Assert.assertEquals(inventoryPage.addToCartButtons.size(), 6);

        // Prolazimo kroz sve proizvode i proveravamo vidljivost svakog elementa
        for (int i = 0; i < inventoryPage.inventoryItems.size(); i++) {

            Assert.assertTrue(inventoryPage.productNames.get(i).isDisplayed());
            Assert.assertTrue(inventoryPage.productDescriptions.get(i).isDisplayed());
            Assert.assertTrue(inventoryPage.productPrices.get(i).isDisplayed());
            Assert.assertTrue(inventoryPage.productImages.get(i).isDisplayed());
            Assert.assertTrue(inventoryPage.addToCartButtons.get(i).isDisplayed());
        }
    }

    @Test(priority = 13)
    public void verifyProductsSortedByNameAtoZAsErrorUser() {

        // Prijavljujemo se pomoću error_user naloga
        loginPage.inputValidUserName("error_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Biramo sortiranje proizvoda po nazivu od A do Z
        inventoryPage.selectSortingOption("Name (A to Z)");

        // Proveravamo da li je izabrana odgovarajuća opcija sortiranja
        Assert.assertEquals(inventoryPage.productSortDropdown.getAttribute("value"), "az");

        // Definišemo očekivani redosled naziva proizvoda
        String[] expectedNames = {
                "Sauce Labs Backpack",
                "Sauce Labs Bike Light",
                "Sauce Labs Bolt T-Shirt",
                "Sauce Labs Fleece Jacket",
                "Sauce Labs Onesie",
                "Test.allTheThings() T-Shirt (Red)"
        };

        // Proveravamo da li su proizvodi prikazani očekivanim redosledom
        for (int i = 0; i < expectedNames.length; i++) {

            Assert.assertEquals(inventoryPage.productNames.get(i).getText(), expectedNames[i]);
        }
    }

    @Test(priority = 14)
    public void verifyProductsSortedByNameZtoAAsErrorUser() {

        // Prijavljujemo se pomoću error_user naloga
        loginPage.inputValidUserName("error_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Pokušavamo da izaberemo sortiranje proizvoda od Z do A
        inventoryPage.selectSortingOption("Name (Z to A)");

        // Preuzimamo alert koji se pojavljuje zbog greške u sortiranju
        try {

            // Prebacujemo kontrolu sa stranice na alert prozor
            Alert sortingAlert = driver.switchTo().alert();

            // Proveravamo tekst poruke u alert prozoru
            Assert.assertEquals(sortingAlert.getText(), "Sorting is broken! This error has been reported to Backtrace.");

            // Zatvaramo alert klikom na OK
            sortingAlert.accept();

        } catch (NoAlertPresentException e) {

            // Ako se alert ne pojavi, prijavljujemo neuspeh testa
            Assert.fail("Expected sorting error alert was not displayed.");

            //Although the automated test passed, the test case is marked as Failed,
            // because the application displayed an error alert when attempting to sort products by Name (Z to A).
            // The alert message was: "Sorting is broken! This error has been reported to Backtrace."
            // As a result, the products were not sorted in the expected order.
            //Related bug: BUG-PROD-005
        }
    }


    @Test(priority = 15)
    public void verifyProductsSortedByPriceLowToHighAsErrorUser() {

        // Prijavljujemo se pomoću error_user naloga
        loginPage.inputValidUserName("error_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Pokušavamo da sortiramo proizvode od najniže ka najvišoj ceni
        inventoryPage.selectSortingOption("Price (low to high)");

        // Preuzimamo alert koji se pojavljuje zbog greške u sortiranju
        try {

            // Prebacujemo kontrolu sa stranice na alert prozor
            Alert sortingAlert = driver.switchTo().alert();

            // Proveravamo da li alert prikazuje očekivanu poruku
            Assert.assertEquals(
                    sortingAlert.getText(),
                    "Sorting is broken! This error has been reported to Backtrace."
            );

            // Zatvaramo alert klikom na OK
            sortingAlert.accept();

        } catch (NoAlertPresentException e) {

            // Ako se alert ne pojavi, prijavljujemo neuspeh testa
            Assert.fail("Expected sorting error alert was not displayed.");
        }

        // Same issue as in previous test case. Related bug: BUG-PROD-005.
    }


    @Test(priority = 16)
    public void verifyProductsSortedByPriceHighToLowAsErrorUser() {

        // Prijavljujemo se pomoću error_user naloga
        loginPage.inputValidUserName("error_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Pokušavamo da sortiramo proizvode od najviše ka najnižoj ceni
        inventoryPage.selectSortingOption("Price (high to low)");

        // Preuzimamo alert koji se pojavljuje zbog greške u sortiranju
        try {

            // Prebacujemo kontrolu sa stranice na alert prozor
            Alert sortingAlert = driver.switchTo().alert();

            // Proveravamo tekst poruke u alert prozoru
            Assert.assertEquals(
                    sortingAlert.getText(),
                    "Sorting is broken! This error has been reported to Backtrace."
            );

            // Zatvaramo alert klikom na OK
            sortingAlert.accept();

        } catch (NoAlertPresentException e) {

            // Ako se alert ne pojavi, prijavljujemo neuspeh testa
            Assert.fail("Expected sorting error alert was not displayed.");
        }

        // Same issue as in previous test cases. Related bug: BUG-PROD-005.
    }


    @Test(priority = 17)
    public void verifyAllProductsDisplayedCorrectlyAsVisualUser() {

        // Prijavljujemo se pomoću visual_user naloga
        loginPage.inputValidUserName("visual_user");
        loginPage.inputValidPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Proveravamo da li je lista proizvoda prikazana
        Assert.assertTrue(inventoryPage.productListDisplay.isDisplayed());

        // Proveravamo da li se prikazuje svih šest proizvoda
        Assert.assertEquals(inventoryPage.inventoryItems.size(), 6);

        // Proveravamo da li svaki proizvod ima svih pet potrebnih elemenata
        Assert.assertEquals(inventoryPage.productNames.size(), 6);
        Assert.assertEquals(inventoryPage.productDescriptions.size(), 6);
        Assert.assertEquals(inventoryPage.productPrices.size(), 6);
        Assert.assertEquals(inventoryPage.productImages.size(), 6);
        Assert.assertEquals(inventoryPage.addToCartButtons.size(), 6);

        String[] expectedImages = {
                "sauce-backpack-1200x1500-CjRW-Djj.jpg",
                "bike-light-1200x1500-DxcZRFOA.jpg",
                "bolt-shirt-1200x1500-mR0ldpVS.jpg",
                "sauce-pullover-1200x1500-BfbI-PSd.jpg",
                "red-onesie-1200x1500-BrSuq0ic.jpg",
                "red-tatt-1200x1500-E-qp6aYf.jpg"
        };

        boolean allImagesCorrect = true;

        // Prolazimo kroz sve proizvode i proveravamo vidljivost svakog elementa
        for (int i = 0; i < inventoryPage.inventoryItems.size(); i++) {

            Assert.assertTrue(inventoryPage.productNames.get(i).isDisplayed());
            Assert.assertTrue(inventoryPage.productDescriptions.get(i).isDisplayed());
            Assert.assertTrue(inventoryPage.productPrices.get(i).isDisplayed());
            Assert.assertTrue(inventoryPage.productImages.get(i).isDisplayed());
            Assert.assertTrue(inventoryPage.addToCartButtons.get(i).isDisplayed());

            // Proveravamo da li slika odgovara trenutnom proizvodu
            try {
                String actualImage = inventoryPage.productImages.get(i).getAttribute("src");

                if (!actualImage.contains(expectedImages[i])) {
                    allImagesCorrect = false;

                    System.out.println("Incorrect image for product: " + inventoryPage.productNames.get(i).getText());
                }

            } catch (Exception e) {
                allImagesCorrect = false;

                System.out.println("Could not verify image for product: " + inventoryPage.productNames.get(i).getText());
            }
        }

        // Proveravamo da li su sve slike odgovarajuće
        Assert.assertTrue(allImagesCorrect, "One or more products have incorrect images.");

        //The test failed because the first product (Sauce Labs Backpack) displayed an incorrect image (dog image)
        // instead of its corresponding product image.
        // The remaining five products displayed their correct images.
        // Related bug: BUG-PROD-008
    }

    @Test(priority = 18)
    public void verifyProductsSortedByNameAtoZAsVisualUser() {

        // Unosimo korisničko ime i lozinku za visual_user
        loginPage.inputValidUserName("visual_user");
        loginPage.inputValidPassword("secret_sauce");

        // Klikćemo na dugme za prijavu
        loginPage.clickLoginButton();

        // Biramo sortiranje proizvoda po nazivu od A do Z
        inventoryPage.selectSortingOption("Name (A to Z)");

        // Proveravamo da li su proizvodi prikazani očekivanim redosledom
        Assert.assertEquals(inventoryPage.productNames.get(0).getText(), "Sauce Labs Backpack");
        Assert.assertEquals(inventoryPage.productNames.get(1).getText(), "Sauce Labs Bike Light");
        Assert.assertEquals(inventoryPage.productNames.get(2).getText(), "Sauce Labs Bolt T-Shirt");
        Assert.assertEquals(inventoryPage.productNames.get(3).getText(), "Sauce Labs Fleece Jacket");
        Assert.assertEquals(inventoryPage.productNames.get(4).getText(), "Sauce Labs Onesie");
        Assert.assertEquals(inventoryPage.productNames.get(5).getText(), "Test.allTheThings() T-Shirt (Red)");
    }

    @Test(priority = 19)
    public void verifyProductsSortedByNameZtoAAsVisualUser() {

        // Unosimo korisničko ime i lozinku za visual_user
        loginPage.inputValidUserName("visual_user");
        loginPage.inputValidPassword("secret_sauce");

        // Klikćemo na dugme za prijavu
        loginPage.clickLoginButton();

        // Biramo sortiranje proizvoda po nazivu od Z do A
        inventoryPage.selectSortingOption("Name (Z to A)");

        // Proveravamo da li su proizvodi prikazani očekivanim redosledom
        Assert.assertEquals(inventoryPage.productNames.get(0).getText(), "Test.allTheThings() T-Shirt (Red)");
        Assert.assertEquals(inventoryPage.productNames.get(1).getText(), "Sauce Labs Onesie");
        Assert.assertEquals(inventoryPage.productNames.get(2).getText(), "Sauce Labs Fleece Jacket");
        Assert.assertEquals(inventoryPage.productNames.get(3).getText(), "Sauce Labs Bolt T-Shirt");
        Assert.assertEquals(inventoryPage.productNames.get(4).getText(), "Sauce Labs Bike Light");
        Assert.assertEquals(inventoryPage.productNames.get(5).getText(), "Sauce Labs Backpack");
    }

    @Test(priority = 20)
    public void verifyProductsSortedByPriceLowToHighAsVisualUser() {

        // Unosimo korisničko ime i lozinku za visual_user
        loginPage.inputValidUserName("visual_user");
        loginPage.inputValidPassword("secret_sauce");

        // Klikćemo na dugme za prijavu
        loginPage.clickLoginButton();

        // Biramo sortiranje proizvoda po ceni od najniže ka najvišoj
        inventoryPage.selectSortingOption("Price (low to high)");

        // Čuvamo očekivane cene proizvoda u nizu
        String[] expectedPrices = {"$7.99", "$9.99", "$15.99", "$15.99", "$29.99", "$49.99"};

        // Pretpostavljamo da su sve cene pravilno sortirane
        boolean allPricesCorrect = true;

        // Prolazimo kroz sve proizvode i proveravamo njihove cene
        for (int i = 0; i < expectedPrices.length; i++) {

            // Poredimo stvarnu cenu proizvoda sa očekivanom cenom
            if (!inventoryPage.productPrices.get(i).getText().equals(expectedPrices[i])) {

                // Beležimo da sortiranje nije ispravno
                allPricesCorrect = false;

                // Ispisujemo cenu koja nije na očekivanoj poziciji
                System.out.println("Incorrect price at position " + i
                        + ". Expected: " + expectedPrices[i]
                        + ", Actual: " + inventoryPage.productPrices.get(i).getText());
            }
        }

        // Proveravamo da li su sve cene proizvoda pravilno sortirane
        Assert.assertTrue(allPricesCorrect, "Products are not sorted correctly by price (low to high).");

        // The test failed because all six products displayed incorrect prices and were not sorted in ascending price order after selecting "Price (low to high)".
        // The actual prices did not match the expected prices at any of the six positions.
        // Related bug: BUG-PROD-009.
    }

    @Test(priority = 21)
    public void verifyProductsSortedByPriceHighToLowAsVisualUser() {

        // Unosimo korisničko ime i lozinku za visual_user
        loginPage.inputValidUserName("visual_user");
        loginPage.inputValidPassword("secret_sauce");

        // Klikćemo na dugme za prijavu
        loginPage.clickLoginButton();

        // Biramo sortiranje proizvoda po ceni od najviše ka najnižoj
        inventoryPage.selectSortingOption("Price (high to low)");

        // Čuvamo očekivane cene proizvoda u nizu
        String[] expectedPrices = {"$49.99", "$29.99", "$15.99", "$15.99", "$9.99", "$7.99"};

        // Pretpostavljamo da su sve cene pravilno sortirane
        boolean allPricesCorrect = true;

        // Prolazimo kroz sve proizvode i proveravamo njihove cene
        for (int i = 0; i < expectedPrices.length; i++) {

            // Poredimo stvarnu cenu proizvoda sa očekivanom cenom
            if (!inventoryPage.productPrices.get(i).getText().equals(expectedPrices[i])) {

                // Beležimo da sortiranje nije ispravno
                allPricesCorrect = false;

                // Ispisujemo cenu koja nije na očekivanoj poziciji
                System.out.println("Incorrect price at position " + i
                        + ". Expected: " + expectedPrices[i]
                        + ", Actual: " + inventoryPage.productPrices.get(i).getText());
            }
        }

        // Proveravamo da li su sve cene proizvoda pravilno sortirane
        Assert.assertTrue(allPricesCorrect, "Products are not sorted correctly by price (high to low).");

        // Same issue as in previous test case. Related bug: BUG-PROD-009.

    }


    @AfterMethod
    public void tearDown() {
        driver.quit();
    }







}



