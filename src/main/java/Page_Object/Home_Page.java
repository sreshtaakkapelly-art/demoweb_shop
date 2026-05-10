package Page_Object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.Base_page;

public class Home_Page extends Base_page {

    // ✅ Constructor
    public Home_Page(WebDriver driver) {
        super(driver);
    }

    // ---------- Locators ----------

    @FindBy(linkText = "Register")
    private WebElement register_linkElement;

    @FindBy(linkText = "Log in")
    private WebElement login_linkElement;

    @FindBy(linkText = "Shopping cart")
    private WebElement shoppingcart_linkElement;

    @FindBy(linkText = "Wishlist")
    private WebElement wishlist_linkElement;

    @FindBy(id = "small-searchterms")
    private WebElement searchTextBox;

    @FindBy(xpath = "//input[@type='submit']")
    private WebElement submitButton;

    @FindBy(linkText = "Computers")
    private WebElement computers_linkElement;

    // ---------- Action Methods ----------

    public void clickOnRegister() {
        click(register_linkElement);
    }

    public void clickOnLogin() {
        click(login_linkElement);
    }

    public void clickOnShoppingCart() {
        click(shoppingcart_linkElement);
    }

    public void clickOnWishlist() {
        click(wishlist_linkElement);
    }

    public void clickOnComputers() {
        click(computers_linkElement);
    }

    public void searchProduct(String product) {
        type(searchTextBox, product);
        click(submitButton);
    }

    // ---------- Validation ----------

    public boolean validateTitleContains(String expectedText) {
        return driver.getTitle().contains(expectedText);
    }
}
