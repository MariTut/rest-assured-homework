package Homework3.Utils;

import java.io.*;
import java.util.Properties;

public class helper {


    private static final String CONFIG_FILE = "src/main/resources/config.properties";

    public static void saveTokensToProperties(String accessToken, String refreshToken) {
        Properties props = new Properties();
        try (OutputStream output = new FileOutputStream(CONFIG_FILE)) {
            props.setProperty("auth.access_token", accessToken);
            props.setProperty("auth.refresh_token", refreshToken);
            props.store(output, null);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    private static String getProperty(String key) {
        Properties props = new Properties();
        try (InputStream input = new FileInputStream(CONFIG_FILE)) {
            props.load(input);
            return props.getProperty(key);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }


    public static String getAccessToken() {
        return getProperty("auth.access_token");
    }


    public static String getRefreshToken() {
        return getProperty("auth.refresh_token");
    }


}
