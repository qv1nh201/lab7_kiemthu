package dtm.data;

import org.testng.annotations.DataProvider;

public class DangNhapData {
    @DataProvider(name = "du_lieu_dang_nhap")
    public Object[][] getData() {
        return new Object[][] {
                // username, password, ketQuaMongDoi, moTa
                {"standard_user", "secret_sauce", "THÀNH CÔNG", "Tài khoản valid chuẩn"},
                {"locked_out_user", "secret_sauce", "BỊ KHÓA", "Tài khoản bị khóa"},
                {"problem_user", "secret_sauce", "THÀNH CÔNG", "Tài khoản lỗi UI (vẫn login được)"},
                {"performance_glitch_user", "secret_sauce", "THÀNH CÔNG", "Tài khoản chậm (vẫn login được)"},
                {"error_user", "secret_sauce", "THÀNH CÔNG", "Tài khoản lỗi chức năng (vẫn login được)"},
                {"user_khong_ton_tai", "pass_bua", "SAI THÔNG TIN", "Tài khoản không tồn tại"},
                {"", "secret_sauce", "TRƯỜNG TRỐNG", "Bỏ trống username"},
                {"standard_user", "", "TRƯỜNG TRỐNG", "Bỏ trống password"},
                {"", "", "TRƯỜNG TRỐNG", "Bỏ trống cả hai"},
                {"  standard_user  ", "secret_sauce", "SAI THÔNG TIN", "Username có khoảng trắng đầu/cuối"},
                {"user!@#", "secret_sauce", "SAI THÔNG TIN", "Username có ký tự đặc biệt"},
                {null, "secret_sauce", "NULL_USER", "Giá trị null (chưa nhập gì)"}
        };
    }
}