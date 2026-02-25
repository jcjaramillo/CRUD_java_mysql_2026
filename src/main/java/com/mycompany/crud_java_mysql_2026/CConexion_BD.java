package com.mycompany.crud_java_mysql_2026;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

/**
 *
 * @author jcarl
 */
public class CConexion_BD {
    
    //crear variable connection
    Connection conectar = null;
    //variables credenciales
    String usuario = "root";
    String contrasena = "";
    String bd = "bd_productos";
    String ip = "localhost";
    String puerto = "3306";
    
    //concatenarlos
    String cadena = "jdbc:mysql://"+ip+":"+puerto+"/"+bd;
    
    //funcion para establecer conexion
    public Connection establecerConexion(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            //llamado de variable conectar
            conectar = DriverManager.getConnection(cadena, usuario, contrasena);
            //JOptionPane.showMessageDialog(null, "Conexion exitosa!"); //se puede comentar despues de probar conexion a bd y revisar programa.
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No hubo conexion! Error : "+e.toString());
        }
        return conectar;
    }
    //funcion para cuando se deje de utilizar conexion (ingreso de datos)
    public void CerrarConexion(){
        try {
            //si conectar es distinto a nulo y diferente al estar cerrado
            if (conectar != null && !conectar.isClosed() ) {
                conectar.close();
                //JOptionPane.showMessageDialog(null, "Conexion cerrada!"); //se puede comentar despues de probar conexion a bd y revisar programa.
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se pudo cerrar la conexion, Error : "+e.toString());
        }
    }
}
