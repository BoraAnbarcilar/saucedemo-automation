package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class InventoryPage extends BasePage {

    @FindBy (css = "select[class='product_sort_container']")
    private WebElement sortingDropdown;
    @FindBy (css = ".inventory_item_name")
    private List<WebElement> itemTitlesWE;
    @FindBy (css = ".inventory_item_price")
    private List<WebElement> itemPricesWE;
    @FindBy(className ="shopping_cart_badge")
    private WebElement cartCountIcon;
    @FindBy(className ="social_twitter")
    private WebElement twitterButton;
    @FindBy(className ="social_facebook")
    private WebElement facebookButton;
    @FindBy(className ="social_linkedin")
    private WebElement linkedinButton;
    @FindBy(className = "shopping_cart_link")
    private  WebElement cartButton ;


    private final By addToCartButtonsLoc = By.xpath("//button[text()='Add to cart']");
    private final By removeButtonsLoc = By.xpath("//button[text()='Remove']");

    private int clickCount = 0;

    public void selectSortingOption (String sortingOption){
        Select select  = new Select(sortingDropdown);
        select.selectByVisibleText(sortingOption);
    }

    public List<String>getAllTitles (){
        List<String> itemTitles = new ArrayList<>();
        for (WebElement item : itemTitlesWE){
            itemTitles.add(item.getText());
        }
        return itemTitles;
    }

    public List<Double> getAllPrices() {
       List<Double> itemPrices =new ArrayList<>();
       for (WebElement item : itemPricesWE){
           String priceText = item.getText().replace("$","");
           itemPrices.add(Double.parseDouble(priceText));
       }
       return itemPrices;
    }

    public boolean areProductsSortedByName(String sortingType) {
        List<String> actualList = getAllTitles();
        List<String> expectedList = new ArrayList<>(actualList);

         if(sortingType.equals("Name A-Z")){
             Collections.sort(expectedList);
         }
         else if (sortingType.equals("Name Z-A")){
             Collections.sort(expectedList,Collections.reverseOrder());
         }
         return actualList.equals(expectedList);
    }

    public  boolean areProductsSortedByPrice(String sortingType){
        List<Double> actualList = getAllPrices();
        List<Double> expectedList = new ArrayList<>(actualList);

        if (sortingType.equals("Price Low")){
            Collections.sort(expectedList);
        }
        else if (sortingType.equals("Price High")){
            Collections.sort(expectedList,Collections.reverseOrder());
        }
        return actualList.equals(expectedList);
    }

    public  boolean cartCountIconIsDisplayed(){
        return cartCountIcon.isDisplayed();
    }

    public int clickAddButtons(){
        clickCount = 0;
        int totalAddButtonCount = driver.findElements(addToCartButtonsLoc).size();
        for (int i = 0; i < totalAddButtonCount; i++ ){
            clickBy(addToCartButtonsLoc);
            clickCount++;
        }return clickCount;
    }

    public void clickRemoveButtons() {
        while (!driver.findElements(removeButtonsLoc).isEmpty()) {
            clickBy(removeButtonsLoc);}
    }

    public boolean addedProductCountInCart(){
        String expectedCartCount = Integer.toString(clickCount);
        String actualCartCount = getText(cartCountIcon);
        return actualCartCount.equals(expectedCartCount);}

    public boolean isCartIconDisappeared(){
        return isDisappeared(cartCountIcon);
    }

    public void scrollDownPage(){
        js.executeScript("window.scrollTo(0,document.body.scrollHeight);");
   }

    public void clickSocialButtons(String socialButtonType){

        switch (socialButtonType.toLowerCase()){
            case "twitter"  -> click(twitterButton);
            case "facebook" -> click(facebookButton);
            case "linkedin" -> click(linkedinButton);
            default -> throw new IllegalArgumentException("error: undefined button type "+socialButtonType);
        }
   }

    public boolean isSocialPageLoaded(String socialLinkPage){

       List<String> pages = new ArrayList<>(driver.getWindowHandles());
       driver.switchTo().window(pages.get(1));
       boolean isLoaded = wait.until(ExpectedConditions.urlContains(socialLinkPage));
       driver.close();
       driver.switchTo().window(pages.get(0));
       return isLoaded;
   }

    public void clickCartButton(){
        click(cartButton);
   }

    public void addProductForCart(){
        click(wait.until(ExpectedConditions.elementToBeClickable(addToCartButtonsLoc)));
   }


}
