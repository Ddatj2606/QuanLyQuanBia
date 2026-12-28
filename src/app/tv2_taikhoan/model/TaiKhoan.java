package app.tv2_taikhoan.model;

/**
 * TV 2: Model ánh xạ bảng taikhoan.
 */
public class TaiKhoan {

    private String tenDN;
    private String salt;
    private String matKhau;
    private String hoTen;
    private String vaiTro;     // ADMIN / NHAN_VIEN
    private String trangThai;  // HOAT_DONG / BI_KHOA

    public TaiKhoan() {
    }

    public TaiKhoan(String tenDN, String salt, String matKhau,
                    String hoTen, String vaiTro, String trangThai) {
        this.tenDN = tenDN;
        this.salt = salt;
        this.matKhau = matKhau;
        this.hoTen = hoTen;
        this.vaiTro = vaiTro;
        this.trangThai = trangThai;
    }

    public String getTenDN() { return tenDN; }
    public void setTenDN(String tenDN) { this.tenDN = tenDN; }

    public String getSalt() { return salt; }
    public void setSalt(String salt) { this.salt = salt; }

    public String getMatKhau() { return matKhau; }
    public void setMatKhau(String matKhau) { this.matKhau = matKhau; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public String getVaiTro() { return vaiTro; }
    public void setVaiTro(String vaiTro) { this.vaiTro = vaiTro; }

    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
}
