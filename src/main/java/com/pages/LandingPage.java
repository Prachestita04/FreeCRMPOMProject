package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class LandingPage {

    private WebDriver driver;
    private By totalTabs = By.xpath("//div[@class='menu-item-wrapper']/a/span");

    public LandingPage(WebDriver driver){
        this.driver = driver;
    }

    public String getLandingPageTitle(){
        return driver.getTitle();
    }

    public Integer getTabsTotalCount(){
        return driver.findElements(totalTabs).size();
    }

    public List<String> getTabsList(){
        List<WebElement> tabsName = driver.findElements(totalTabs);
        List<String> tabsList = new ArrayList<>();

        for (WebElement eachTab:tabsName){
            String tabText = eachTab.getText();
            System.out.println(tabText);
            tabsList.add(tabText);
        }

        return tabsList;
    }
}
