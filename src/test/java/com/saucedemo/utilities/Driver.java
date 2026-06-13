package com.saucedemo.utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.HashMap;
import java.util.Map;

public class Driver {

    private Driver() {}
    private static final ThreadLocal<WebDriver> driverPool = new ThreadLocal<>();

    public static WebDriver getDriver(){
        if (driverPool.get()==null){
            String browserType = ConfigurationReader.getProperty("browser");
            if (browserType==null){browserType = "chrome";}

            switch (browserType.toLowerCase()){
                case "chrome":
                    ChromeOptions opt = new ChromeOptions();
                    opt.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
                    opt.setExperimentalOption("useAutomationExtension", false);
                    opt.addArguments("--disable-blink-features=AutomationControlled");

                    Map<String, Object> prefs = new HashMap<>();
                    prefs.put("credentials_enable_service", false);
                    prefs.put("profile.password_manager_enabled", false);
                    prefs.put("profile.password_manager_leak_detection", false);
                    opt.setExperimentalOption("prefs", prefs);
                    if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
                        opt.addArguments("--headless=new", "--no-sandbox",
                                "--disable-dev-shm-usage", "--window-size=1920,1080");
                    }
                    driverPool.set(new ChromeDriver(opt));
                    break;
                case "firefox":
                    driverPool.set(new FirefoxDriver());
                    break;
                case "edge":
                    driverPool.set(new EdgeDriver());
                    break;
                default:
                    throw new RuntimeException("unsupported browser type: "+browserType);
            }
            driverPool.get().manage().window().maximize();
        }
        return driverPool.get();
    }
    public static void closeDriver(){
        if (driverPool.get()!=null){
            driverPool.get().quit();
            driverPool.remove();
        }
    }

}
