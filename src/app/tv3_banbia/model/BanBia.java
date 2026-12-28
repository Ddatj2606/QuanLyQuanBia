package app.tv3_banbia.model;

/**
 * TV 3: Model ánh xạ bảng ban_bia.
 */
public class BanBia {

    private String maBan;
    private String tenBan;
    private String loaiBan;    // Pool / Carom / Snooker / VIP
    private double giaGio;
    private String trangThai;  // TRONG / DANG_CHOI / BAO_TRI

    public BanBia() {
    }

    public BanBia(String maBan, String tenBan, String loaiBan,
                  double giaGio, String trangThai) {
        this.maBan = maBan;
        this.tenBan = tenBan;
        this.loaiBan = loaiBan;
        this.giaGio = giaGio;
        this.trangThai = trangThai;
    }

    public String getMaBan() { return maBan; }
    public void setMaBan(String maBan) { this.maBan = maBan; }

    public String getTenBan() { return tenBan; }
    public void setTenBan(String tenBan) { this.tenBan = tenBan; }

    public String getLoaiBan() { return loaiBan; }
    public void setLoaiBan(String loaiBan) { this.loaiBan = loaiBan; }

    public double getGiaGio() { return giaGio; }
    public void setGiaGio(double giaGio) { this.giaGio = giaGio; }

    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
}
