// java
package com.neeerajsahu14.testbrawser;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class FirefoxTest {

    @Test
    public void checkDriver() {
        // Prefer env var if set: export FIREFOX_BINARY=$(readlink -f /snap/firefox/current/usr/lib/firefox/firefox)
        String firefoxBinary = System.getenv("FIREFOX_BINARY");
        System.out.println(firefoxBinary);
        FirefoxOptions options = new FirefoxOptions();
        if (firefoxBinary != null && !firefoxBinary.isEmpty()) {
            options.setBinary(firefoxBinary);
        }
        WebDriver driver = new FirefoxDriver(options);
        try {
            driver.get("https://www.google.com");
        } finally {
            driver.quit();
        }
    }
}
