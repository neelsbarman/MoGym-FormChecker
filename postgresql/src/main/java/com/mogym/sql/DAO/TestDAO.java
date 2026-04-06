package com.mogym.sql.DAO;

import com.mogym.sql.config.DatabaseConnection;
import com.mogym.sql.model.test;
import java.util.ArrayList;
import java.util.List; 
import java.sql.*; 


public class TestDAO {

    // ✅ INSERT
    public void insert(test t) throws Exception {
        String sql = "INSERT INTO TEST (NAME) VALUES (?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, t.getName());
            ps.executeUpdate();
        }
    }

    // ✅ GET ALL
    public List<test> getAll() throws Exception {
        String sql = "SELECT * FROM TEST";
        List<test> list = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                test t = new test();
                t.setId(rs.getInt("id"));
                t.setName(rs.getString("name"));

                list.add(t);
            }
        }

        return list;
    }

    // ✅ UPDATE
    public void update(test t) throws Exception {
        String sql = "UPDATE TEST SET NAME = ? WHERE ID = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, t.getName());
            ps.setInt(2, t.getId());

            ps.executeUpdate();
        }
    }

    // ✅ DELETE
    public void delete(int id) throws Exception {
        String sql = "DELETE FROM TEST WHERE ID = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
