package edu.wgu.d387_sample_code.rest;

import org.springframework.core.io.ClassPathResource;

import java.io.InputStream;
import java.util.Properties;

public class WelcomeResource {
    public static String getWelcomeResource(String locale){
        final String LOCALE_PROPERTIES = "welcome_" + locale + ".properties";
        Properties properties=new Properties();
        try {
            InputStream stream = new ClassPathResource(LOCALE_PROPERTIES).getInputStream();
            properties.load(stream);
            return properties.getProperty("welcome");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "Error: Could not retrieve " + LOCALE_PROPERTIES;
    }
}
