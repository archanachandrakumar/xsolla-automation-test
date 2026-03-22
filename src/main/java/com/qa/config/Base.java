package com.qa.config;

import org.aeonbits.owner.ConfigFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class Base {
    public static WebDriver driver;
    public static Properties prop;
    public static final String DOWNLOAD_PATH=System.getProperty("user.dir") + "downloads";
    public static final String DRIVER_PATH=System.getProperty("user.dir");

    public static String regex="\\r?\\n";
    public static EnvironmentConfig config;

    public static void initialization() {
        config= ConfigFactory.create(EnvironmentConfig.class);
        Boolean runLocalFlag=config.run_local();
        if (config.operating_system().contains("windows")) {
            System.setProperty("webdriver.chrome.driver", DRIVER_PATH + "\\chromedriver.exe");
        } else {
            System.setProperty("webdriver.chrome.driver", DRIVER_PATH + "/chromedriver");
        }
        ChromeOptions options=new ChromeOptions();
//        options.setBinary(DOWNLOAD_PATH + "\\chrome-win32\\chrome.exe");
        Map< String, Object > chromePref=new HashMap<>();
        chromePref.put("download.default_directory", DOWNLOAD_PATH);
        options.setExperimentalOption("prefs", chromePref);
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-gpu");
        if (!runLocalFlag) {
            options.addArguments("--headless=new");
        }
        driver=new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get(config.url());
        File directory=new File(DOWNLOAD_PATH);
        if (!directory.exists()) {
            directory.mkdir();
        }
    }
}