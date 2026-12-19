package dao;

import connect.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.DichVu;
import model.LoaiDichVu;

public class DichVuDAO {

    public List<LoaiDichVu> getAllLoaiDichVu() {
        List<LoaiDichVu> list = new ArrayList<>();
        String sql = "SELECT maLoai, tenLoai, moTa FROM LoaiDichVu ORDER BY tenLoai";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new LoaiDichVu(
                        rs.getString("maLoai"),
                        rs.getString("tenLoai"),
                        rs.getString("moTa")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<DichVu> getAll() {
        List<DichVu> list = new ArrayList<>();
        String sql = "SELECT maDV, tenDV, donGia, thoiGian, maLoai FROM DichVu ORDER BY maDV DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<DichVu> searchByName(String keyword) {
        List<DichVu> list = new ArrayList<>();
        String sql = "SELECT maDV, tenDV, donGia, thoiGian, maLoai FROM DichVu WHERE tenDV LIKE ? ORDER BY maDV DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword.trim() + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<DichVu> filterByLoai(String maLoai) {
        List<DichVu> list = new ArrayList<>();
        String sql = "SELECT maDV, tenDV, donGia, thoiGian, maLoai FROM DichVu WHERE maLoai = ? ORDER BY maDV DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maLoai);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insert(DichVu dv) {
        String sql = "INSERT INTO DichVu (tenDV, donGia, thoiGian, maLoai) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, dv.getTenDV());
            ps.setDouble(2, dv.getDonGia());
            ps.setInt(3, dv.getThoiGian());
            ps.setString(4, dv.getMaLoai());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(DichVu dv) {
        String sql = "UPDATE DichVu SET tenDV = ?, donGia = ?, thoiGian = ?, maLoai = ? WHERE maDV = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, dv.getTenDV());
            ps.setDouble(2, dv.getDonGia());
            ps.setInt(3, dv.getThoiGian());
            ps.setString(4, dv.getMaLoai());
            ps.setInt(5, dv.getMaDV());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateGiaVaThoiGian(int maDV, double donGia, int thoiGian) {
        String sql = "UPDATE DichVu SET donGia = ?, thoiGian = ? WHERE maDV = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, donGia);
            ps.setInt(2, thoiGian);
            ps.setInt(3, maDV);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int maDV) {
        String sql = "DELETE FROM DichVu WHERE maDV = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maDV);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private DichVu mapRow(ResultSet rs) throws SQLException {
        DichVu dv = new DichVu();
        dv.setMaDV(rs.getInt("maDV"));
        dv.setTenDV(rs.getString("tenDV"));
        dv.setDonGia(rs.getDouble("donGia"));
        dv.setThoiGian(rs.getInt("thoiGian"));
        dv.setMaLoai(rs.getString("maLoai"));
        return dv;
    }
}
