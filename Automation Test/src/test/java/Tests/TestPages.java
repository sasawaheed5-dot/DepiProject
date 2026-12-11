package Tests;

import Pages.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Random;

// Every test follows the same sequence: 1. Open  2. Action  3. Verify
public class TestPages {

    // 1. Variables
    private static final String EMAIL = "sasawaheed5@gmail.com";
    private static final String PASSWORD = "New12345MRm@";
    private static final String HTC = "HTC Touch HD";
    private static final String PALM = "Palm Treo Pro";

    private WebDriver driver;

    // 2. Pages
    private ARegistration_Functionality registration;
    private BLoginFunctionality loginPage;
    private CForgetpasswordFunctionality forgetPassword;
    private DChangePassword changePassword;
    private ENewsletterSubscription newsletter;
    private FContactUs contactUs;
    private GEditAccount editAccount;
    private RegisterPage registerPage;
    private SearchPage searchPage;
    private CurrencyPage currencyPage;
    private CategoriesPage categoriesPage;
    private InformationPage informationPage;
    private BrandsPage brandsPage;
    private TC10AddItemsToCompareList tc10;
    private TC11AddItemToCart tc11;
    private TC12CreateOrder tc12;
    private MO01RemoveFromCompare mo01;
    private MO02UpdateCartQuantity mo02;
    private MO03RemoveFromCart mo03;
    private MO04CheckoutWithoutTerms mo04;
    private ACouponCodePage couponPage;
    private BGiftCertificatePage giftPage;
    private CEstimateShippingPage shippingPage;
    private DReviewPage reviewPage;

    // 3. Setup & Teardown
    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();

        registration = new ARegistration_Functionality(driver);
        loginPage = new BLoginFunctionality(driver);
        forgetPassword = new CForgetpasswordFunctionality(driver);
        changePassword = new DChangePassword(driver);
        newsletter = new ENewsletterSubscription(driver);
        contactUs = new FContactUs(driver);
        editAccount = new GEditAccount(driver);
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
    public void tearDown() throws InterruptedException {
        Thread.sleep(2000); // to see the final result before closing
        driver.quit();
    }

    // 4. Test Cases

    // ==================== Mostafa ====================

    @Test(priority = 1)
    public void ValidRegistration() {
        // 1. Open
        registration.open();

        // 2. Action
        registration.register("Mostafa", "Waheed", "Mostafa" + System.currentTimeMillis() + "@gmail.com",
                "01023266230", "Password123", "Password123");

        // 3. Verify
        Assert.assertTrue(registration.isRegistered(), "Registration failed");
    }

    @Test(priority = 2)
    public void InValidRegistration() {
        // 1. Open
        registration.open();

        // 2. Action
        registration.register("Mostafa", "Waheed", "Mostafa" + System.currentTimeMillis() + "@gmail.com",
                "", "Password123", "Password123");

        // 3. Verify
        Assert.assertTrue(registration.isErrorDisplayed(), "No error message");
        Assert.assertFalse(registration.isRegistered(), "Registration unexpectedly succeeded");
    }

    @Test(priority = 3)
    public void ValidLogin() {
        // 1. Open
        loginPage.open();

        // 2. Action
        loginPage.login(EMAIL, PASSWORD);

        // 3. Verify
        Assert.assertTrue(loginPage.isLoggedIn(), "Login failed");
    }

    @Test(priority = 4)
    public void InValidLogin() {
        // 1. Open
        loginPage.open();

        // 2. Action
        loginPage.login("invalid" + System.currentTimeMillis() + "@gmail.com", PASSWORD);

        // 3. Verify
        Assert.assertTrue(loginPage.isErrorDisplayed(), "No error message");
        Assert.assertTrue(loginPage.isOnLoginPage(), "Login unexpectedly succeeded");
    }

    @Test(priority = 5)
    public void Forgetpassword() {
        // 1. Open
        forgetPassword.open();

        // 2. Action
        forgetPassword.requestReset(EMAIL);

        // 3. Verify
        Assert.assertTrue(forgetPassword.isSuccessDisplayed(), "Forget password failed");
    }

    @Test(priority = 6)
    public void ChangePassword() {
        // 1. Open
        loginAsExistingUser();
        changePassword.open();

        // 2. Action
        changePassword.changePassword(PASSWORD, PASSWORD);

        // 3. Verify
        Assert.assertTrue(changePassword.isSuccessDisplayed(), "Change password failed");
    }

    @Test(priority = 7)
    public void NewsletterSubscriptionYes() {
        // 1. Open
        loginAsExistingUser();
        newsletter.open();

        // 2. Action
        newsletter.subscribe(true);

        // 3. Verify
        Assert.assertTrue(newsletter.isSuccessDisplayed(), "Newsletter update failed");
    }

    @Test(priority = 8)
    public void NewsletterSubscriptionNo() {
        // 1. Open
        loginAsExistingUser();
        newsletter.open();

        // 2. Action
        newsletter.subscribe(false);

        // 3. Verify
        Assert.assertTrue(newsletter.isSuccessDisplayed(), "Newsletter update failed");
    }

    @Test(priority = 9)
    public void ContactUs() {
        // 1. Open
        contactUs.open();

        // 2. Action
        contactUs.sendMessage("Mostafa", EMAIL,
                "Hello, I am interested in your services. Please contact me at your earliest convenience.");

        // 3. Verify
        Assert.assertTrue(contactUs.isSent(), "Contact Us form submission failed");
    }

    @Test(priority = 10)
    public void EditAccount() {
        // 1. Open
        loginAsExistingUser();
        editAccount.open();

        // 2. Action
        editAccount.editAccount("Mostafa", "Waheed", EMAIL, "01023266230");

        // 3. Verify
        Assert.assertTrue(editAccount.isSuccessDisplayed(), "Edit account failed");
    }

    // ==================== Ibra ====================

    @Test(priority = 11)
    public void searchForAnyProduct() {
        // 1. Open
        registerNewUser();
        searchPage.open();

        // 2. Action
        String[] products = {"iPhone", "MacBook", "Canon", "Samsung"};
        String keyword = products[new Random().nextInt(products.length)];
        searchPage.search(keyword);

        // 3. Verify
        Assert.assertTrue(searchPage.getHeading().contains(keyword), "Wrong heading for " + keyword);
        List<String> names = searchPage.getProductNames();
        Assert.assertTrue(names.stream().anyMatch(n -> n.toLowerCase().contains(keyword.toLowerCase())),
                "No result contains " + keyword + " -> " + names);
    }

    @Test(priority = 12)
    public void switchBetweenCurrencies() {
        // 1. Open
        registerNewUser();
        currencyPage.open();
        Assert.assertEquals(currencyPage.getCurrentCurrency(), "$");

        // 2. Action
        currencyPage.switchCurrency("EUR");
        currencyPage.waitForCurrency("\u20AC");

        // 3. Verify
        Assert.assertTrue(currencyPage.getFirstProductPrice().contains("\u20AC"), "Price is not in Euro");

        // Switch back to Dollar
        currencyPage.switchCurrency("USD");
        currencyPage.waitForCurrency("$");
        Assert.assertTrue(currencyPage.getFirstProductPrice().contains("$"), "Price is not in Dollar");
    }

    @Test(priority = 13)
    public void selectMainAndSubCategoriesRandomly() {
        // 1. Open
        registerNewUser();
        categoriesPage.open();

        // 2. Action
        String mainName = categoriesPage.selectRandomMainCategory();

        // 3. Verify
        Assert.assertEquals(categoriesPage.getHeading(), mainName);

        // Sub category
        String subName = categoriesPage.selectRandomSubCategory();
        Assert.assertEquals(categoriesPage.getHeading(), subName);
    }

    @Test(priority = 14)
    public void footerInformationLinksOpenCorrectPages() {
        String[] links = {"About Us", "Delivery Information", "Privacy Policy", "Terms & Conditions"};

        for (String link : links) {
            // 1. Open
            informationPage.open();

            // 2. Action
            informationPage.clickFooterLink(link);

            // 3. Verify
            Assert.assertEquals(informationPage.getHeading(), link);
        }
    }

    @Test(priority = 15)
    public void siteMapPageOpens() {
        // 1. Open
        informationPage.open();

        // 2. Action
        informationPage.clickFooterLink("Site Map");

        // 3. Verify
        Assert.assertEquals(informationPage.getHeading(), "Site Map");
        Assert.assertTrue(informationPage.getContentLinksCount() > 0, "Site Map has no links");
    }

    @Test(priority = 16)
    public void brandsPageOpensRandomBrand() {
        // 1. Open
        brandsPage.open();
        Assert.assertEquals(brandsPage.getHeading(), "Find Your Favorite Brand");

        // 2. Action
        String brandName = brandsPage.selectRandomBrand();

        // 3. Verify
        Assert.assertEquals(brandsPage.getHeading(), brandName);
    }

    @Test(priority = 17)
    public void logoReturnsToHomePage() {
        // 1. Open
        informationPage.open();
        informationPage.clickFooterLink("About Us");
        Assert.assertEquals(informationPage.getHeading(), "About Us");

        // 2. Action
        informationPage.clickLogo();

        // 3. Verify
        Assert.assertTrue(informationPage.isHomePageDisplayed(), "Logo did not return to the home page");
    }

    // ==================== Mohamed ====================

    @Test(priority = 18, description = "TC-10 | Add items to compare list")
    public void tc10_addItemsToCompareList() {
        // 1. Open
        tc10.openProduct(28);

        // 2. Action
        tc10.addToCompare(HTC);
        tc10.openProduct(29);
        tc10.addToCompare(PALM);
        tc10.openComparePage();

        // 3. Verify
        Assert.assertEquals(tc10.getTitle(), "Product Comparison");
        Assert.assertTrue(tc10.isProductInCompare(HTC));
        Assert.assertTrue(tc10.isProductInCompare(PALM));
    }

    @Test(priority = 19, description = "TC-11 | Add item to shopping cart")
    public void tc11_addItemToCart() {
        // 1. Open
        tc11.openProduct(28);
        Assert.assertEquals(tc11.getTitle(), HTC);

        // 2. Action
        tc11.addToCart(HTC);
        tc11.openCart();

        // 3. Verify
        Assert.assertTrue(tc11.getTitle().startsWith("Shopping Cart"));
        Assert.assertEquals(tc11.getQuantity(HTC), "1");
    }

    @Test(priority = 20, description = "TC-12 | Create order using demo cash on delivery")
    public void tc12_createOrder() {
        // 1. Open
        tc12.openProduct(29);
        Assert.assertEquals(tc12.getTitle(), PALM);

        // 2. Action
        tc12.addToCart(PALM);
        tc12.openCart();

        // 3. Verify
        Assert.assertTrue(tc12.getTitle().startsWith("Shopping Cart"));
        Assert.assertEquals(tc12.getQuantity(PALM), "1");

        // Guest checkout
        Assert.assertFalse(tc12.hasCartWarning(), "Cart warning blocks checkout");
        tc12.startGuestCheckout();
        tc12.fillBillingDetails("qa" + System.currentTimeMillis() + "@example.com");
        tc12.chooseShippingMethod();
        tc12.chooseCashOnDelivery(true);
        Assert.assertTrue(tc12.getConfirmationSummary().contains(PALM));
        tc12.confirmOrder();
        Assert.assertTrue(tc12.getTitle().toLowerCase().contains("order has been placed"));
    }

    @Test(priority = 21, description = "MO-01 | Remove product from compare list")
    public void mo01_removeFromCompare() {
        // 1. Open
        mo01.openProduct(28);

        // 2. Action
        mo01.addToCompare(HTC);
        mo01.openProduct(29);
        mo01.addToCompare(PALM);
        mo01.openComparePage();

        // 3. Verify
        Assert.assertEquals(mo01.getTitle(), "Product Comparison");
        Assert.assertTrue(mo01.isProductInCompare(HTC));
        Assert.assertTrue(mo01.isProductInCompare(PALM));

        // Remove
        mo01.removeProduct(28);
        Assert.assertTrue(mo01.isProductRemoved(HTC), "Removed product is still present");
        Assert.assertTrue(mo01.isProductInCompare(PALM), "Other product should remain");
    }

    @Test(priority = 22, description = "MO-02 | Update shopping cart quantity and line total")
    public void mo02_updateCartQuantity() {
        // 1. Open
        mo02.openProduct(28);
        Assert.assertEquals(mo02.getTitle(), HTC);

        // 2. Action
        mo02.addToCart(HTC);
        mo02.openCart();

        // 3. Verify
        Assert.assertTrue(mo02.getTitle().startsWith("Shopping Cart"));
        Assert.assertEquals(mo02.getQuantity(HTC), "1");

        // Update quantity
        double price = mo02.getUnitPrice(HTC);
        mo02.updateQuantity(HTC, 2);
        Assert.assertEquals(mo02.getQuantity(HTC), "2");
        Assert.assertEquals(mo02.getLineTotal(HTC), price * 2, 0.001, "Incorrect line total");
    }

    @Test(priority = 23, description = "MO-03 | Remove product from shopping cart")
    public void mo03_removeFromCart() {
        // 1. Open
        mo03.openProduct(28);
        Assert.assertEquals(mo03.getTitle(), HTC);

        // 2. Action
        mo03.addToCart(HTC);
        mo03.openCart();

        // 3. Verify
        Assert.assertTrue(mo03.getTitle().startsWith("Shopping Cart"));
        Assert.assertEquals(mo03.getQuantity(HTC), "1");

        // Remove
        mo03.removeProduct(HTC);
        Assert.assertTrue(mo03.isCartEmpty());
        Assert.assertTrue(mo03.isProductRemoved(HTC));
    }

    @Test(priority = 24, description = "MO-04 | Checkout without accepting terms and conditions")
    public void mo04_checkoutWithoutTerms() {
        // 1. Open
        mo04.openProduct(29);
        Assert.assertEquals(mo04.getTitle(), PALM);

        // 2. Action
        mo04.addToCart(PALM);
        mo04.openCart();

        // 3. Verify
        Assert.assertTrue(mo04.getTitle().startsWith("Shopping Cart"));
        Assert.assertEquals(mo04.getQuantity(PALM), "1");

        // Guest checkout
        Assert.assertFalse(mo04.hasCartWarning(), "Cart warning blocks checkout");
        mo04.startGuestCheckout();
        mo04.fillBillingDetails("qa" + System.currentTimeMillis() + "@example.com");
        mo04.chooseShippingMethod();
        mo04.chooseCashOnDelivery(false);
        Assert.assertTrue(mo04.getTermsWarning().toLowerCase().contains("agree"), "Expected terms warning");
        Assert.assertTrue(mo04.isConfirmBlocked(), "Order confirmation should be blocked");
    }

    // ==================== El-Atrebi ====================

    @Test(priority = 25)
    public void invalidCoupon() {
        // 1. Open
        addProductToCart();
        couponPage.open();

        // 2. Action
        couponPage.applyCoupon("abc123");

        // 3. Verify
        Assert.assertTrue(couponPage.getCouponError().contains("Coupon is either invalid"));
    }

    @Test(priority = 26)
    public void invalidGiftCertificate() {
        // 1. Open
        addProductToCart();
        giftPage.open();

        // 2. Action
        giftPage.applyVoucher("abc123");

        // 3. Verify
        Assert.assertTrue(giftPage.getVoucherError().contains("Gift Certificate is either invalid"));
    }

    @Test(priority = 27)
    public void estimateShipping() {
        // 1. Open
        addProductToCart();
        shippingPage.open();

        // 2. Action
        shippingPage.getQuotes("35631");
        shippingPage.applyFlatRate();

        // 3. Verify
        Assert.assertTrue(shippingPage.getSuccessMessage().contains("shipping estimate has been applied"));
    }

    @Test(priority = 28)
    public void invalidReview() {
        // 1. Open
        addProductToCart();
        reviewPage.open();

        // 2. Action
        reviewPage.openReviewsTab();
        reviewPage.submitReview("Mahmoud", "");

        // 3. Verify
        Assert.assertTrue(reviewPage.getErrorMessage().contains("Review Text must be between 25 and 1000 characters"));
    }

    @Test(priority = 29)
    public void validReview() {
        // 1. Open
        addProductToCart();
        reviewPage.open();

        // 2. Action
        reviewPage.openReviewsTab();
        reviewPage.submitReview("Mahmoud", "This phone is very good and I like it");

        // 3. Verify
        Assert.assertTrue(reviewPage.getSuccessMessage().contains("Thank you for your review"));
    }

    // 5. Helpers
    private void loginAsExistingUser() {
        loginPage.open();
        loginPage.login(EMAIL, PASSWORD);
        Assert.assertTrue(loginPage.isLoggedIn(), "Login failed");
    }

    private void registerNewUser() {
        registerPage.open();
        registerPage.register("Ibra", "Test", "test" + System.currentTimeMillis() + "@example.com",
                "01000000000", "Test@12345");
        Assert.assertEquals(registerPage.getSuccessMessage(), "Your Account Has Been Created!");
    }

    private void addProductToCart() {
        couponPage.openProduct();
        couponPage.addToCart();
    }
}
