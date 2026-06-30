package utils;

/**
 * Holds shared test data/config constants used across test classes.
 * Kept simple here; could be extended to read from a properties/YAML
 * file for environment-specific runs (dev/staging).
 */
public class TestConfig {

    public static final String BASE_URL = "https://www.saucedemo.com";

    public static final String VALID_USERNAME = "standard_user";
    public static final String VALID_PASSWORD = "secret_sauce";
    public static final String LOCKED_OUT_USERNAME = "locked_out_user";
    public static final String INVALID_PASSWORD = "wrong_password";

    // Browser to run against - overridden via -Dbrowser=firefox at runtime
    public static String getBrowser() {
        return System.getProperty("browser", "chrome");
    }
}
