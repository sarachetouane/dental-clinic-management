package ma.dentalTech.configuration;

import java.util.Properties;

public class DatabaseConfig {
    
    private static final String URL = "jdbc:mysql://localhost:3306/dentaltech_db";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    
    public static void displayConfiguration() {
        System.out.println("=== Configuration de la base de données ===");
        System.out.println("URL: " + URL);
        System.out.println("Driver: " + DRIVER);
        System.out.println("=====================================");
    }
    
    public static Properties getProperties() {
        Properties props = new Properties();
        props.setProperty("url", URL);
        props.setProperty("user", USER);
        props.setProperty("password", PASSWORD);
        props.setProperty("driver", DRIVER);
        return props;
    }
    
    public static String getUrl() {
        return URL;
    }
    
    public static String getUser() {
        return USER;
    }
    
    public static String getPassword() {
        return PASSWORD;
    }
    
    public static String getDriver() {
        return DRIVER;
    }
}