package Bitcube.Tests;

import com.microsoft.playwright.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FactorialTests {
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
    public void testPageTitle() {
        System.out.println("TC15 - Page Load");
        String title = page.title();
        System.out.println("Page title is :" + title);
        if (title.equals("Factoriall")) {
            System.out.println("Title is correct ");
        } else {
            System.out.println("Title is incorrect ");
        }
    }

    @Test
    public void testFactorialOf5() {
        System.out.println("TC02 - Factorial of 5");
        page.fill("//input[@id='number']", "5");
        page.click("//button[@id='getFactorial']");
        assertThat(page.locator("//p[@id='resultDiv']")).containsText("The factorial of 5 is: 120");
    }

    @Test
    public void testFactorialOf0() {
        System.out.println("TC03 - Factorial of 0");
        page.fill("//input[@id='number']", "0");
        page.click("//button[@id='getFactorial']");
        assertThat(page.locator("//p[@id='resultDiv']")).containsText("The factorial of 0 is: 1");
    }

    @Test
    public void testNegativeNumberValidation() {
        System.out.println("TC04 - Negative number validation");
        page.fill("//input[@id='number']", "-5");
        page.click("//button[@id='getFactorial']");
        assertThat(page.locator("//p[@id='resultDiv']")).not().containsText("Factorial");
    }

    @Test
    public void testNonNumericInput() {
        System.out.println("TC05 - Non-numeric input");
        page.fill("//input[@id='number']", "abc");
        page.click("//button[@id='getFactorial']");
        assertThat(page.locator("//p[@id='resultDiv']")).isVisible();
    }

    @Test
    public void testEmptyInputValidation() {
        System.out.println("TC07 - Empty input validation");
        page.fill("//input[@id='number']", "");
        page.click("//button[@id='getFactorial']");
        assertThat(page.locator("//p[@id='resultDiv']")).isVisible();
    }

    @Test
    public void testLargeInput() {
        System.out.println("TC08 - Large input");
        page.fill("//input[@id='number']", "1000");
        page.click("//button[@id='getFactorial']");
        assertThat(page.locator("//p[@id='resultDiv']")).isVisible();
    }

    @AfterClass
    public void tearDown() {
        browser.close();
        playwright.close();
    }
}