package com.securepass.service;

import com.securepass.db.Database;
import com.securepass.util.CryptoUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VaultService {

    public static void add(String site, String username, String password) {
        String sql = "INSERT INTO vault(site, username, password) VALUES(?,?,?)";

        try (Connection conn = Database.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, site);
            ps.setString(2, username);
            ps.setString(3, CryptoUtil.encrypt(password));
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<String[]> getAll() {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT * FROM vault";

        try (Connection conn = Database.connect();
             ResultSet rs = conn.createStatement().executeQuery(sql)) {

            while (rs.next()) {
                list.add(new String[]{
                        String.valueOf(rs.getInt("id")),
                        rs.getString("site"),
                        rs.getString("username"),
                        CryptoUtil.decrypt(rs.getString("password"))
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void delete(int id) {
        String sql = "DELETE FROM vault WHERE id=?";

        try (Connection conn = Database.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
