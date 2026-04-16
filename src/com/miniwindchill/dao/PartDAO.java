package com.miniwindchill.dao;

import com.miniwindchill.db.DBConnection;
import com.miniwindchill.model.Part;
import com.miniwindchill.model.WorkflowStatus;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PartDAO {

    private Connection con = DBConnection.getConnection();

    // CREATE
    public boolean createPart(Part part) {
        String sql = "INSERT INTO parts (part_number, name, description, status, version, created_by) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, part.getPartNumber());
            ps.setString(2, part.getName());
            ps.setString(3, part.getDescription());
            ps.setString(4, part.getStatus().name());
            ps.setInt(5, part.getVersion());
            ps.setString(6, part.getCreatedBy());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error creating part: " + e.getMessage());
            return false;
        }
    }

    // READ ALL
    public List<Part> getAllParts() {
        List<Part> parts = new ArrayList<>();
        String sql = "SELECT * FROM parts";
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Part p = new Part();
                p.setId(rs.getInt("id"));
                p.setPartNumber(rs.getString("part_number"));
                p.setName(rs.getString("name"));
                p.setDescription(rs.getString("description"));
                p.setStatus(WorkflowStatus.valueOf(rs.getString("status")));
                p.setVersion(rs.getInt("version"));
                p.setCreatedBy(rs.getString("created_by"));
                parts.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching parts: " + e.getMessage());
        }
        return parts;
    }

    // READ BY ID
    public Part getPartById(int id) {
        String sql = "SELECT * FROM parts WHERE id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Part p = new Part();
                p.setId(rs.getInt("id"));
                p.setPartNumber(rs.getString("part_number"));
                p.setName(rs.getString("name"));
                p.setDescription(rs.getString("description"));
                p.setStatus(WorkflowStatus.valueOf(rs.getString("status")));
                p.setVersion(rs.getInt("version"));
                p.setCreatedBy(rs.getString("created_by"));
                return p;
            }
        } catch (SQLException e) {
            System.out.println("Error fetching part: " + e.getMessage());
        }
        return null;
    }

    // UPDATE (auto increments version)
    public boolean updatePart(int id, String newName, String newDescription) {
        String sql = "UPDATE parts SET name = ?, description = ?, version = version + 1 WHERE id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, newName);
            ps.setString(2, newDescription);
            ps.setInt(3, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error updating part: " + e.getMessage());
            return false;
        }
    }

    // UPDATE STATUS (state machine)
    public boolean updateStatus(int id, WorkflowStatus newStatus) {
        String sql = "UPDATE parts SET status = ? WHERE id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, newStatus.name());
            ps.setInt(2, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error updating status: " + e.getMessage());
            return false;
        }
    }

    // DELETE
    public boolean deletePart(int id) {
        String sql = "DELETE FROM parts WHERE id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error deleting part: " + e.getMessage());
            return false;
        }
    }
}