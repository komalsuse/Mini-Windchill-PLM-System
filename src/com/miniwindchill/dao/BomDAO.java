package com.miniwindchill.dao;

import com.miniwindchill.db.DBConnection;
import com.miniwindchill.model.BomItem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BomDAO {

    private Connection con = DBConnection.getConnection();

    // ADD BOM ITEM
    public boolean addBomItem(BomItem item) {
        String sql = "INSERT INTO bom_items (parent_part_id, child_part_id, quantity, find_number) VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, item.getParentPartId());
            ps.setInt(2, item.getChildPartId());
            ps.setInt(3, item.getQuantity());
            ps.setString(4, item.getFindNumber());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error adding BOM item: " + e.getMessage());
            return false;
        }
    }

    // GET BOM FOR A PARENT PART
    public List<BomItem> getBomByParentId(int parentId) {
        List<BomItem> items = new ArrayList<>();
        String sql = "SELECT b.*, p.name as child_name, p.part_number as child_part_number " +
                "FROM bom_items b JOIN parts p ON b.child_part_id = p.id " +
                "WHERE b.parent_part_id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, parentId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                BomItem item = new BomItem();
                item.setId(rs.getInt("id"));
                item.setParentPartId(rs.getInt("parent_part_id"));
                item.setChildPartId(rs.getInt("child_part_id"));
                item.setQuantity(rs.getInt("quantity"));
                item.setFindNumber(rs.getString("find_number"));
                System.out.println("  → Child: " + rs.getString("child_part_number") +
                        " | " + rs.getString("child_name") +
                        " | Qty: " + rs.getInt("quantity"));
                items.add(item);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching BOM: " + e.getMessage());
        }
        return items;
    }

    // DELETE BOM ITEM
    public boolean deleteBomItem(int id) {
        String sql = "DELETE FROM bom_items WHERE id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error deleting BOM item: " + e.getMessage());
            return false;
        }
    }
}