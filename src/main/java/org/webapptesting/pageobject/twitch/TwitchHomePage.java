package org.webapptesting.pageobject.twitch;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TwitchHomePage {
	
	 private final WebDriver driver;
	 private final WebDriverWait wait;
	 
	 
	 public TwitchHomePage(WebDriver driver) {
		 this.driver = driver;    
	     this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
	     PageFactory.initElements(driver, this);
	}   

	   // Primary search button (most common)
    @FindBy(xpath = "//div[text()='Browse']")
    private WebElement browseBtnPrimary;

    // Alternative search buttons (two common fallbacks)
    @FindBy(xpath = "//*[@id='twilight-sticky-header-root']/div/div/div/div/input")
    private WebElement searchBtn;

    @FindBy(css = "button[aria-label='Search']")
    private WebElement searchBtnAlt2;

    // Primary search input(s)
    @FindBy(css = "input[placeholder='Search']")
    private WebElement searchInputPrimary;

    @FindBy(css = "input[data-a-target='search-input']")
    private WebElement searchInputAlt;

    // Common modal close candidates (comma-separated CSS selector for PageFactory convenience)
    @FindBy(css = "button[aria-label='Close'], button[data-a-target='close-button'], button[aria-label='dismiss'], .tw-modal button")
    private List<WebElement> modalCloseButtons;
	
	
	
    public void clickSearch() {
        // Ensure page ready
        waitUntilBodyLoaded();
        browseBtnPrimary.click();
        searchBtn.click();

    }
    
    public void scrollDownTimes(WebDriver driver, int times) throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        for (int i = 0; i < times; i++) {
            js.executeScript("window.scrollBy(0, window.innerHeight);");
            Thread.sleep(1000); // wait between scrolls
        }
    }

    /**
     * Inputs the query and submits (Enter). Uses PageFactory fields first,
     * then fallback selectors if needed.
     */
    public void searchFor(String query) {
        // Wait for input or click-activated search input to appear
        WebElement input = null;
        if (isDisplayedSafe(searchInputPrimary)) input = searchInputPrimary;
        else if (isDisplayedSafe(searchInputAlt)) input = searchInputAlt;

        if (input == null) {
            // fallback selectors
            By[] searchInputCandidates = new By[] {
                    By.cssSelector("input[placeholder='Search']"),
                    By.cssSelector("input[data-a-target='search-input']"),
                    By.xpath("//input[contains(@placeholder,'Search') or @aria-label='Search']")
            };
            for (By sel : searchInputCandidates) {
                try {
                    input = wait.until(ExpectedConditions.visibilityOfElementLocated(sel));
                    if (input != null) break;
                } catch (Exception ignored) {}
            }
        }

        if (input == null) {
            throw new NoSuchElementException("Search input not found via PageFactory fields or fallbacks.");
        }

        // Interact with the input
        try {
            input.clear();
        } catch (Exception ignored) {}

        input.sendKeys(query);
        input.sendKeys(Keys.ENTER);

        // small wait for result panel/popups
        try { Thread.sleep(800); } catch (InterruptedException ignored) {}
        dismissCommonModals();
    }



    private boolean isDisplayedSafe(WebElement el) {
        try {
            return el != null && el.isDisplayed();
        } catch (StaleElementReferenceException | NoSuchElementException | NullPointerException ex) {
            return false;
        }
    }

    private void clickElement(WebElement el) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(el));
            el.click();
        } catch (Exception e) {
            // fallback to JS click
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
        }
    }

    private void waitUntilBodyLoaded() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
        } catch (Exception ignored) {}
    }

    /**
     * Dismiss common overlays / cookie banners / modals.
     */
    private void dismissCommonModals() {
        // Try PageFactory list first
        if (modalCloseButtons != null) {
            for (WebElement b : modalCloseButtons) {
                if (isDisplayedSafe(b)) {
                    clickElement(b);
                    // small pause to allow overlay to disappear
                    try { Thread.sleep(300); } catch (InterruptedException ignored) {}
                    return;
                }
            }
        }

        // Fallback raw selectors
        By[] closeSelectors = new By[] {
                By.cssSelector("button[aria-label='Close']"),
                By.cssSelector("button[data-a-target='close-button']"),
                By.xpath("//button[contains(., 'Got it') or contains(., 'Accept') or contains(., 'No thanks') or contains(., 'Close')]"),
                By.cssSelector("button[aria-label='dismiss']"),
                By.cssSelector(".tw-modal button")
        };
        for (By sel : closeSelectors) {
            try {
                WebElement e = driver.findElement(sel);
                if (e != null && e.isDisplayed()) {
                    clickElement(e);
                    try { Thread.sleep(300); } catch (InterruptedException ignored) {}
                    return;
                }
            } catch (Exception ignored) {}
        }
    }
}
