package model;

public class DichVu {

    private int maDV;
    private String tenDV;
    private double donGia;
    private int thoiGian;
    private String maLoai;

    public DichVu() {
    }

    public DichVu(int maDV, String tenDV, double donGia, int thoiGian, String maLoai) {
        this.maDV = maDV;
        this.tenDV = tenDV;
        this.donGia = donGia;
        this.thoiGian = thoiGian;
        this.maLoai = maLoai;
    }

    public int getMaDV() {
        return maDV;
    }

    public void setMaDV(int maDV) {
        this.maDV = maDV;
    }

    public String getTenDV() {
        return tenDV;
    }

    public void setTenDV(String tenDV) {
        this.tenDV = tenDV;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public int getThoiGian() {
        return thoiGian;
    }

    public void setThoiGian(int thoiGian) {
        this.thoiGian = thoiGian;
    }

    public String getMaLoai() {
        return maLoai;
    }

    public void setMaLoai(String maLoai) {
        this.maLoai = maLoai;
    }
}
