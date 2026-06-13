package com.saucedemo.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class CartPage extends BasePage{


  @FindBy (xpath = "//button[text()='Remove']")
  private WebElement removeButton;
  @FindBy (id = "checkout")
  private WebElement checkoutButton;
  @FindBy (id = "finish")
  private WebElement finishButton;
  @FindBy (className = "complete-header")
  private WebElement completeCheckoutHeader;
  @FindBy (id = "continue")
  private WebElement continueButton;
  @FindBy (id = "first-name")
  private WebElement firstnameWE;
  @FindBy (id = "last-name")
  private WebElement lastnameWE;
  @FindBy (id = "postal-code")
  private WebElement zipCodeWE;


    public void clickRemoveButton(){
        click(removeButton);
    }
    public void clickCheckoutButton() {
        click(checkoutButton);
     }
    public void clickFinishButton(){
        click(finishButton);
    }
    public boolean checkoutIsComplete(){
        return completeCheckoutHeader.isDisplayed();
    }
    public void enterInfoForCheckout(String firstname,String lastname,String zipCode){
       sendKeys(firstnameWE,firstname);
       sendKeys(lastnameWE,lastname);
       sendKeys(zipCodeWE,zipCode);
    }
    public void clickContinueButton(){
        click(continueButton);
    }








}
