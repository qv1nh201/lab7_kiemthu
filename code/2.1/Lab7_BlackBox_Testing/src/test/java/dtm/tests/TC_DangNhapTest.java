package dtm.tests;

import dtm.base.BaseTest;
import dtm.data.DangNhapData;
import dtm.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_DangNhapTest extends BaseTest {

    @Test(
            dataProvider = "du_lieu_dang_nhap",
            dataProviderClass = DangNhapData.class,
            description = "Kiểm thử đăng nhập với nhiều bộ dữ liệu"
    )
    public void kiemThuDangNhap(String username, String password, String ketQuaMongDoi, String moTa) {
        // Mở trang đăng nhập
        getDriver().get("https://www.saucedemo.com/");

        // Khởi tạo LoginPage và thực hiện đăng nhập
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.dangNhap(username, password);

        // Kiểm tra kết quả dựa vào ketQuaMongDoi
        switch (ketQuaMongDoi) {
            case "THÀNH CÔNG":
                Assert.assertTrue(loginPage.isDangTrangSanPham(), moTa + " - Lỗi: Không chuyển sang được trang sản phẩm.");
                break;
            case "SAI THÔNG TIN":
                Assert.assertTrue(loginPage.layThongBaoLoi().contains("Username and password do not match"), moTa + " - Lỗi: Thông báo sai thông tin không đúng.");
                break;
            case "BỊ KHÓA":
                Assert.assertTrue(loginPage.layThongBaoLoi().contains("locked out"), moTa + " - Lỗi: Không hiện thông báo tài khoản bị khóa.");
                break;
            case "TRƯỜNG TRỐNG":
            case "NULL_USER":
                Assert.assertTrue(loginPage.layThongBaoLoi().contains("is required"), moTa + " - Lỗi: Không bắt lỗi bỏ trống trường nhập liệu.");
                break;
            default:
                Assert.fail("Kết quả mong đợi không được định nghĩa trong DataProvider: " + ketQuaMongDoi);
        }
    }
}