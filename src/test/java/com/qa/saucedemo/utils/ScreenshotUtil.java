package com.qa.saucedemo.utils;

import com.qa.saucedemo.reports.ExtentManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ScreenshotUtil {

    private ScreenshotUtil() {
    }

    /**
     * Saves a PNG next to the HTML report and returns its path relative to the
     * report, so the screenshot shows inside the report on any machine.
     */
    public static String capture(WebDriver driver, String testName) {
        String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String fileName = "screenshots/" + testName + "_" + stamp + ".png";
        try {
            byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Path target = Path.of(ExtentManager.REPORT_DIR, fileName);
            Files.createDirectories(target.getParent());
            Files.write(target, png);
            return fileName;
        } catch (IOException e) {
            throw new IllegalStateException("Could not save screenshot", e);
        }
    }
}
