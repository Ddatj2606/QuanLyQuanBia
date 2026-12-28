package app.tv3_banbia.dao;

import app.tv3_banbia.model.BanBia;
import java.sql.SQLException;
import java.util.List;

/**
 * TV 3: DAO truy vấn bảng ban_bia.
 * (Khung rỗng - TV 3 tự viết các câu lệnh SQL bằng PreparedStatement)
 */
public class BanBiaDAO {

    public List<BanBia> layTatCa() throws SQLException {
        // TODO (TV 3): SELECT * FROM ban_bia ORDER BY ma_ban
        return List.of();
    }

    public List<BanBia> timKiem(String tuKhoa) throws SQLException {
        // TODO (TV 3): Tìm bàn theo ma_ban hoặc ten_ban (LIKE)
        return List.of();
    }

    public BanBia layTheoMa(String maBan) throws SQLException {
        // TODO (TV 3): Tìm 1 bàn theo khóa chính ma_ban
        return null;
    }

    public boolean them(BanBia ban) throws SQLException {
        // TODO (TV 3): INSERT INTO ban_bia ...
        return false;
    }

    public boolean sua(BanBia ban) throws SQLException {
        // TODO (TV 3): UPDATE ban_bia SET ... WHERE ma_ban = ?
        return false;
    }

    public boolean xoa(String maBan) throws SQLException {
        // TODO (TV 3): DELETE FROM ban_bia WHERE ma_ban = ? (lưu ý chặn xóa bàn DANG_CHOI)
        return false;
    }

    public boolean capNhatTrangThai(String maBan, String trangThai) throws SQLException {
        // TODO (TV 3): UPDATE ban_bia SET trang_thai = ? WHERE ma_ban = ?
        return false;
    }
}
