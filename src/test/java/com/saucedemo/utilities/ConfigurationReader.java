package com.saucedemo.utilities;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigurationReader {
    private  static final Properties properties = new Properties();

    static{
        try (InputStream inputStream = ConfigurationReader.class.getClassLoader().getResourceAsStream("configuration.properties")){

            if (inputStream==null){
                throw new RuntimeException("configuration.properties not found on classpath !");
            }
            properties.load(inputStream);
            }

         catch (IOException e) {
            throw new RuntimeException("configuration.properties does not load",e);
        }
    }

    public  static String getProperty(String keyword){
        return properties.getProperty(keyword);

    }
}
