/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;
import java.sql.*;

/**
 *
 * @author grgyo
 */
public class MySQLConnection implements DataConnection {
    @Override
    public Connection OpenConnection() {
        try{
            String Database = "group9_onlineapplication";
            String username = "root";
            String password = "02@saleena";
            Connection connection;
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/" + Database, username, password
            );
            if (connection == null){
                System.out.println("Not Connected");
            }
            else{
                System.out.println("Connection Successful");
            }
            return connection;
        } catch(Exception e){
            System.out.println(e);
        }
        return null;
    }
    
    public static void main(String[] args){
        MySQLConnection obj = new MySQLConnection();
        obj.OpenConnection();
    }
}

