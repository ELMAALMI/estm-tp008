package com.estm.config;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

import com.estm.exceptions.DBException;

public class DbConnection {
    private static Connection connection;

    public static Connection getConnection() {
        try {
            if (connection != null)
                return connection;
            // connect into the db
            // get db properties
            Properties p = gProperties("app.properties");
            connection = DriverManager.getConnection(
                    p.getProperty("app.url"),
                    p.getProperty("app.username"),
                    p.getProperty("app.password"));
            return connection;
        } catch (Exception e) {
            throw new DBException("db connection failling : " + e.getMessage());
        }
    }

    public void begin() {
        try {
            getConnection().setAutoCommit(false);
        } catch (SQLException e) {
            throw new DBException("début de transaction impossible");
        }
    }

    public void commit() {
        try {
            getConnection().commit();
            getConnection().setAutoCommit(true);
        } catch (SQLException e) {
            throw new DBException("commit impossible");
        }
    }

    public void rollback() {
        try {
            getConnection().rollback();
            getConnection().setAutoCommit(true);
        } catch (SQLException e) {
            throw new DBException("commit impossible");
        }
    }

    private static Properties gProperties(String file) {
        Properties p = new Properties();

        try {
            InputStream in = DbConnection.class.getClassLoader().getResourceAsStream(file);
            if (in == null) {
                throw new DBException("config file not found : " + file);
            }
            p.load(in);

        } catch (Exception e) {
            throw new DBException(e.getMessage());
        }
        return p;
    }

}
