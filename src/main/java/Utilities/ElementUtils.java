
package Utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchWindowException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ElementUtils {

    private WebDriver driver;
    private WebDriverWait wait;

    public ElementUtils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(Constants.EXPLICIT_WAIT));
    }

    // ================= Wait =================

    public boolean waitForInvisibility(By locator) {
        return wait.until(
                ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {
        return wait.until(
                ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement waitForPresence(By locator) {
        return wait.until(
                ExpectedConditions.presenceOfElementLocated(locator));
    }

    public boolean waitForText(By locator, String text) {
        return wait.until(
                ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    // ================= Actions =================

    public void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public void sendKeys(By locator, String value) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(value);
    }

    public String getText(By locator) {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }

    public void clear(By locator) {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)).clear();
    }

    public String getAttribute(By locator, String attribute) {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator))
                .getAttribute(attribute);
    }

    public String getDomProperty(By locator, String name) {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator))
                .getDomProperty(name);
    }

    public String getCssValue(By locator, String propertyName) {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator))
                .getCssValue(propertyName);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    // ================= Validation =================

    public boolean isDisplayed(By locator) {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(locator))
                    .isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isEnabled(By locator) {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator))
                .isEnabled();
    }

    public boolean isSelected(By locator) {
        return wait.until(
                ExpectedConditions.presenceOfElementLocated(locator))
                .isSelected();
    }

    public boolean areAllElementsDisplayed(By locator) {
        List<WebElement> elements = driver.findElements(locator);

        if (elements.isEmpty()) {
            return false;
        }

        boolean allDisplayed = true;

        for (int i = 0; i < elements.size(); i++) {
            if (!elements.get(i).isDisplayed()) {
                System.out.println(
                        "Element " + (i + 1) + " is not displayed");
                allDisplayed = false;
            }
        }

        return allDisplayed;
    }

    // ================= Dropdown =================

    public void selectByVisibleText(By locator, String value) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));

        Select select = new Select(element);
        select.selectByVisibleText(value);
    }

    public void selectDropdownByVisibleText(By locator, String value) {
        selectByVisibleText(locator, value);
    }

    public void selectByValue(By locator, String value) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));

        Select select = new Select(element);
        select.selectByValue(value);
    }

    public void selectByIndex(By locator, int index) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));

        Select select = new Select(element);
        select.selectByIndex(index);
    }

    public String getSelectedOptionText(By locator) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));

        Select select = new Select(element);

        return select.getFirstSelectedOption().getText().trim();
    }

    // ================= Window Handling =================

    public String getCurrentWindowHandle() {
        return driver.getWindowHandle();
    }

    public Set<String> getAllWindowHandles() {
        return driver.getWindowHandles();
    }

    public void switchToWindow(String windowHandle) {
        driver.switchTo().window(windowHandle);
    }

    public void switchToNewWindow() {
        String parentWindow = driver.getWindowHandle();

        wait.until(d -> d.getWindowHandles().size() > 1);

        for (String window : driver.getWindowHandles()) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                return;
            }
        }
    }

    public void switchToParentWindow(String parentWindow) {
        driver.switchTo().window(parentWindow);
    }

    public void closeCurrentWindow() {
        driver.close();
    }

    public void closeAllWindows() {
        driver.quit();
    }

    public int getWindowCount() {
        return driver.getWindowHandles().size();
    }

    public void switchToWindowByTitle(String title) {
        for (String window : driver.getWindowHandles()) {
            driver.switchTo().window(window);

            if (driver.getTitle().equals(title)) {
                return;
            }
        }

        throw new NoSuchWindowException(
                "Window with title not found: " + title);
    }

    public void maximizeWindow() {
        driver.manage().window().maximize();
    }

    public void minimizeWindow() {
        driver.manage().window().minimize();
    }

    public void setWindowSize(int width, int height) {
        driver.manage().window().setSize(new Dimension(width, height));
    }

    // ================= Alert =================

    public void acceptAlert() {
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }

    public void dismissAlert() {
        wait.until(ExpectedConditions.alertIsPresent()).dismiss();
    }

    public String getAlertText() {
        return wait.until(ExpectedConditions.alertIsPresent()).getText();
    }

    public void sendKeysToAlert(String value) {
        wait.until(ExpectedConditions.alertIsPresent()).sendKeys(value);
    }

    public boolean isAlertPresent() {
        try {
            wait.until(ExpectedConditions.alertIsPresent());
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    // ================= JavaScript =================

    public void scrollToElement(By locator) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", element);
    }

    public void jsClick(By locator) {
        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(locator));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", element);
    }

    // ================= Mouse Actions =================

    public void hover(By locator) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));

        new Actions(driver).moveToElement(element).perform();
    }

    public void doubleClick(By locator) {
        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(locator));

        new Actions(driver).doubleClick(element).perform();
    }

    public void rightClick(By locator) {
        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(locator));

        new Actions(driver).contextClick(element).perform();
    }

    // ================= Checkbox =================

    public void selectCheckbox(By locator) {
        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(locator));

        if (!element.isSelected()) {
            element.click();
        }
    }

    public void deselectCheckbox(By locator) {
        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(locator));

        if (element.isSelected()) {
            element.click();
        }
    }

    // ================= Screenshot =================

    public static String takeScreenshot(
            WebDriver driver, String screenshotName) {

        String timeStamp = new SimpleDateFormat(
                "yyyyMMdd_HHmmss").format(new Date());

        File directory = new File(
                System.getProperty("user.dir") + "/screenshots");

        if (!directory.exists()) {
            directory.mkdirs();
        }

        String filePath = directory.getAbsolutePath()
                + File.separator
                + screenshotName + "_" + timeStamp + ".png";

        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        File destination = new File(filePath);

        try {
            FileUtils.copyFile(source, destination);
        } catch (IOException e) {
            throw new RuntimeException(
                    "Failed to save screenshot", e);
        }

        return filePath;
    }

    // ================= Upload & Download =================

    public void uploadFileWithWait(By locator, String filePath) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));

        element.sendKeys(filePath);
    }

    public String getDownloadedFilePath(String fileName) {
        return System.getProperty("user.home")
                + File.separator + "Downloads"
                + File.separator + fileName;
    }

    public boolean isFileDownloaded(String fileName) {
        File file = new File(getDownloadedFilePath(fileName));
        return file.exists();
    }

    public boolean waitForFileDownload(String fileName, int timeout) {
        WebDriverWait downloadWait = new WebDriverWait(
                driver, Duration.ofSeconds(timeout));

        return downloadWait.until(d -> {
            File file = new File(getDownloadedFilePath(fileName));
            File tempFile = new File(
                    getDownloadedFilePath(fileName) + ".crdownload");

            return file.exists() && !tempFile.exists();
        });
    }

    public long getDownloadedFileSize(String fileName) {
        File file = new File(getDownloadedFilePath(fileName));

        if (!file.exists()) {
            throw new RuntimeException(
                    "Downloaded file not found: " + fileName);
        }

        return file.length();
    }

    public boolean deleteDownloadedFile(String fileName) {
        File file = new File(getDownloadedFilePath(fileName));
        return file.exists() && file.delete();
    }
}
