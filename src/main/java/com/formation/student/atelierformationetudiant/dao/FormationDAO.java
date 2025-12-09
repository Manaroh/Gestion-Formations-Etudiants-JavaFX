package com.formation.student.atelierformationetudiant.dao;

import com.formation.student.atelierformationetudiant.model.Formation;
import com.formation.student.atelierformationetudiant.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FormationDAO {

    /** 🔹 Récupérer toutes les formations (ComboBox + Table) */
    public static List<Formation> getAll() {
        List<Formation> formations = new ArrayList<>();

        try {
            Connection con = DBConnection.getInstance().getConnection();
            String sql = "SELECT id, name FROM formation";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                formations.add(new Formation(
                        rs.getString("id"),
                        rs.getString("name")
                ));
            }

        } catch (Exception e) { e.printStackTrace(); }

        return formations;
    }

    /** 🔹 Ajouter une formation */
    public static void add(Formation f){
        try{
            Connection con = DBConnection.getInstance().getConnection();
            String sql="INSERT INTO formation(id,name) VALUES (?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,f.getId());
            ps.setString(2,f.getName());
            ps.executeUpdate();

            System.out.println("✔ Formation ajoutée !");
        }catch(Exception e){ e.printStackTrace();}
    }

    /** 🔹 Modifier une formation */
    public static void update(String id,String name){
        try{
            Connection con=DBConnection.getInstance().getConnection();
            PreparedStatement ps=con.prepareStatement(
                    "UPDATE formation SET name=? WHERE id=?"
            );
            ps.setString(1,name);
            ps.setString(2,id);
            ps.executeUpdate();

            System.out.println("✔ Formation modifiée !");
        }catch(Exception e){ e.printStackTrace();}
    }

    /** 🔹 Supprimer une formation */
    public static void delete(String id){
        try{
            Connection con=DBConnection.getInstance().getConnection();
            PreparedStatement ps=con.prepareStatement(
                    "DELETE FROM formation WHERE id=?"
            );
            ps.setString(1,id);
            ps.executeUpdate();

            System.out.println("✔ Formation supprimée !");
        }catch(Exception e){ e.printStackTrace();}
    }
}
