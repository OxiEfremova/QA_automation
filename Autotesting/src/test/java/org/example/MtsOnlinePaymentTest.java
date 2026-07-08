import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

public class MtsOnlinePaymentTest {

    private WebDriver driver;
    private WebDriverWait wait;

    private static final String BLOCK_TITLE_XPATH = "//div[@class='pay__wrapper']/h2";
    private static final String VISA_LOGO_XPATH = "//img[@alt='Visa']";
    private static final String VERIFIED_BY_VISA_XPATH = "//img[@alt='Verified By Visa']";
    private static final String MASTERCARD_LOGO_XPATH = "//img[@alt='MasterCard' and contains(@src, 'mastercard.svg')]";
    private static final String MASTERCARD_SECURE_XPATH = "//img[@alt='MasterCard Secure Code']";
    private static final String BELKART_LOGO_XPATH = "//img[@alt='Белкарт' and contains(@src, 'belkart.svg')]";
    private static final String DETAILS_LINK_XPATH = "//a[@href='/help/poryadok-oplaty-i-bezopasnost-internet-platezhey/']";
    private static final String SERVICE_TYPE_SELECTOR = "//select[@class='pay-form__select']";
    private static final String PHONE_INPUT_XPATH = "//input[@id='connection-phone']";
    private static final String SUM_INPUT_XPATH = "//input[@id='connection-sum']";
    private static final String EMAIL_INPUT_XPATH = "//input[@id='connection-email']";
    private static final String CONTINUE_BUTTON_XPATH = "//form[@class='pay-form opened']//button[@type='submit']";
    private static final String COOKIE_ACCEPT_BUTTON_XPATH = "//div[@class='cookie__buttons']/button[@class='btn btn_black cookie__ok']";

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
        wait = new WebDriverWait(driver, 15);
    }

    private void closeCookieBanner() {
        try {
            List<WebElement> acceptButtons = driver.findElements(By.xpath(COOKIE_ACCEPT_BUTTON_XPATH));
            if (!acceptButtons.isEmpty()) {
                wait.until(ExpectedConditions.elementToBeClickable(acceptButtons.get(0))).click();
                System.out.println("Куки-баннер закрыт");
            }
        } catch (Exception e) {
            System.out.println("Не удалось закрыть cookie-баннер");
        }
    }

    @Test
    public void onlinePaymentBlockTest() {
        driver.get("https://mts.by");
        closeCookieBanner();

        // 1. Заголовок
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(BLOCK_TITLE_XPATH)));
        String actualTitle = title.getText().replace("\n", " ").trim();
        assertEquals("ОНЛАЙН ПОПОЛНЕНИЕ БЕЗ КОМИССИИ", actualTitle);
        System.out.println("Заголовок совпадает");

        // 2. Логотипы
        assertTrue(driver.findElement(By.xpath(VISA_LOGO_XPATH)).isDisplayed());
        assertTrue(driver.findElement(By.xpath(VERIFIED_BY_VISA_XPATH)).isDisplayed());
        assertTrue(driver.findElement(By.xpath(MASTERCARD_LOGO_XPATH)).isDisplayed());
        assertTrue(driver.findElement(By.xpath(MASTERCARD_SECURE_XPATH)).isDisplayed());
        assertTrue(driver.findElement(By.xpath(BELKART_LOGO_XPATH)).isDisplayed());
        System.out.println("Все лого найдены");

        // 3. Ссылка "Подробнее о сервисе"
        WebElement detailsLink = driver.findElement(By.xpath(DETAILS_LINK_XPATH));
        assertEquals("Подробнее о сервисе", detailsLink.getText());
        wait.until(ExpectedConditions.elementToBeClickable(detailsLink)).click();
        wait.until(ExpectedConditions.urlContains("/help/poryadok-oplaty-i-bezopasnost-internet-platezhey"));
        assertTrue(driver.getCurrentUrl().contains("help/poryadok-oplaty-i-bezopasnost-internet-platezhey"));
        System.out.println("Переход по ссылке выполнен");

        // 4. Возврат на главную
        driver.navigate().back();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(BLOCK_TITLE_XPATH)));

        // 5. Заполнение формы оплаты
        List<WebElement> selectElements = driver.findElements(By.xpath(SERVICE_TYPE_SELECTOR));
        if (!selectElements.isEmpty()) {
            selectElements.get(0).click();
            driver.findElement(By.xpath("//option[contains(text(), 'Услуги связи')]")).click();
            System.out.println("Выбраны - Услуги связи");
        }

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//form[@class='pay-form opened']")));

        WebElement phoneInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(PHONE_INPUT_XPATH)));
        phoneInput.clear();
        phoneInput.sendKeys("297777777");
        System.out.println("Введён телефон: 297777777");

        WebElement sumInput = driver.findElement(By.xpath(SUM_INPUT_XPATH));
        sumInput.clear();
        sumInput.sendKeys("100");
        System.out.println("Введена сумма: 100");

        WebElement emailInput = driver.findElement(By.xpath(EMAIL_INPUT_XPATH));
        emailInput.clear();
        emailInput.sendKeys("efremova.osx@gmail.com");
        System.out.println("Введён email: efremova.osx@gmail.com");

        WebElement continueBtn = driver.findElement(By.xpath(CONTINUE_BUTTON_XPATH));
        assertTrue(continueBtn.isEnabled());
        continueBtn.click();
        System.out.println("Кнопка 'Продолжить' нажата");
;
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Браузер закрыт");
        }
    }
}