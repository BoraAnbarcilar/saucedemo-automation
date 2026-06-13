package com.saucedemo.step_definitions;

import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utilities.ConfigurationReader;
import com.saucedemo.utilities.Driver;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;



public class StepDefinitions {
    LoginPage loginPage = new LoginPage();
    InventoryPage inventoryPage = new InventoryPage();
    CartPage cartPage = new CartPage();


    @Given("user navigates to login page")
    public void user_navigates_to_login_page() {
        Driver.getDriver().get(ConfigurationReader.getProperty("url"));
    }

    @When("user enters username {string} as username")
    public void user_enters_username_as_username(String username) {
        loginPage.fillUsername(username);
    }

    @And("user enters password {string} as password")
    public void user_enters_password_as_password(String password) {
        loginPage.fillPassword(password);
    }

    @And("user clicks to the {string} button")
    public void user_clicks_to_the_x_button(String buttonType) {

        switch (buttonType.toLowerCase()) {
            case "login"    -> loginPage.clickLoginButton();
            case "cart"     -> inventoryPage.clickCartButton();
            case "checkout" -> cartPage.clickCheckoutButton();
            case "continue" -> cartPage.clickContinueButton();
            case "finish"   -> cartPage.clickFinishButton();
            default         -> throw new IllegalArgumentException("error: undefined button type "+buttonType);
        }
    }

    @Then("user logs in unsuccessfully and receives an error {string}")
    public void userLogsInUnsuccessfullyAndReceivesAnError(String message) {
        Assert.assertTrue(loginPage.getErrorMessageText().contains(message),"error: error message not found!");
    }

    @Then("user successfully navigates to {string} page")
    public void userSuccessfullyNavigatesToPage(String expectedHtml) {
        Assert.assertTrue(Driver.getDriver().getCurrentUrl().contains(expectedHtml),"error: target Page not founded");
    }

    @When("user selects sorting option {string} from the dropdown")
    public void user_selects_sorting_option_from_the_dropdown(String sortingOption) {
      inventoryPage.selectSortingOption(sortingOption);
    }

    @Then("the products should be sorted correctly by {string}")
    public void the_products_should_be_sorted_correctly_by(String sortingType) {
       boolean isSorted = false;
      if (sortingType.contains("Name")){
         isSorted =  inventoryPage.areProductsSortedByName(sortingType);
      }
      else if (sortingType.contains("Price")){
          isSorted = inventoryPage.areProductsSortedByPrice(sortingType);
      }
      Assert.assertTrue(isSorted,"products are not sorted by "+sortingType);
    }

    @Then("count symbol appears on the cart icon")
    public void countSymbolAppearsOnTheCartIcon() {
        Assert.assertTrue(inventoryPage.cartCountIconIsDisplayed(),"error: cart count icon not found");
    }

    @Then("count symbol disappears on the cart icon")
    public void countSymbolDisappearsOnTheCartIcon() {
        Assert.assertTrue(inventoryPage.isCartIconDisappeared(),"error : count icon is still visible");
    }

    @When("user clicks {string} button for all products")
    public void userClicksButtonForAllProducts(String buttonType) {

     if (buttonType.contains("Add")){

         inventoryPage.clickAddButtons();
     }
    else if (buttonType.contains("Remove")){

        inventoryPage.clickRemoveButtons();
     }

    }

    @And("count icon text equals to added product on cart")
    public void countIconTextEqualsToProductOnCart() {
        Assert.assertTrue(inventoryPage.addedProductCountInCart(),"cart verification failed");
    }

    @When("user scrolls down to the bottom of the page")
    public void userScrollsDownToTheBottomOfThePage() {
        inventoryPage.scrollDownPage();
    }

    @And("user clicks {string} button")
    public void userClicksButton(String socialLink) {
        inventoryPage.clickSocialButtons(socialLink);
    }

    @Then("{string} should be displayed")
    public void shouldBeDisplayed(String page) {
        Assert.assertTrue(inventoryPage.isSocialPageLoaded(page),"error : social page not founded or corrupted ");
    }

    @And("user clicks Add to cart button for product")
    public void userClicksButtonForProduct(){
        inventoryPage.addProductForCart();
    }

    @When("user clicks to the remove button")
    public void userClicksToTheRemoveButton() {
        cartPage.clickRemoveButton();
    }

    @Then("product should be removed")
    public void productShouldBeRemoved() {
        Assert.assertTrue(inventoryPage.isCartIconDisappeared(),"error: cart icon not disappears");
    }

    @And("user enters {string},{string}and {string} as firstname,lastname and zip code")
    public void userEntersAndAsFirstnameLastnameAndZipCode(String firstname, String lastname, String zipCode) {
        cartPage.enterInfoForCheckout(firstname,lastname,zipCode);
    }

    @Then("complete header must be displayed")
    public void completeHeaderMustBeDisplayed() {
      Assert.assertTrue(cartPage.checkoutIsComplete(),"error : complete header not found");
    }
}
