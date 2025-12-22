package utils;
import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
    static Properties prop;

    public static String getProperty(String key){
        try{
            prop = new Properties();
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            prop.load(fis);
        }catch (Exception e){
            e.printStackTrace();
        }
        return prop.getProperty(key);
    }
}
