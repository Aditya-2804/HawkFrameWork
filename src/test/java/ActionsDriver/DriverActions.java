package ActionsDriver;

import base.BasicTests;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public  class DriverActions extends BasicTests {


    public static void ScrollToTheVisibiltyofElement(WebDriver driver, WebElement element){
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("arguments[0].scrollIntoView();",element);
    }

    public static void waitforseconds(int seconds) throws Exception{
        Thread.sleep(seconds * 1000L);
    }
}
