package dtm.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

public abstract class BaseTest {

    // Sử dụng ThreadLocal để WebDriver an toàn khi chạy parallel nhiều test case cùng lúc
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    @BeforeMethod
    public void setUp(Method method) {
        // Ghi log tên test đang chạy
        System.out.println("====== BẮT ĐẦU CHẠY TEST: " + method.getName() + " ======");

        // Khởi tạo ChromeDriver qua WebDriverManager
        WebDriverManager.chromedriver().setup();
        driver.set(new ChromeDriver());

        // Maximize window và set implicit wait 10s
        getDriver().manage().window().maximize();
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        // Nếu test FAIL thì chụp screenshot
        if (ITestResult.FAILURE == result.getStatus()) {
            System.out.println("❌ TEST FAILED: " + result.getName() + ". Đang chụp màn hình...");
            TakesScreenshot ts = (TakesScreenshot) getDriver();
            File source = ts.getScreenshotAs(OutputType.FILE);
            File dest = new File("./screenshots/" + result.getName() + "_" + System.currentTimeMillis() + ".png");
            try {
                // Tạo thư mục screenshots nếu chưa có
                dest.getParentFile().mkdirs();
                Files.copy(source.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
                System.out.println("Đã lưu ảnh lỗi tại: " + dest.getAbsolutePath());
            } catch (IOException e) {
                System.out.println("Lỗi khi lưu screenshot: " + e.getMessage());
            }
        }

        // Đóng driver và xóa ThreadLocal để giải phóng bộ nhớ
        if (getDriver() != null) {
            getDriver().quit();
            driver.remove();
        }
    }

    // Hàm public để các class Test có thể gọi được driver của luồng hiện tại
    public WebDriver getDriver() {
        return driver.get();
    }
}