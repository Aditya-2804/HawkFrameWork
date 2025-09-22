package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.BeforeSuite;
import utilities.Imputils;


public class BasicTests {

    public static WebDriver driver;
    public static Imputils imputils = new Imputils();

    private static Logger logger = LogManager.getLogger(BasicTests.class);
    public void LaunchBrowser() throws Exception{

        WebDriverManager.edgedriver().setup();
        System.out.println("Set up for Tests ");
        if (driver==null){
            switch (imputils.GetBrowserPropertyfie()) {
                case "Chrome" -> {
                    WebDriverManager.chromedriver().setup();
                    driver = new ChromeDriver();
                }
                case "Edge" -> {
                    WebDriverManager.edgedriver().setup();
                    driver = new EdgeDriver();
                }
                case "Firefox" -> {
                    WebDriverManager.firefoxdriver().setup();
                    driver = new SafariDriver();
                }
                case "safari" -> {
                    WebDriverManager.edgedriver().setup();
                    driver = new InternetExplorerDriver();
                }
            }
        }

        driver. get(imputils.GetOrangeURLPropertyfie());
        driver.manage().window().maximize();

    }

    @BeforeSuite
    public void BeforeSuite(){
//        DOMConfigurator.configure("log4j2.xml");
    }
    public void CloseBrowser(){

        driver.quit();
        System.out.println("Tear Down Successfully");
    }

}
