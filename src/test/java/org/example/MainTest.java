package org.example;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URL;
import java.time.Duration;

import static org.example.Software.press;
import static org.example.Software.println;
import static org.example.Software.proceedPrivacyError;
import static org.example.Variables.xpath;
import static org.example.Variables.xpath.MENU_TOTAL;


public class MainTest {
     private AndroidDriver driver;
     
     @BeforeEach
     void setUp() throws Exception {
          DesiredCapabilities caps = new DesiredCapabilities();
          caps.setCapability("platformName", "Android");
          caps.setCapability("deviceName", "emulator-5554");  // From adb devices
          caps.setCapability("platformVersion", "15");      // Emulator Android version
          caps.setCapability("automationName", "UiAutomator2");
          
          caps.setCapability("browserName", "Chrome");
          caps.setCapability("chromedriverAutodownload", true);
          caps.setCapability("acceptInsecureCerts", true);
          
          driver = new AndroidDriver(
                    new URL("http://localhost:4723/"),
                    caps
          );
     }
     
     @Test
     void openWebsiteAndClickLogin() throws Exception {
          WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
       
          
          // Navigate to website
          driver.get(xpath.MAIN_PAGE);
          proceedPrivacyError(driver);
          
          
          
          // Click top menu elements
          for (int menu = 1; menu <= MENU_TOTAL; menu++) {
             
               press(driver, xpath.MENU_LIST_ANDROID);
               press(driver, xpath.TOP_MENU_ELEMENT + "[" + menu + "]");
               try {
                    press(driver, xpath.ALL_ITEMS);
                    press(driver, xpath.RETURN_TO_MENU);
               } catch (Exception e) {
                    println("     skip to press(xpath.ALL_ITEMS) ");
               }
               
                    Thread.sleep(1000);
              
               println(driver.getCurrentUrl() + " " + xpath.TOP_MENU_ELEMENT + "[" + menu + "]");
          }
          
          //Thread.sleep(600000); // Visible pause for QA
          
          println(driver.getTitle());
          println(driver.getCurrentUrl());
          
          
     }
     @AfterEach
     void tearDown() {
          if (driver != null) {
               driver.quit();
          }
     }
     
}
