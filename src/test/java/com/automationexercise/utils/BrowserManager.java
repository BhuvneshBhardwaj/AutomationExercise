package com.automationexercise.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;

import java.io.File;
import java.io.IOException;

public class BrowserManager {

    public static WebDriver doBrowserSetup() throws IOException {
        WebDriver driver = null;
        String name = PropertiesLoader.loadProperty("browser.name");
        if (name.equalsIgnoreCase("Chrome")) {

            String pathExtension = PropertiesLoader.loadProperty("chrome.extension.adblock.path");

            System.setProperty("webdriver.chrome.silentOutput", "true");
            ChromeOptions chromeOptions = new ChromeOptions();
            chromeOptions.addArguments("load-extension=" + pathExtension); //uBlock Origin
            //chromeOptions.addArguments("--headless");
            driver = new ChromeDriver(chromeOptions);

        } else if (name.equalsIgnoreCase("Firefox")) {
            File downloadDirectory = new File(PropertiesLoader.loadProperty("download.folder.path"));
            if (!downloadDirectory.exists() && !downloadDirectory.mkdirs()) {
                throw new IOException("Unable to create download directory: " + downloadDirectory.getAbsolutePath());
            }
            FirefoxProfile profile = new FirefoxProfile();
            profile.setPreference("browser.download.folderList", 2);
            profile.setPreference("browser.download.dir", downloadDirectory.getAbsolutePath());
            profile.setPreference("browser.helperApps.neverAsk.saveToDisk", "text/plain,application/octet-stream");
            profile.setPreference("pdfjs.disabled", true);
            FirefoxOptions firefoxOptions = new FirefoxOptions();
			
			  firefoxOptions.addArguments("--headless");
			  firefoxOptions.addArguments("--private");
			 
            firefoxOptions.setProfile(profile);
            driver = new FirefoxDriver(firefoxOptions);
        }
        return driver;
    }
}
