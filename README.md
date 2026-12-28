# QuanLyQuanBia — Khung dự án (Java Swing + JDBC + MySQL)

Dự án **Quản lý Quán Bi-a** dùng chuẩn **Apache NetBeans (Java with Ant)**, **Java 17+**, **UTF-8**, **NetBeans GUI Builder (`.java` + `.form`)** — có sẵn tab **Design** để kéo thả và chỉnh sửa trực quan.

> **Trạng thái hiện tại:** Đây là **khung vỏ rỗng** (đã kéo thả sẵn giao diện, nút bấm, tên biến, chữ ký hàm và CSDL). Toàn bộ phần xử lý sự kiện nút, logic nghiệp vụ và câu lệnh SQL đều để trống với comment `// TODO:` để từng thành viên tự viết.
> **Lưu ý:** Không xóa và không sửa tay các file `.form`; khi ghép code phải đi kèm cả cặp `.java` + `.form`.

---

## 1. Cấu trúc 5 nhánh theo 5 thành viên

| Thành viên | Nhánh package | File sở hữu |
| :--- | :--- | :--- |
| **TV 1** | `app.tv1_nentang` | `db/DBConnect.java`, `util/UITheme.java`, `util/FormatUtil.java`, `ui/MainForm.java`, `quanly_bia.sql` |
| **TV 2** | `app.tv2_taikhoan` | `model/TaiKhoan.java`, `dao/TaiKhoanDAO.java`, `ui/LoginForm.java`, `ui/TaiKhoanForm.java` |
| **TV 3** | `app.tv3_banbia` | `model/BanBia.java`, `dao/BanBiaDAO.java`, `ui/BanBiaForm.java` |
| **TV 4** | `app.tv4_dichvu` | `model/DichVu.java`, `dao/DichVuDAO.java`, `ui/DichVuForm.java` |
| **TV 5** | `app.tv5_phienchoi` | `model/HoaDon.java`, `model/ChiTietHD.java`, `dao/HoaDonDAO.java`, `ui/PhienChoiForm.java` |

- **Main Class của dự án:** `app.tv2_taikhoan.ui.LoginForm` (chạy bằng `F6`).
- **Chạy test riêng từng form:** Mở file form cần test (ví dụ `BanBiaForm.java`) rồi nhấn **`Shift + F6`**.

---

## 2. Quy ước đặt tên (bắt buộc tuân thủ)

- **Class:** `PascalCase`, không dấu (`BanBia`, `BanBiaDAO`, `BanBiaForm`).
- **Biến / tham số:** `camelCase`, không dấu (`maBan`, `giaGio`, `soLuongTon`).
- **Hằng số:** `UPPER_SNAKE_CASE` (`COLOR_PRIMARY`, `FONT_TITLE`).
- **Tiền tố biến Swing:** `lbl` (`JLabel`), `txt` (`JTextField`), `pwd` (`JPasswordField`), `btn` (`JButton`), `cbo` (`JComboBox`), `rdo` (`JRadioButton`), `spn` (`JSpinner`), `tbl` (`JTable`), `model` (`DefaultTableModel`), `pnl` (`JPanel`).
- **Hàm sự kiện UI:** `xuLyThem()`, `xuLySua()`, `xuLyXoa()`, `xuLyLamMoi()`, `xuLyTim()`, `xuLyDangNhap()`, `xuLyMoBan()`, `xuLyThanhToan()`...
- **Hàm DAO:** `layTatCa()`, `timKiem(...)`, `them(...)`, `sua(...)`, `xoa(...)`...
- **Bảng / cột MySQL:** `snake_case`, chữ thường (`quanly_bia`, `ban_bia`, `ma_ban`, `gia_gio`, `so_luong_ton`).
- **Giá trị trạng thái & vai trò cố định:**
  - `taikhoan.vai_tro`: `"ADMIN"`, `"NHAN_VIEN"`
  - `taikhoan.trang_thai`: `"HOAT_DONG"`, `"BI_KHOA"`
  - `ban_bia.trang_thai`: `"TRONG"`, `"DANG_CHOI"`, `"BAO_TRI"`
  - `dich_vu.trang_thai`: `"CON_HANG"`, `"NGUNG_BAN"`
  - `hoa_don.trang_thai`: `"MO"`, `"DA_THANH_TOAN"`

---

## 3. Cài đặt CSDL trước khi chạy

1. Cài và bật **XAMPP** (Start **Apache** và **MySQL**).
2. Mở `http://localhost/phpmyadmin` → tab **Import** (hoặc **SQL**) → chọn file `quanly_bia.sql`.
3. Tài khoản mẫu sẵn trong SQL:
   - Admin: `admin` / `utt@2026`
   - Nhân viên: `nv01` / `123456`

---

## 4. Tải riêng từng phần cho mỗi thành viên

Nếu không muốn tải cả project, mỗi thành viên có thể tải đúng **gói ZIP riêng của mình** tại mục **Releases (`v0.1-khung`)**:

- **TV 1 (Nền tảng & `MainForm`):** [tv1_nentang.zip](https://github.com/Ddatj2606/QuanLyQuanBia/releases/download/v0.1-khung/tv1_nentang.zip)
- **TV 2 (Tài khoản & `LoginForm`):** [tv2_taikhoan.zip](https://github.com/Ddatj2606/QuanLyQuanBia/releases/download/v0.1-khung/tv2_taikhoan.zip)
- **TV 3 (Quản lý bàn bi-a):** [tv3_banbia.zip](https://github.com/Ddatj2606/QuanLyQuanBia/releases/download/v0.1-khung/tv3_banbia.zip)
- **TV 4 (Quản lý dịch vụ / Menu):** [tv4_dichvu.zip](https://github.com/Ddatj2606/QuanLyQuanBia/releases/download/v0.1-khung/tv4_dichvu.zip)
- **TV 5 (Phiên chơi & Thanh toán):** [tv5_phienchoi.zip](https://github.com/Ddatj2606/QuanLyQuanBia/releases/download/v0.1-khung/tv5_phienchoi.zip)

Hoặc duyệt trực tiếp từng thư mục trên GitHub:
- `src/app/tv1_nentang/` · `src/app/tv2_taikhoan/` · `src/app/tv3_banbia/` · `src/app/tv4_dichvu/` · `src/app/tv5_phienchoi/`

---

## 5. Ghi chú về Git (làm sau khi chốt khung)

> **Lưu ý:** Dự án hiện **chưa khởi tạo Git** theo kế hoạch. Sau khi cả nhóm thống nhất khung xong và bắt đầu code, TV 1 cần:
> 1. Khởi tạo repo (`git init`), thêm `.gitignore` (bỏ qua `build/`, `dist/`, `nbproject/private/`).
> 2. Commit toàn bộ khung rỗng lên nhánh `main`.
> 3. Tạo 5 nhánh Git tương ứng cho 5 thành viên: `tv1-nentang`, `tv2-taikhoan`, `tv3-banbia`, `tv4-dichvu`, `tv5-phienchoi`.
> 4. Mỗi thành viên chỉ sửa file trong package nhánh của mình để tránh xung đột khi merge về `main`.
