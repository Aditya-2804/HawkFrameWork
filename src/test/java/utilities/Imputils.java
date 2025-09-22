package utilities;

import java.io.FileReader;
import java.util.Properties;

public class Imputils {



    public String GetBrowserPropertyfie() throws Exception{
        FileReader fileReader = new FileReader(System.getProperty("user.dir")+"\\src\\test\\resources\\configFiles\\config.properties");
        Properties properties = new Properties();
        properties.load(fileReader);
        return properties.getProperty("Browser");
    }
    public String GetOrangeURLPropertyfie() throws Exception{
        FileReader fileReader = new FileReader(System.getProperty("user.dir")+"\\src\\test\\resources\\configFiles\\config.properties");
        Properties properties = new Properties();
        properties.load(fileReader);
        return properties.getProperty("URLOracnge");
    }
    public String GetURLPagesPropertyfie() throws Exception{
        FileReader fileReader = new FileReader(System.getProperty("user.dir")+"\\src\\test\\resources\\configFiles\\config.properties");
        Properties properties = new Properties();
        properties.load(fileReader);
        return properties.getProperty("URLPages");
    }
    public String URLTestPages() throws Exception{
        FileReader fileReader = new FileReader(System.getProperty("user.dir")+"\\src\\test\\resources\\configFiles\\config.properties");
        Properties properties = new Properties();
        properties.load(fileReader);
        return properties.getProperty("URLTestPages");
    }

    public String getUsername() throws Exception{
        FileReader fileReader = new FileReader(System.getProperty("user.dir")+"\\src\\test\\resources\\configFiles\\config.properties");
        Properties properties = new Properties();
        properties.load(fileReader);
        return properties.getProperty("UserName");
    }
    public String getpassword() throws Exception{
        FileReader fileReader = new FileReader(System.getProperty("user.dir")+"\\src\\test\\resources\\configFiles\\config.properties");
        Properties properties = new Properties();
        properties.load(fileReader);
        return properties.getProperty("password");
    }
}
