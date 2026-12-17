import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SeleniumTest {
        private WebDriver driver;
        private WebDriverWait wait;

        @BeforeEach
        public void setUp(){
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        }
        @Test
        public  void testTK() throws InterruptedException{
            driver.get("https://practicesoftwaretesting.com/");
            WebElement ocatagory = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[contains(@placeholder, 'Tìm kiếm')]")
            ));
            oTimKiem.click();
            oTimKiem.sendKeys("Áo phông");
            oTimKiem.sendKeys(Keys.ENTER);
            WebElement sanPhamDauTien = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("(//div[contains(@class, 'product-item')]//a)[1]")
            ));

            assertTrue(sanPhamDauTien.isDisplayed(), "Khong tim thay san pham nao!");
            sanPhamDauTien.click();

            try {
                WebElement chonSize = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("(//div[contains(@class, 'swatch-option') and not(contains(@class, 'disabled'))])[1]")
                ));
                chonSize.click();
            } catch (Exception e) {
                System.out.println("San pham khong yeu cau chon size hoac da chon san.");
            }

            WebElement nutThemVaoGio = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(., 'Thêm vào giỏ') or contains(., 'THÊM VÀO GIỎ')]")
            ));
            nutThemVaoGio.click();
            //dung 3s
            Thread.sleep(3000);

            //soluong > 0
            WebElement gioHang = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(@class, 'cart') or contains(., 'Giỏ hàng')]")
            ));
            assertTrue(gioHang.isDisplayed(), "Them vao gio hang that bai!");
        }

        private void assertTrue(boolean displayed, String s) {
        }

        //dong TD
        @AfterEach
        public void tearDown() {
            if (driver != null) {
                driver.quit();
            }
        }
    }



}
