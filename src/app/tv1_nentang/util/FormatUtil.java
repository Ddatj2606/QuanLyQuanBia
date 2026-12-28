package app.tv1_nentang.util;

import java.awt.Component;
import java.time.LocalDateTime;

/**
 * TV 1: Lớp hàm định dạng & hộp thoại thông báo dùng chung.
 * (Khung rỗng - TV 1 tự hoàn thiện phần thân các hàm)
 */
public final class FormatUtil {

    private FormatUtil() {
    }

    public static String formatTien(double soTien) {
        // TODO (TV 1): Định dạng số tiền VNĐ, ví dụ "60.000 đ"
        return "";
    }

    public static String formatNgayGio(LocalDateTime thoiGian) {
        // TODO (TV 1): Định dạng ngày giờ "dd/MM/yyyy HH:mm"
        return "";
    }

    public static void showInfo(Component parent, String message) {
        // TODO (TV 1): Hiển thị JOptionPane.INFORMATION_MESSAGE
    }

    public static void showError(Component parent, String message) {
        // TODO (TV 1): Hiển thị JOptionPane.ERROR_MESSAGE
    }

    public static boolean showConfirm(Component parent, String message) {
        // TODO (TV 1): Hiển thị JOptionPane.showConfirmDialog (YES_NO_OPTION)
        return false;
    }
}
