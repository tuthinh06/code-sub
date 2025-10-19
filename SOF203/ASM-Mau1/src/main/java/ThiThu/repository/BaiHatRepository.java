package ThiThu.repository;

import ThiThu.entity.BaiHat;
import ThiThu.util.DBConnect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class BaiHatRepository {

    public List<BaiHat> getAll() {
        List<BaiHat> list = new ArrayList<>();
        String sql = "SELECT * FROM bai_hat";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                BaiHat bh = new BaiHat();
                bh.setId(rs.getInt("id"));
                bh.setTenBaiHat(rs.getString("ten_bai_hat"));
                bh.setTenTacGia(rs.getString("ten_tac_gia"));
                bh.setThoiLuong(rs.getInt("thoi_luong"));
                bh.setNgaySanXuat(rs.getDate("ngay_san_xuat"));
                bh.setGia(rs.getDouble("gia"));
                bh.setCaSiId(rs.getInt("ca_si_id"));
                bh.setPhatHanhDia(rs.getBoolean("phat_hanh_dia"));
                bh.setNgayRaMat(rs.getDate("ngay_ra_mat"));
                list.add(bh);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void insert(BaiHat p) {
        String sql = "INSERT INTO bai_hat " +
                "(ten_bai_hat, ten_tac_gia, thoi_luong, ngay_san_xuat, gia, ca_si_id, phat_hanh_dia, ngay_ra_mat) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getTenBaiHat());
            ps.setString(2, p.getTenTacGia());
            ps.setInt(3, p.getThoiLuong());
            ps.setDate(4, new Date(p.getNgaySanXuat().getTime()));
            ps.setDouble(5, p.getGia());
            ps.setInt(6, p.getCaSiId());
            ps.setBoolean(7, p.isPhatHanhDia());
            ps.setDate(8, new Date(p.getNgayRaMat().getTime()));

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        BaiHatRepository repo = new BaiHatRepository();
        List<BaiHat> list = repo.getAll();
        for (BaiHat baihat : list) {
            System.out.println(baihat.toString());
        }
    }
}
