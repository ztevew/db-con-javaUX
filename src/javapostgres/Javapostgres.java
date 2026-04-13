/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javapostgres;
import java.sql.*;
/**
 *
 * @author stive
 */
public class Javapostgres {
    public static final String url="jdbc:postgresql://localhost:5432/ejemplojava";
    public static final String user="postgres";
   public static final String pass="0112";
   
   public Connection getConnection() throws SQLException{
       return DriverManager.getConnection(url, user, pass); 
}

public void insertarDato(String nombre){
    String sql="INSERT INTO empleado(nombre) VALUES(?)";
    try(Connection conn=getConnection();
            PreparedStatement ps=conn.prepareStatement(sql);){
        ps.setString(1, nombre);
        ps.executeUpdate();
        System.out.println("datos guardados");
    }
    catch (SQLException e) {
        System.out.println("error"+ e);
        }
    }

public ResultSet listarDatos() {
    String sql = "SELECT * FROM empleado";

    try {
        Connection conn = getConnection();
        Statement st = conn.createStatement();
        return st.executeQuery(sql);
    } catch (SQLException e) {
        System.out.println("error " + e);
        return null;
        }
    }

public void eliminarDato(int id) {
    String sql = "DELETE FROM empleado WHERE id_e = ?";

    try (Connection conn = getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, id);
        ps.executeUpdate();

    } catch (SQLException e) {
        System.out.println("error " + e);
        }
    }

public void actualizarDato(int id, String nombre) {
    String sql = "UPDATE empleado SET nombre = ? WHERE id_e = ?";

    try (Connection conn = getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, nombre);
        ps.setInt(2, id);
        ps.executeUpdate();

    } catch (SQLException e) {
        System.out.println("error " + e);
        }
    }

public void llave(int llave){
    String sql="INSERT INTO empleado(nombre) VALUES(?)";
    try(Connection conn=getConnection();
            PreparedStatement ps=conn.prepareStatement(sql);){
        ps.setInt(1, llave);
        ps.executeUpdate();
        System.out.println("datos guardados");
         }
    catch (SQLException e) {
        System.out.println("error"+ e);
        }
    }
}
