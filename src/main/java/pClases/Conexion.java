/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pClases;
import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author rambr
 */
public class Conexion {
    
    private static final String URL = "jdbc:mysql://localhost:3306/Pension";
    private static final String USER = "root";
    private static final String PASS = "4321";
    
    public Connection getConexion(){
        Connection con = null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASS);   
        } catch(Exception e){
            System.err.println("Error de conexion: "+ e.getMessage());
        }
        return con;
    }
    
}
