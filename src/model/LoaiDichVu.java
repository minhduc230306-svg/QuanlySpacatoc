package model;

import java.util.Objects;

public class LoaiDichVu {
    private String maLoai;
    private String tenLoai;
    private String moTa;

    public LoaiDichVu() {
    }

    public LoaiDichVu(String maLoai, String tenLoai) {
        this.maLoai = maLoai;
        this.tenLoai = tenLoai;
    }

    public LoaiDichVu(String maLoai, String tenLoai, String moTa) {
        this.maLoai = maLoai;
        this.tenLoai = tenLoai;
        this.moTa = moTa;
    }

    public String getMaLoai() {
        return maLoai;
    }

    public void setMaLoai(String maLoai) {
        this.maLoai = maLoai;
    }

    public String getTenLoai() {
        return tenLoai;
    }

    public void setTenLoai(String tenLoai) {
        this.tenLoai = tenLoai;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    @Override
    public String toString() {
        // Phù hợp khi đưa trực tiếp vào JComboBox trên giao diện Swing
        return tenLoai != null ? tenLoai : maLoai;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LoaiDichVu that)) return false;
        return Objects.equals(maLoai, that.maLoai);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maLoai);
    }
}
