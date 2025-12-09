package com.formation.student.atelierformationetudiant.dao;

import com.formation.student.atelierformationetudiant.model.Student;
import com.formation.student.atelierformationetudiant.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    /* ============================================================
       1) Récupération des étudiants triés par ID (ordre naturel)
       ============================================================ */
    public static List<Student> getByFormation(String idFormation) {
        List<Student> list = new ArrayList<>();
        float moyenneFormation = getMoyenneFormation(idFormation);

        try {
            Connection con = DBConnection.getInstance().getConnection();

            // 🔥 sorted version
            String sql = """
                        SELECT id, name, moyenne, formation_id
                        FROM student
                        WHERE formation_id = ?
                        ORDER BY CAST(SUBSTRING(id, 2) AS UNSIGNED)
                        """;

            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, idFormation);

            ResultSet rs = st.executeQuery();
            while(rs.next()){
                list.add(new Student(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getFloat("moyenne"),
                        rs.getString("formation_id"),
                        moyenneFormation   // moyenne globale formation
                ));
            }

        }catch(Exception e){ e.printStackTrace(); }

        return list;
    }


    /* ============================================================
       2) Moyenne d'une formation
       ============================================================ */
    public static float getMoyenneFormation(String idFormation) {
        try {
            Connection con = DBConnection.getInstance().getConnection();
            String sql = "SELECT AVG(moyenne) as moy FROM student WHERE formation_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, idFormation);

            ResultSet rs = ps.executeQuery();
            if(rs.next()) return rs.getFloat("moy");

        } catch(Exception e){ e.printStackTrace(); }

        return 0;
    }


    /* ============================================================
       3) Ajouter un étudiant  (renvoie true/false)
       ============================================================ */
    public static boolean addStudent(Student s){
        try {
            Connection con = DBConnection.getInstance().getConnection();
            String sql="INSERT INTO student(id,name,moyenne,formation_id) VALUES (?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1,s.getId());
            ps.setString(2,s.getName());
            ps.setFloat(3,s.getMoyenne());
            ps.setString(4,s.getFormationId());

            ps.executeUpdate();
            return true; // ✔ insertion OK

        } catch(SQLIntegrityConstraintViolationException e){
            // 🔥 ID dupliqué → on renvoie FALSE pour que le controller affiche une alerte
            return false;

        } catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }


    /* ============================================================
       4) Supprimer un étudiant
       ============================================================ */
    public static void deleteStudent(String id){
        try{
            Connection con = DBConnection.getInstance().getConnection();
            PreparedStatement ps = con.prepareStatement("DELETE FROM student WHERE id=?");
            ps.setString(1,id);
            ps.executeUpdate();
        }catch(Exception e){ e.printStackTrace(); }
    }


    /* ============================================================
       5) Modifier un étudiant
       ============================================================ */
    public static void updateStudent(Student s){
        try{
            Connection con = DBConnection.getInstance().getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE student SET name=?, moyenne=?, formation_id=? WHERE id=?"
            );
            ps.setString(1,s.getName());
            ps.setFloat(2,s.getMoyenne());
            ps.setString(3,s.getFormationId());
            ps.setString(4,s.getId());
            ps.executeUpdate();

        }catch(Exception e){ e.printStackTrace(); }
    }

}
