package conzentus.riskmonitor.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import com.riskmonitor.base.PageBase;
import com.riskmonitor.utils.Constants;

public class LoginPage extends PageBase {

    // Use locators instead of PageFactory WebElement proxies for more reliable waits
    private final By usernameLocator = By.id("username");
    private final By passwordLocator = By.id("password");
    private final By continueButtonLocator = By.xpath("//button[@type=\"submit\"]");

    // Replace with a reliable post-login indicator from your app (logout button, avatar, etc.)
    private final By postLoginIndicator = By.id("logoutBtn");

    // Titles and timeout values are moved to Constants

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Wait until document.readyState == 'complete'. Returns true if ready within timeout.
    private boolean waitForPageLoadComplete(int timeoutSeconds) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            return wait.until(d -> "complete".equals(js.executeScript("return document.readyState")));
        } catch (Exception e) {
            return false;
        }
    }

    // Safely get the page title (may be called after a page-load wait)
    private String getPageTitleSafe() {
        try {
            String t = driver.getTitle();
            return t != null ? t : "";
        } catch (Exception e) {
            return "";
        }
    }

    // Robust login: waits for fields via locator-based helpers
    public void login(String username, String password) {
        // Ensure the page DOM has loaded before interacting (helps avoid waiting when already on dashboard)
        waitForPageLoadComplete(Constants.PAGE_LOAD_LONG);
        // Wait for username input (longer wait for slow-loading login page)
        waitForClickable(usernameLocator, Constants.ELEMENT_WAIT_XLONG).clear();
        waitForClickable(usernameLocator, Constants.ELEMENT_WAIT_XLONG).sendKeys(username);

        waitForClickable(continueButtonLocator, Constants.ELEMENT_WAIT_SHORT).click(); // proceed to password

        // Wait for password input
        waitForClickable(passwordLocator, Constants.ELEMENT_WAIT_LONG).clear();
        waitForClickable(passwordLocator, Constants.ELEMENT_WAIT_LONG).sendKeys(password);

        waitForClickable(continueButtonLocator, Constants.ELEMENT_WAIT_SHORT).click(); // submit

        // Optionally wait for a post-login indicator so caller knows login completed
        isElementPresent(postLoginIndicator, Constants.ELEMENT_WAIT_LONG);
    }

    // Quick check to determine if user is already logged in
    public boolean isLoggedIn() {
        // Try a short DOM-ready wait then fast check for dashboard title or post-login indicator
        waitForPageLoadComplete(Constants.PAGE_LOAD_SHORT);
        String title = getPageTitleSafe();
        if (title != null && title.contains(Constants.DASHBOARD_TITLE)) {
            return true;
        }
        return isElementPresent(postLoginIndicator, Constants.ELEMENT_WAIT_SHORT);
    }

    // Returns true if login page is (or will be) displayed. Uses short-first then long fallback.
    public boolean isLoginPageDisplayed() {
        // If already logged in, return false quickly
        if (isLoggedIn()) {
            return false;
        }

        // Ensure DOM is at least partially loaded before deciding
        waitForPageLoadComplete(Constants.PAGE_LOAD_SHORT);

        // Fast positive path: check the page title first
        String title = getPageTitleSafe();
        if (title != null && title.contains(Constants.LOGIN_PAGE_TITLE)) {
            return true;
        }

        // Quick peek for username field (fast positive path)
        if (isElementPresent(usernameLocator, Constants.ELEMENT_WAIT_SHORT)) {
            return true;
        }

        // Check URL for login-like path; if present, wait longer for the username field
        try {
            String url = driver.getCurrentUrl() != null ? driver.getCurrentUrl().toLowerCase() : "";
            if (url.contains("login") || url.contains("signin") || url.contains("auth")) {
                return isElementPresent(usernameLocator, Constants.ELEMENT_WAIT_LONG);
            }
        } catch (Exception e) {
            // ignore and fall through to final check
        }

        // Final fallback: wait a bit longer in case login page is slow to render
        return isElementPresent(usernameLocator, Constants.ELEMENT_WAIT_MEDIUM);
    }

    // Convenience: perform login only if not already logged in
    public void loginIfNeeded(String username, String password) {
        // First ensure the DOM has had a chance to complete so we can rely on the title
        waitForPageLoadComplete(Constants.PAGE_LOAD_MEDIUM);

        // If the dashboard title is present, we're already logged in
        String title = getPageTitleSafe();
        if (title != null && title.contains(Constants.DASHBOARD_TITLE)) {
            return;
        }

        // If login page title is present, proceed to login
        if (title != null && title.contains(Constants.LOGIN_PAGE_TITLE)) {
            login(username, password);
            return;
        }

        // Fallback to existing checks
        if (isLoggedIn()) {
            return;
        }

        if (isLoginPageDisplayed()) {
            login(username, password);
            return;
        }

        // If neither detected, do a longer wait for username then attempt login as a fallback
        if (isElementPresent(usernameLocator, Constants.ELEMENT_WAIT_XLONG)) {
            login(username, password);
        }
    }

}