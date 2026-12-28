package app.tv2_taikhoan.dao;

import app.tv2_taikhoan.model.TaiKhoan;
import java.sql.SQLException;
import java.util.List;

/**
 * TV 2: DAO truy vấn bảng taikhoan.
 * (Khung rỗng - TV 2 tự viết các câu lệnh SQL bằng PreparedStatement)
 */
public class TaiKhoanDAO {

    public TaiKhoan dangNhap(String tenDN, char[] matKhau) throws SQLException {
        // TODO (TV 2): Kiểm tra tài khoản tồn tại, không bị khóa và khớp SHA-256(salt + matKhau)
        return null;
    }

    public boolean doiMatKhau(String tenDN, char[] matKhauCu, char[] matKhauMoi) throws SQLException {
        // TODO (TV 2): Xác thực mật khẩu cũ, tạo salt mới và cập nhật mật khẩu băm SHA-256
        return false;
    }

    public List<TaiKhoan> layTatCa() throws SQLException {
        // TODO (TV 2): Lấy danh sách tất cả tài khoản từ bảng taikhoan
        return List.of();
    }

    public List<TaiKhoan> timKiem(String tuKhoa) throws SQLException {
        // TODO (TV 2): Tìm tài khoản theo ten_dn hoặc ho_ten (LIKE)
        return List.of();
    }

    public boolean them(TaiKhoan tk, char[] matKhauTho) throws SQLException {
        // TODO (TV 2): Sinh salt, băm mật khẩu SHA-256 và INSERT vào bảng taikhoan
        return false;
    }

    public boolean sua(TaiKhoan tk) throws SQLException {
        // TODO (TV 2): Cập nhật ho_ten, vai_tro, trang_thai theo ten_dn
        return false;
    }

    public boolean khoaMoTaiKhoan(String tenDN, String trangThaiMoi) throws SQLException {
        // TODO (TV 2): Đổi trang_thai giữa HOAT_DONG và BI_KHOA
        return false;
    }

    static String sha256(String input) {
        // TODO (TV 2): Băm chuỗi bằng MessageDigest("SHA-256") và trả về chuỗi hex
        return "";
    }
}
