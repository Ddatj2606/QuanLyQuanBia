package app.tv5_phienchoi.model;

import java.time.LocalDateTime;

/**
 * TV 5: Model ánh xạ bảng hoa_don.
 */
public class HoaDon {

    private int maHD;
    private String maBan;
    private String tenDN;
    private LocalDateTime gioBatDau;
    private LocalDateTime gioKetThuc;
    private double tienBan;
    private double tienDV;
    private double tongTien;
    private String trangThai; // MO / DA_THANH_TOAN

    public HoaDon() {
    }

    public HoaDon(int maHD, String maBan, String tenDN,
                  LocalDateTime gioBatDau, LocalDateTime gioKetThuc,
                  double tienBan, double tienDV, double tongTien, String trangThai) {
        this.maHD = maHD;
        this.maBan = maBan;
        this.tenDN = tenDN;
        this.gioBatDau = gioBatDau;
        this.gioKetThuc = gioKetThuc;
        this.tienBan = tienBan;
        this.tienDV = tienDV;
        this.tongTien = tongTien;
        this.trangThai = trangThai;
    }

    public int getMaHD() { return maHD; }
    public void setMaHD(int maHD) { this.maHD = maHD; }

    public String getMaBan() { return maBan; }
    public void setMaBan(String maBan) { this.maBan = maBan; }

    public String getTenDN() { return tenDN; }
    public void setTenDN(String tenDN) { this.tenDN = tenDN; }

    public LocalDateTime getGioBatDau() { return gioBatDau; }
    public void setGioBatDau(LocalDateTime gioBatDau) { this.gioBatDau = gioBatDau; }

    public LocalDateTime getGioKetThuc() { return gioKetThuc; }
    public void setGioKetThuc(LocalDateTime gioKetThuc) { this.gioKetThuc = gioKetThuc; }

    public double getTienBan() { return tienBan; }
    public void setTienBan(double tienBan) { this.tienBan = tienBan; }

    public double getTienDV() { return tienDV; }
    public void setTienDV(double tienDV) { this.tienDV = tienDV; }

    public double getTongTien() { return tongTien; }
    public void setTongTien(double tongTien) { this.tongTien = tongTien; }

    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
}
