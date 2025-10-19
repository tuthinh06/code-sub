package assignment.repository;

import assignment.entity.MayTinh;
import assignment.util.DBConnect;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MayTinhRepository {
    public List<MayTinh> getAll() {
        List<MayTinh> list = new ArrayList<>();
        String sql = "select * from may_tinh";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                MayTinh mt = new MayTinh(
                        rs.getInt("ma"),
                        rs.getString("ten"),
                        rs.getString("bo_nho"),
                        rs.getString("mau_sac"),
                        rs.getString("hang"),
                        rs.getString("mieu_ta"),
                        rs.getDouble("gia")
                );
                list.add(mt);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }


    public void insert(MayTinh p) {
        String sql = "INSERT INTO may_tinh (ten, gia, bo_nho, mau_sac, hang, mieu_ta) VALUES (?,?,?,?,?,?)";
        try (Connection con = DBConnect.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getTen());
            ps.setDouble(2, p.getGia());
            ps.setString(3, p.getBoNho());
            ps.setString(4, p.getMauSac());
            ps.setString(5, p.getHang());
            ps.setString(6, p.getMieuTa());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    public static void main(String[] args) {
        MayTinhRepository repo = new MayTinhRepository();
        List<MayTinh> lstMayTinh = repo.getAll();
        for (MayTinh maytinh : lstMayTinh){
            System.out.println(maytinh.toString());
        }
    }
}

