package app.tv1_nentang.util;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import javax.swing.table.JTableHeader;

/**
 * TV 1: Quy chuẩn giao diện dùng chung (Design System) cho cả 5 nhánh.
 * Giúp 5 màn hình của 5 thành viên đồng bộ màu sắc, font chữ, nút bấm và bảng.
 */
public final class UITheme {

    private UITheme() {
    }

    // --- Bảng màu chuẩn (tông xanh rêu bàn bi-a) ---
    public static final Color COLOR_PRIMARY       = new Color(20, 83, 45);    // #14532D (Header / Sidebar)
    public static final Color COLOR_PRIMARY_HOVER = new Color(22, 101, 52);   // #166534
    public static final Color COLOR_BG            = new Color(248, 250, 252); // #F8FAFC (Nền chính)
    public static final Color COLOR_SURFACE       = Color.WHITE;              // #FFFFFF (Nền card/form)
    public static final Color COLOR_BORDER        = new Color(203, 213, 225); // #CBD5E1
    public static final Color COLOR_TEXT          = new Color(15, 23, 42);    // #0F172A
    public static final Color COLOR_MUTED         = new Color(100, 116, 139); // #64748B

    // Màu nút hành động
    public static final Color COLOR_SUCCESS   = new Color(22, 163, 74);   // #16A34A (Thêm / Mở bàn)
    public static final Color COLOR_INFO      = new Color(37, 99, 235);   // #2563EB (Sửa / Lưu / Tìm)
    public static final Color COLOR_DANGER    = new Color(220, 38, 38);   // #DC2626 (Xóa / Thanh toán)
    public static final Color COLOR_SECONDARY = new Color(100, 116, 139); // #64748B (Làm mới / Phụ)

    // Màu trạng thái bàn bi-a (TV 5)
    public static final Color COLOR_BAN_TRONG     = new Color(34, 197, 94);   // #22C55E
    public static final Color COLOR_BAN_DANG_CHOI = new Color(239, 68, 68);   // #EF4444
    public static final Color COLOR_BAN_BAO_TRI   = new Color(148, 163, 184); // #94A3B8

    // --- Font chữ chuẩn ---
    public static final Font FONT_TITLE    = new Font("Segoe UI", Font.BOLD, 20);
    public static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FONT_LABEL    = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font FONT_BODY     = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_BUTTON   = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font FONT_SMALL    = new Font("Segoe UI", Font.PLAIN, 12);

    // --- Hằng trạng thái & vai trò dùng chung ---
    public static final String VAI_TRO_ADMIN     = "ADMIN";
    public static final String VAI_TRO_NHAN_VIEN = "NHAN_VIEN";

    public static final String TK_HOAT_DONG = "HOAT_DONG";
    public static final String TK_BI_KHOA   = "BI_KHOA";

    public static final String BAN_TRONG     = "TRONG";
    public static final String BAN_DANG_CHOI = "DANG_CHOI";
    public static final String BAN_BAO_TRI   = "BAO_TRI";

    public static final String DV_CON_HANG  = "CON_HANG";
    public static final String DV_NGUNG_BAN = "NGUNG_BAN";

    public static final String HD_MO            = "MO";
    public static final String HD_DA_THANH_TOAN = "DA_THANH_TOAN";

    public static JButton createButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BUTTON);
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        return btn;
    }

    public static JButton createSidebarButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BUTTON);
        btn.setBackground(COLOR_PRIMARY);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setHorizontalAlignment(JButton.LEFT);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        btn.setPreferredSize(new Dimension(200, 44));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 12));
        return btn;
    }

    public static JLabel createTitleLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(FONT_TITLE);
        lbl.setForeground(COLOR_PRIMARY);
        return lbl;
    }

    public static JLabel createFormLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(FONT_LABEL);
        lbl.setForeground(COLOR_TEXT);
        return lbl;
    }

    public static Border createCardBorder(String title) {
        Border line = BorderFactory.createLineBorder(COLOR_BORDER, 1);
        Border pad = BorderFactory.createEmptyBorder(10, 12, 10, 12);
        if (title == null || title.isBlank()) {
            return BorderFactory.createCompoundBorder(line, pad);
        }
        TitledBorder titled = BorderFactory.createTitledBorder(line, title,
                TitledBorder.LEFT, TitledBorder.TOP, FONT_SUBTITLE, COLOR_PRIMARY);
        return BorderFactory.createCompoundBorder(titled, pad);
    }

    public static void styleTable(JTable table) {
        table.setFont(FONT_BODY);
        table.setRowHeight(28);
        table.setGridColor(COLOR_BORDER);
        table.setSelectionBackground(new Color(220, 252, 231));
        table.setSelectionForeground(COLOR_TEXT);
        table.setFillsViewportHeight(true);

        JTableHeader header = table.getTableHeader();
        header.setFont(FONT_LABEL);
        header.setBackground(COLOR_PRIMARY);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 32));
    }

    public static JPanel createWhitePanel() {
        JPanel pnl = new JPanel();
        pnl.setBackground(COLOR_SURFACE);
        return pnl;
    }

    public static void setStandardSize(JComponent comp, int width, int height) {
        comp.setPreferredSize(new Dimension(width, height));
    }
}
