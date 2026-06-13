package com.saucedemo.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class LoginPage extends BasePage {


    @FindBy(id="user-name")
    private WebElement usernameWE;
    @FindBy(id = "password")
    private WebElement passwordWE;
    @FindBy(id = "login-button")
    private WebElement loginButton;
    @FindBy(css = "h3[data-test]")
    private WebElement messageWE;

    public void fillUsername(String username){
         sendKeys(usernameWE,username);
    }
    public void fillPassword(String password){
         sendKeys(passwordWE,password);
    }
    public void clickLoginButton(){
         click(loginButton);
    }
    public String getErrorMessageText(){
           return getText(messageWE);
    }















}
