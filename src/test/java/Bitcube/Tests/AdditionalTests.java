package Bitcube.Tests;

import com.microsoft.playwright.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AdditionalTests {

    Browser browser;
    Playwright playwright;
    Page page;

    @BeforeClass
    public void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
        page.navigate("http://qainterview.pythonanywhere.com");
    }

    @Test
    public void testFormValidationStyling() {
        page.click("//button[@id='getFactorial']");
        Locator input = page.locator("//input[@id='number']");
        assertThat(input).hasAttribute("class", "form-control input-lg");
    }

    @Test
    public void testFactorialOf12() {
        page.fill("//input[@id='number']", "12");
        page.click("//button[@id='getFactorial']");
        assertThat(page.locator("//p[@id='resultDiv']")).containsText("The factorial of 12 is: 479001600");
    }

    @Test
    public void testApiCallVerification() {
        page.route("**/factorial**", route -> {
            System.out.println("API URL: " + route.request().url());
            route.resume();
        });
        page.fill("//input[@id='number']", "5");
        page.click("//button[@id='getFactorial']");
        // Add assertions here if needed
    }

    @AfterClass
    public void tearDown() {
        browser.close();
        playwright.close();
    }
}