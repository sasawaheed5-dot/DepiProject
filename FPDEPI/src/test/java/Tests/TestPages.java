package Tests;

import Pages.*;
import java.time.Duration;
import java.util.List;
import java.util.Random;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestPages {

    WebDriver driver;
    String email;
    ARegistration_Functionality aRegistrationFunctionality;
    BLoginFunctionality bLoginFunctionality;
    CForgetpasswordFunctionality cForgetpasswordFunctionality;
    DChangePassword changePassword;
    ENewsletterSubscription eNewsletterSubscription;
    FContactUs ContactUs;
    GEditAccount gEditAccount;
    RegisterPage registerPage;
    SearchPage searchPage;
    CurrencyPage currencyPage;
    CategoriesPage categoriesPage;
    InformationPage informationPage;
    BrandsPage brandsPage;
    TC10AddItemsToCompareList tc10;
    TC11AddItemToCart tc11;
    TC12CreateOrder tc12;
    MO01RemoveFromCompare mo01;
    MO02UpdateCartQuantity mo02;
    MO03RemoveFromCart mo03;
    MO04CheckoutWithoutTerms mo04;
    ACouponCodePage couponPage;
    BGiftCertificatePage giftPage;
    CEstimateShippingPage shippingPage;
    DReviewPage reviewPage;

    @BeforeMethod
    public void preCondition() {
        ChromeOptions options = new ChromeOptions();
       // options.addArguments("--start-maximized");
        driver = new ChromeDriver(options);

        // New email for every test case
        email = "test" + System.currentTimeMillis() + "@example.com";

        aRegistrationFunctionality = new ARegistration_Functionality(driver);
        bLoginFunctionality = new BLoginFunctionality(driver);
        cForgetpasswordFunctionality = new CForgetpasswordFunctionality(driver);
        changePassword = new DChangePassword(driver);
        eNewsletterSubscription = new ENewsletterSubscription(driver);
        ContactUs = new FContactUs(driver);
        gEditAccount = new GEditAccount(driver);
        registerPage = new RegisterPage(driver);
        searchPage = new SearchPage(driver);
        currencyPage = new CurrencyPage(driver);
        categoriesPage = new CategoriesPage(driver);
        informationPage = new InformationPage(driver);
        brandsPage = new BrandsPage(driver);
        tc10 = new TC10AddItemsToCompareList(driver);
        tc11 = new TC11AddItemToCart(driver);
        tc12 = new TC12CreateOrder(driver);
        mo01 = new MO01RemoveFromCompare(driver);
        mo02 = new MO02UpdateCartQuantity(driver);
        mo03 = new MO03RemoveFromCart(driver);
        mo04 = new MO04CheckoutWithoutTerms(driver);
        couponPage = new ACouponCodePage(driver);
        giftPage = new BGiftCertificatePage(driver);
        shippingPage = new CEstimateShippingPage(driver);
        reviewPage = new DReviewPage(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
    }

    // ==================== Mostafa ====================

    

// Test Cases 1
    @Test(priority = 1)
    public void ValidRegistration()  {
         aRegistrationFunctionality.ValidRegistration("Mostafa","Waheed","Mostafa"+System.currentTimeMillis()+"@gmail.com","01023266230","Password123","Password123");

    }

    @Test(priority = 2)
    public void InValidRegistration()  {
        aRegistrationFunctionality.InValidRegistration("Mostafa","Waheed","Mostafa"+System.currentTimeMillis()+"@gmail.com","","Password123","Password123");

    }

// Test Cases 2
    @Test(priority = 3)
    public void ValidLogin()  {
        bLoginFunctionality.ValidLogin("sasawaheed5@gmail.com","New12345MRm@");

    }

    @Test(priority = 4)
    public void InValidLogin()  {
        bLoginFunctionality.InValidLogin("invalid"+System.currentTimeMillis()+"@gmail.com","New12345MRm@");

    }

// Test Cases 3
    @Test(priority = 5)
    public void Forgetpassword()  {
        cForgetpasswordFunctionality.Forgetpassword("sasawaheed5@gmail.com");

    }
// Test Cases 4
    @Test(priority = 6)
    public void ChangePassword()  {
        bLoginFunctionality.ValidLogin("sasawaheed5@gmail.com","New12345MRm@");
        changePassword.changePassword("New12345MRm@","New12345MRm@");

    }
// Test Cases 5
    @Test(priority = 7)
    public void NewsletterSubscriptionYes()  {
        bLoginFunctionality.ValidLogin("sasawaheed5@gmail.com","New12345MRm@");
        eNewsletterSubscription.NewsletterSubscriptionYes();
    }

    @Test(priority = 8)
    public void NewsletterSubscriptionNo()  {
        bLoginFunctionality.ValidLogin("sasawaheed5@gmail.com","New12345MRm@");
        eNewsletterSubscription.NewsletterSubscriptionNo();

    }

// Test Cases 6
    @Test(priority = 9)
    public void ContactUs()  {
        ContactUs.ContactUs("Mostafa","sasawaheed5@gmail.com","Hello, I am interested in your services. Please contact me at your earliest convenience.");

    }
// Additional: Edit Account
    @Test(priority = 10)
    public void EditAccount() {
        bLoginFunctionality.ValidLogin("sasawaheed5@gmail.com","New12345MRm@");
        gEditAccount.EditAccount("Mostafa","Waheed","sasawaheed5@gmail.com","01023266230");

    }

    

    // ==================== Ibra ====================

    

    // Test Case 4: Logged users could search for any product
    @Test(priority = 11)
    public void searchForAnyProduct() throws InterruptedException {
        // 1. Register (الحساب بيبقى Logged in بعد التسجيل)
        registerNewUser();

        // 2. Search for a random product
        String[] products = {"iPhone", "MacBook", "Canon", "Samsung"};
        String keyword = products[new Random().nextInt(products.length)];
        searchPage.open();
        searchPage.search(keyword);
        Thread.sleep(2000);

        // 3. Verify results
        Assert.assertTrue(searchPage.getHeading().contains(keyword), "Wrong heading for " + keyword);
        List<String> names = searchPage.getProductNames();
        Assert.assertFalse(names.isEmpty(), "No results for " + keyword);
        boolean found = names.stream().anyMatch(n -> n.toLowerCase().contains(keyword.toLowerCase()));
        Assert.assertTrue(found, "No result contains " + keyword + " -> " + names);
        Thread.sleep(2000);
    }

    // Test Case 5: Logged users could switch between currencies US-Euro
    @Test(priority = 12)
    public void switchBetweenCurrencies() throws InterruptedException {
        // 1. Register (الحساب بيبقى Logged in بعد التسجيل)
        registerNewUser();

        // 2. Dollar is the default currency
        currencyPage.open();
        Assert.assertEquals(currencyPage.getCurrentCurrency(), "$");
        Thread.sleep(2000);

        // 3. Switch to Euro + verify
        currencyPage.switchCurrency("EUR");
        currencyPage.waitForCurrency("\u20AC");
        Assert.assertTrue(currencyPage.getFirstProductPrice().contains("\u20AC"), "Price is not in Euro");
        Thread.sleep(2000);

        // 4. Switch back to Dollar + verify
        currencyPage.switchCurrency("USD");
        currencyPage.waitForCurrency("$");
        Assert.assertTrue(currencyPage.getFirstProductPrice().contains("$"), "Price is not in Dollar");
        Thread.sleep(2000);
    }

    // Test Case 6: Select Main and Sub Categories Randomly
    @Test(priority = 13)
    public void selectMainAndSubCategoriesRandomly() throws InterruptedException {
        // 1. Register (الحساب بيبقى Logged in بعد التسجيل)
        registerNewUser();

        // 2. Select a random main category + verify
        categoriesPage.open();
        String mainName = categoriesPage.selectRandomMainCategory();
        Assert.assertEquals(categoriesPage.getHeading(), mainName);
        Thread.sleep(2000);

        // 3. Select a random sub category + verify
        String subName = categoriesPage.selectRandomSubCategory();
        Assert.assertEquals(categoriesPage.getHeading(), subName);
        Thread.sleep(2000);
    }

    // Additional Test Case 1: Footer information links open the correct pages
    @Test(priority = 14)
    public void footerInformationLinksOpenCorrectPages() throws InterruptedException {
        String[] links = {"About Us", "Delivery Information", "Privacy Policy", "Terms & Conditions"};

        for (String link : links) {
            // 1. Open the home page and click the footer link
            informationPage.open();
            informationPage.clickFooterLink(link);
            Thread.sleep(2000);

            // 2. Verify the page heading is the link name
            Assert.assertEquals(informationPage.getHeading(), link);
        }
    }

    // Additional Test Case 2: Site Map page opens and shows links
    @Test(priority = 15)
    public void siteMapPageOpens() throws InterruptedException {
        // 1. Open Site Map from the footer
        informationPage.open();
        informationPage.clickFooterLink("Site Map");
        Thread.sleep(2000);

        // 2. Verify the heading and the links
        Assert.assertEquals(informationPage.getHeading(), "Site Map");
        Assert.assertTrue(informationPage.getContentLinksCount() > 0, "Site Map has no links");
        Thread.sleep(2000);
    }

    // Additional Test Case 3: Brands page opens and a random brand opens its page
    @Test(priority = 16)
    public void brandsPageOpensRandomBrand() throws InterruptedException {
        // 1. Open Brands from the footer
        informationPage.open();
        informationPage.clickFooterLink("Brands");
        Thread.sleep(2000);

        // 2. Verify the Brands page heading
        Assert.assertEquals(brandsPage.getHeading(), "Find Your Favorite Brand");

        // 3. Select a random brand + verify its page heading
        String brandName = brandsPage.selectRandomBrand();
        Thread.sleep(2000);
        Assert.assertEquals(brandsPage.getHeading(), brandName);
        Thread.sleep(2000);
    }

    // Additional Test Case 4: Logo returns to the home page
    @Test(priority = 17)
    public void logoReturnsToHomePage() throws InterruptedException {
        // 1. Open About Us from the footer
        informationPage.open();
        informationPage.clickFooterLink("About Us");
        Assert.assertEquals(informationPage.getHeading(), "About Us");
        Thread.sleep(2000);

        // 2. Click the logo
        informationPage.clickLogo();
        Thread.sleep(2000);

        // 3. Verify we are back on the home page
        Assert.assertTrue(informationPage.isHomePageDisplayed(), "Logo did not return to the home page");
        Thread.sleep(2000);
    }

    private void registerNewUser() throws InterruptedException {
        driver.get("https://awesomeqa.com/ui/index.php?route=account/register");
        registerPage.register("Ibra", "Test", email, "01000000000","Test@12345");
        Assert.assertEquals(registerPage.getSuccessMessage(), "Your Account Has Been Created!");
        Thread.sleep(2000);
    }

    

    // ==================== Mohamed ====================

    

    @Test(priority = 18, description = "TC-10 | Add items to compare list")
    public void tc10_addItemsToCompareList() throws InterruptedException {
        tc10.addItemsToCompareList();

    }

    @Test(priority = 19, description = "TC-11 | Add item to shopping cart")
    public void tc11_addItemToCart() throws InterruptedException {
        tc11.addItemToCart();

    }

    @Test(priority = 20, description = "TC-12 | Create order using demo cash on delivery")
    public void tc12_createOrder() throws InterruptedException {
        tc12.createOrder();

    }

    @Test(priority = 21, description = "MO-01 | Remove product from compare list")
    public void mo01_removeFromCompare() throws InterruptedException {
        mo01.removeFromCompare();

    }

    @Test(priority = 22, description = "MO-02 | Update shopping cart quantity and line total")
    public void mo02_updateCartQuantity() throws InterruptedException {
        mo02.updateCartQuantity(2);

    }

    @Test(priority = 23, description = "MO-03 | Remove product from shopping cart")
    public void mo03_removeFromCart() throws InterruptedException {
        mo03.removeFromCart();

    }

    @Test(priority = 24, description = "MO-04 | Checkout without accepting terms and conditions")
    public void mo04_checkoutWithoutTerms() throws InterruptedException {
        mo04.checkoutWithoutTerms();

    }

    

    // ==================== El-Atrebi ====================

    

    

    // Test Cases 1
    @Test(priority = 25)
    public void invalidCoupon() {
        addProductToCart();
        String coupon = "abc123";
        String expectedError = "Coupon is either invalid";

        couponPage.openCouponSection();
        couponPage.waitForCouponInput();
        couponPage.enterCoupon(coupon);
        couponPage.clickApplyCoupon();

        couponPage.waitForCouponError();

        Assert.assertTrue(couponPage.couponError().getText().contains(expectedError));
    }

    // Test Cases 2
    @Test(priority = 26)
    public void invalidGiftCertificate() {
        addProductToCart();
        String voucher = "abc123";
        String expectedError = "Gift Certificate is either invalid";

        giftPage.openVoucherSection();
        giftPage.waitForVoucherInput();
        giftPage.enterVoucher(voucher);
        giftPage.clickApplyVoucher();

        giftPage.waitForVoucherError();

        Assert.assertTrue(giftPage.voucherError().getText().contains(expectedError));
    }

    // Test Cases 3
    @Test(priority = 27)
    public void estimateShipping() {
        addProductToCart();
        String postCodeValue = "35631";
        String expectedMessage = "shipping estimate has been applied";

        shippingPage.openShippingSection();
        shippingPage.waitForCaerphilly();
        shippingPage.selectCaerphilly();
        shippingPage.enterPostCode(postCodeValue);
        shippingPage.clickGetQuotes();

        shippingPage.waitForFlatRate();
        shippingPage.selectFlatRate();
        shippingPage.clickApplyShipping();

        couponPage.waitForSuccessAlert();

        Assert.assertTrue(shippingPage.shippingSuccess().getText().contains(expectedMessage));
    }

    // Test Cases 4
    @Test(priority = 28)
    public void invalidReview() {
        addProductToCart();

        driver.navigate().to("https://awesomeqa.com/ui/index.php?route=product/product&path=24&product_id=40");
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='#tab-review']")));
        reviewPage.openReviewsTab();
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea")));
        reviewPage.enterName("Mahmoud");
        reviewPage.clickRatingFive();
        reviewPage.clickContinue();

        new WebDriverWait(driver, Duration.ofSeconds(20)).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'alert-danger')]")));

        Assert.assertTrue(reviewPage.reviewError().getText().contains("Review Text must be between 25 and 1000 characters"));
    }

    // Test Cases 5
    @Test(priority = 29)
    public void validReview() {
        addProductToCart();

        driver.navigate().to("https://awesomeqa.com/ui/index.php?route=product/product&path=24&product_id=40");
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='#tab-review']")));
        reviewPage.openReviewsTab();
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea")));
        reviewPage.enterName("Mahmoud");
        reviewPage.enterReview("This phone is very good and I like it");
        reviewPage.clickRatingFive();
        reviewPage.clickContinue();

        new WebDriverWait(driver, Duration.ofSeconds(20)).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'alert-success')]")));

        Assert.assertTrue(reviewPage.reviewSuccess().getText().contains("Thank you for your review"));
    }

    // Used by El-Atrebi's tests: add a product, then open the cart
    private void addProductToCart() {
        driver.get("https://awesomeqa.com/ui/index.php?route=product/product&path=24&product_id=40");
        couponPage.waitForAddToCart();
        couponPage.clickAddToCart();
        couponPage.waitForSuccessAlert();
        driver.get("https://awesomeqa.com/ui/index.php?route=checkout/cart");
        couponPage.waitForCouponHeader();
    }
}
