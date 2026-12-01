package com.estm;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.estm.config.DbConnection;

public class Main {
    public static void main(String[] args) {
        try {
            var cn = DbConnection.getConnection();
            System.out.println("db connected");
            String sql = "SELECT id, titulaire, solde FROM compte ORDER BY id";
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            // List<Compte> accounts = new arraylist<>();

            while (rs.next()) {
                // Compte c = new Compte();
                // c.setId(rs.getInt("id"))
                // c.setName(rs.getString("titulaire"))
                // accounts.add(c)

                System.out
                        .println(rs.getInt("id") + " -- " + rs.getString("titulaire") + " - " + rs.getDouble("solde"));
                System.out.println("------------");
            }

            // return accounts;

            // insert
            String sqlIn = "INSERT INTO compte (titulaire, solde) VALUES (?, ?)";
            PreparedStatement psIn = cn.prepareStatement(sqlIn, Statement.RETURN_GENERATED_KEYS);
            psIn.setString(1, "TES333T001");
            psIn.setDouble(2, 500);
            psIn.executeUpdate();

            ResultSet keys = psIn.getGeneratedKeys();

            if (keys.next()) {
                System.out.println(keys.getInt(1));
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}