package com.example.tp1.model.entities;

import com.example.tp1.dao.crud;
import com.example.tp1.model.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class formationIMP implements crud<formation, String> {

    @Override
    public void create(formation obj) throws SQLException {
        Connection myConnection = DBConnection.getInstance().getConnection();
        String req = "INSERT INTO Formation VALUES(?, ?)";
        PreparedStatement pst = null;
        try {
            pst = myConnection.prepareStatement(req);
            pst.setString(1, obj.getId());
            pst.setString(2, obj.getName());

            pst.executeUpdate();
            System.out.println("Formation added with success: " + obj.getName());
        } catch (SQLException e) {
            throw new SQLException("Error creating formation: " + e.getMessage(), e);
        } finally {
            if (pst != null) pst.close();
        }
    }

    @Override
    public formation update(formation obj) throws SQLException {
        Connection myConnection = DBConnection.getInstance().getConnection();
        String req = "UPDATE Formation SET name=? WHERE id=?";
        PreparedStatement pst = null;
        try {
            pst = myConnection.prepareStatement(req);

            pst.setString(1, obj.getName());

            pst.setString(2, obj.getId());

            int rowsAffected = pst.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Formation updated with success: " + obj.getName());
                return obj;
            } else {
                return null;
            }
        } catch (SQLException e) {
            throw new SQLException("Error updating formation: " + e.getMessage(), e);
        } finally {
            if (pst != null) pst.close();
        }
    }

    @Override
    public formation delete(String id) throws SQLException {
        formation formationToDelete = get(id);
        if (formationToDelete == null) {
            return null;
        }

        Connection myConnection = DBConnection.getInstance().getConnection();
        String req = "DELETE FROM Formation WHERE id=?";
        PreparedStatement pst = null;
        try {
            pst = myConnection.prepareStatement(req);
            pst.setString(1, id);

            int rowsAffected = pst.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Formation deleted with success: " + id);
                return formationToDelete;
            } else {
                return null;
            }
        } catch (SQLException e) {
            throw new SQLException("Error deleting formation: " + e.getMessage(), e);
        } finally {
            if (pst != null) pst.close();
        }
    }

    @Override
    public formation get(String id) throws SQLException {
        Connection myConnection = DBConnection.getInstance().getConnection();
        String req = "SELECT * FROM Formation WHERE id=?";
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            pst = myConnection.prepareStatement(req);
            pst.setString(1, id);
            rs = pst.executeQuery();

            if (rs.next()) {
                formation f = new formation();
                f.setId(rs.getString("id"));
                f.setName(rs.getString("name"));
                return f;
            } else {
                return null;
            }
        } catch (SQLException e) {
            throw new SQLException("Error retrieving formation: " + e.getMessage(), e);
        } finally {
            if (rs != null) rs.close();
            if (pst != null) pst.close();
        }
    }

    @Override
    public List<formation> getAll() throws SQLException {
        List<formation> formations = new ArrayList<>();
        Connection myConnection = DBConnection.getInstance().getConnection();
        // SQL Request: SELECT id, name FROM Formation
        String req = "SELECT * FROM Formation";
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            pst = myConnection.prepareStatement(req);
            rs = pst.executeQuery();

            while (rs.next()) {
                formation f = new formation();
                f.setId(rs.getString("id"));
                f.setName(rs.getString("name"));
                formations.add(f);
            }
            return formations;
        } catch (SQLException e) {
            throw new SQLException("Error retrieving all formations: " + e.getMessage(), e);
        } finally {
            if (rs != null) rs.close();
            if (pst != null) pst.close();
        }
    }
}