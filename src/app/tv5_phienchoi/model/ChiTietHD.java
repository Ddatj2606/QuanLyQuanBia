package app.tv5_phienchoi.model;

/**
 * TV 5: Model ánh xạ bảng ct_hoa_don (kèm tenDV để hiển thị lên JTable).
 */
public class ChiTietHD {

    private int maHD;
    private String maDV;
    private String tenDV;
    private int soLuong;
    private double donGia;

    public ChiTietHD() {
    }

    public ChiTietHD(int maHD, String maDV, String tenDV, int soLuong, double donGia) {
        this.maHD = maHD;
        this.maDV = maDV;
        this.tenDV = tenDV;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public int getMaHD() { return maHD; }
    public void setMaHD(int maHD) { this.maHD = maHD; }

    public String getMaDV() { return maDV; }
    public void setMaDV(String maDV) { this.maDV = maDV; }

    public String getTenDV() { return tenDV; }
    public void setTenDV(String tenDV) { this.tenDV = tenDV; }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) { this.donGia = donGia; }
}
