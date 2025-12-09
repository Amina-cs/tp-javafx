package com.example.tp1.model.entities;
import com.example.tp1.dao.crud;
import com.example.tp1.model.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class studentIMP implements crud<student,String> {
    @Override
    public void create(student obj) throws SQLException{
        Connection Myconnection= DBConnection.getInstance().getConnection();
        String Req="insert into Student values(?,?,?,?)";
        PreparedStatement pst=null;
        try {
            pst = Myconnection.prepareStatement(Req);
            pst.setString(1,obj.getId());
            pst.setString(2, obj.getName());
            pst.setDouble(3,obj.getMoyenne());
            pst.setString(4,obj.getFormationId()
            );
            pst.executeUpdate();
            System.out.println("Added with success");
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }


    }
    @Override
    public student update(student obj) throws SQLException {
        Connection myConnection = DBConnection.getInstance().getConnection();
        String req = "UPDATE Student SET name=?, moyenne=?, formation_id=? WHERE id=?";
        PreparedStatement pst = null;
        try {
            pst = myConnection.prepareStatement(req);

            // Set values for the fields to be updated
            pst.setString(1, obj.getName());
            pst.setDouble(2, obj.getMoyenne());
            pst.setString(3, obj.getFormationId());

            // Set the ID for the WHERE clause
            pst.setString(4, obj.getId());

            int rowsAffected = pst.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Updated with success: " + obj.getName());
                return obj;
            } else {
                return null;
            }
        } catch (SQLException e) {
            throw new SQLException("Error updating student: " + e.getMessage(), e);
        } finally {
            if (pst != null) pst.close();
        }
    }

    @Override
    public student delete(String id) throws SQLException {
        student studentToDelete = get(id);
        if (studentToDelete == null) {
            return null;
        }

        Connection myConnection = DBConnection.getInstance().getConnection();
        String req = "DELETE FROM Student WHERE id=?";
        PreparedStatement pst = null;
        try {
            pst = myConnection.prepareStatement(req);
            pst.setString(1, id);

            int rowsAffected = pst.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Deleted with success: " + id);
                return studentToDelete; // Return the deleted object
            } else {
                return null;
            }
        } catch (SQLException e) {
            throw new SQLException("Error deleting student: " + e.getMessage(), e);
        } finally {
            if (pst != null) pst.close();
        }
    }

    @Override
    public student get(String id) throws SQLException {
        Connection myConnection = DBConnection.getInstance().getConnection();
        String req = "SELECT * FROM Student WHERE id=?";
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            pst = myConnection.prepareStatement(req);
            pst.setString(1, id);
            rs = pst.executeQuery();

            if (rs.next()) {
                student s = new student();
                s.setId(rs.getString("id"));
                s.setName(rs.getString("name"));
                s.setMoyenne(rs.getDouble("moyenne"));
                s.setFormationId(rs.getString("formation_id"));
                return s;
            } else {
                return null;
            }
        } catch (SQLException e) {
            throw new SQLException("Error retrieving student: " + e.getMessage(), e);
        } finally {
            if (rs != null) rs.close();
            if (pst != null) pst.close();
        }
    }
    @Override
    public List<student> getAll() throws SQLException {
        List<student> students = new ArrayList<>();
        Connection myConnection = DBConnection.getInstance().getConnection();
        String req = "SELECT * FROM Student";
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            pst = myConnection.prepareStatement(req);
            rs = pst.executeQuery();

            while (rs.next()) {
                student s = new student();
                s.setId(rs.getString("id"));
                s.setName(rs.getString("name"));
                s.setMoyenne(rs.getDouble("moyenne"));
                s.setFormationId(rs.getString("formation_id"));
                students.add(s);
            }
            return students;
        } catch (SQLException e) {
            throw new SQLException("Error retrieving all students: " + e.getMessage(), e);
        } finally {
            if (rs != null) rs.close();
            if (pst != null) pst.close();
        }
    }
    // Dans studentIMP.java
    public List<student> getStudentsByFormationId(String formationId) throws SQLException {
        List<student> students = new ArrayList<>();
        Connection myConnection = DBConnection.getInstance().getConnection();
        String req = "SELECT * FROM Student WHERE formation_id = ?"; // Requête SQL
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            pst = myConnection.prepareStatement(req);
            pst.setString(1, formationId);
            rs = pst.executeQuery();

            while (rs.next()) {
                // Mappage des données vers l'objet student
                student s = new student();
                s.setId(rs.getString("id"));
                s.setName(rs.getString("name"));
                s.setMoyenne(rs.getDouble("moyenne"));
                s.setFormationId(rs.getString("formation_id"));
                students.add(s);
            }
            return students;
        } finally {
            if (rs != null) rs.close();
            if (pst != null) pst.close();
        }
    }
    // Dans studentIMP.java
    public double calculateFormationAverage(String formationId) throws SQLException {
        Connection myConnection = DBConnection.getInstance().getConnection();
        String req = "SELECT AVG(moyenne) AS avg_moyenne FROM Student WHERE formation_id = ?"; // Requête SQL AVG
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            pst = myConnection.prepareStatement(req);
            pst.setString(1, formationId);
            rs = pst.executeQuery();

            if (rs.next()) {
                return rs.getDouble("avg_moyenne");
            }
            return 0.0; // Retourne 0 si aucune moyenne n'est trouvée
        } finally {
            if (rs != null) rs.close();
            if (pst != null) pst.close();
        }
    }
}




