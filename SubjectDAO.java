/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.lab.dao;

import com.lab.bean.SubjectBean;
import java.sql.*;
import java.util.*;

public class SubjectDAO {

    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/lab7_db",
                "root",
                "1168/Thiru"
        );
    }

    // CREATE
    public boolean addSubject(SubjectBean s) {
        try (Connection conn = getConnection()) {

            String sql = "INSERT INTO registered_subjects (matric_no, subject_code, subject_name) VALUES (?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, s.getMatricNo());
            ps.setString(2, s.getSubjectCode());
            ps.setString(3, s.getSubjectName());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // READ
    public List<SubjectBean> getSubjects(String matricNo) {

        List<SubjectBean> list = new ArrayList<>();

        try (Connection conn = getConnection()) {

            String sql = "SELECT * FROM registered_subjects WHERE matric_no=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, matricNo);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                SubjectBean s = new SubjectBean();

                s.setId(rs.getInt("id"));
                s.setMatricNo(rs.getString("matric_no"));
                s.setSubjectCode(rs.getString("subject_code"));
                s.setSubjectName(rs.getString("subject_name"));

                list.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // UPDATE
    public boolean updateSubject(SubjectBean s) {

        try (Connection conn = getConnection()) {

            String sql = "UPDATE registered_subjects SET subject_code=?, subject_name=? WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, s.getSubjectCode());
            ps.setString(2, s.getSubjectName());
            ps.setInt(3, s.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // DELETE
    public boolean deleteSubject(int id) {

        try (Connection conn = getConnection()) {

            String sql = "DELETE FROM registered_subjects WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}