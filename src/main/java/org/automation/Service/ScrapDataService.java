package org.automation.Service;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ScrapDataService {

    public List<String> dataScrapRepo() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");  // Run in headless mode
        options.addArguments("--disable-gpu"); // Recommended for headless on Windows
        options.addArguments("--no-sandbox"); // Optional but sometimes helps

        WebDriver driver = new ChromeDriver(options);
        driver.get("https://fr.wikipedia.org/wiki/Wikip%C3%A9dia:Accueil_principal");

        List<WebElement> data = driver.findElements(By.xpath("//div[@class='accueil_2017_cadre']//p"));
        List<String> paragraphs = new ArrayList<>();

        for (WebElement element : data) {
            String text = element.getText().trim();
            if (!text.isEmpty()) {
                paragraphs.add(text);
            }
        }

        driver.quit();
        return paragraphs;
    }
    }

