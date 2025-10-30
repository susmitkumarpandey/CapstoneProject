package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private Properties prop;

    public ConfigReader(String filePath) throws IOException {
        prop = new Properties();
        FileInputStream fis = new FileInputStream(filePath);
        prop.load(fis);
    }

    public String getProperty(String key) {
        return prop.getProperty(key);
    }
}
