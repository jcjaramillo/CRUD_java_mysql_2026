package com.mycompany.crud_java_mysql_2026;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author jcarl
 */
public class CProductos {
    
    //METODO AGREGAR
    public void AgregarProducto(JTextField nombreProducto, JTextArea descripcionProducto, JTextField precioProducto){ //3 atributos de la bd para añadir
        //para agregar producto se necesita conexion 
        CConexion_BD objetoConexion = new CConexion_BD();
        //para poder utilizar los getters y setters de productos
        EntidadProducto objetoEntidadProducto = new EntidadProducto();
        //consulta de insert
        String consulta = "insert into productos(nombreProducto, descripcionProducto, precioProducto) values(?,?,?);";
        
        try {
            //se llama al objetoEntidadProducto y como se le asignara un nombre, se llama al set
            objetoEntidadProducto.setNombreProducto(nombreProducto.getText());
            objetoEntidadProducto.setDescripcionProducto(descripcionProducto.getText());
            objetoEntidadProducto.setPrecioProducto(Double.parseDouble(precioProducto.getText())); //transformar double o int a string
            
            /*La interfaz CallableStatement permite la utilización
               de sentencias SQL para llamar a procedimientos almacenados.
               Se llama al objetoConexion junto con la funcion establecerConexion*/
            CallableStatement cs = objetoConexion.establecerConexion().prepareCall(consulta);
            /*se llama al objeto anterior cs y como anteriormente 
               se le asigno nombre con set, ahora se usa el get para obtener.
               Este es para el primer argumento (nombreProducto.*/
               cs.setString(1, objetoEntidadProducto.getNombreProducto());
               //2do argumento descripcionProducto
               cs.setString(2, objetoEntidadProducto.getDescripcionProducto());
               //3er argumento precioProducto(setDouble)
               cs.setDouble(3, objetoEntidadProducto.getPrecioProducto());
               
               //ejecutar consulta
               cs.execute();
               
               JOptionPane.showMessageDialog(null, "Se guardo correctamente!");
               //se puede añadir SQLException para que la excepcion sea mas clara al ser tipo sql
        } catch (SQLException e) {
            
            JOptionPane.showMessageDialog(null, "No se guardo correctamente, Error : "+e.toString());
            //abrir conexion para añadir, cerrar para despues de
        } finally {
            objetoConexion.CerrarConexion();
        }
    }
    
    //METODO MOSTRAR
    public void MostrarProductos(JTable tablaTotalProductos){ //solo argumento JTable para mostrar en la tabla
        //para agregar producto se necesita conexion 
        CConexion_BD objetoConexion = new CConexion_BD();
        //para poder utilizar los getters y setters de productos
        EntidadProducto objetoEntidadProducto = new EntidadProducto();
        //consulta de select
        String consulta = "select productos.id, productos.nombreProducto, productos.descripcionProducto, productos.precioProducto from productos;";
        
        //realizar modelo de la tabla
        DefaultTableModel modelo = new DefaultTableModel();
        //crear modelo de columnas
        modelo.addColumn("id");
        modelo.addColumn("NombreProducto");
        modelo.addColumn("DescripcionProducto");
        modelo.addColumn("PrecioProducto");
        //se asigna el modelo a la tabla
        tablaTotalProductos.setModel(modelo);
       
        try {
            /*se usa un statement normal, se utiliza para enviar 
            sentencias SQL estáticas a una base de datos relacional
            y obtener los resultados generados.*/
            Statement st = objetoConexion.establecerConexion().createStatement();
            /*El resultSet es para almacenar, navegar y manipular los datos 
            resultantes de una consulta SQL (SELECT) 
            realizada a una base de datos relacional.*/
            ResultSet rs = st.executeQuery(consulta);
            //Recorrer los datos y colocarlos en la tabla
            while (rs.next()) { //si se ejecuta el rs sin inconvenientes..
                //se asigna id al objeto y se obtiene por id para mostrar
                objetoEntidadProducto.setId(rs.getInt("id"));
                //lo mismo para los demas
                objetoEntidadProducto.setNombreProducto(rs.getString("nombreProducto"));
                objetoEntidadProducto.setDescripcionProducto(rs.getString("descripcionProducto"));
                objetoEntidadProducto.setPrecioProducto(rs.getDouble("precioProducto"));
                //colocar filas en la tabla
                modelo.addRow(new Object[]{objetoEntidadProducto.getId(), objetoEntidadProducto.getNombreProducto(), objetoEntidadProducto.getDescripcionProducto(), objetoEntidadProducto.getPrecioProducto()});
            }
            //para las filas y contenido
            tablaTotalProductos.setModel(modelo);
            
            //se puede añadir SQLException para que la excepcion sea mas clara al ser tipo sql
        } catch (SQLException e) {
            
            JOptionPane.showMessageDialog(null, "Error al mostrar los datos, Error : "+e.toString());
            //abrir conexion para añadir, cerrar para despues de
        } finally {
            objetoConexion.CerrarConexion();
        }
    }
    
    //METODO PARA SELECCIONAR PRODUCTO PARA MODIFICAR
    public void Seleccionar(JTable totalProductos, JTextField id, JTextField nombreProducto, JTextArea descripcionProducto, JTextField precioProducto){ //se colocan los elementos que van a actuar al seleccionarse
        //se crea una variable y se ocupa getselectedrow()
        int fila = totalProductos.getSelectedRow();
        //try catch para verificar al seleccionar fila,si se selecciona 1 fila,los datos pasan a los jtexfield para poder ser modificados.
        try {
            if (fila >= 0) {
                id.setText(totalProductos.getValueAt(fila, 0).toString()); //columna 0 porque desde ahi empieza a seleccioanarse el id. Se utiliza getvalueat para obtener el valor (objeto) almacenado en una celda específica de una tabla, identificada por su índice de fila y columna.
                nombreProducto.setText(totalProductos.getValueAt(fila, 1).toString());
                descripcionProducto.setText(totalProductos.getValueAt(fila, 2).toString());
                precioProducto.setText(totalProductos.getValueAt(fila, 3).toString());
            }
        } catch (Exception e) {
            
            JOptionPane.showMessageDialog(null, "Error al seleccionar, Error : "+e.toString());
        }
    }
    
    //METODO MODIFICAR (copiado de metodo agregar)
     public void ModificarProducto(JTextField id, JTextField nombreProducto, JTextArea descripcionProducto, JTextField precioProducto){ //se añade jtexfield id
        //para agregar producto se necesita conexion 
        CConexion_BD objetoConexion = new CConexion_BD();
        //para poder utilizar los getters y setters de productos
        EntidadProducto objetoEntidadProducto = new EntidadProducto();
        //consulta de insert
        String consulta = "update productos set productos.nombreProducto = ?, productos.descripcionProducto = ?, productos.precioProducto = ? where productos.id = ?;";
        
        try {
            //se llama al objetoEntidadProducto y como se le asignara un nombre, se llama al set
            objetoEntidadProducto.setId(Integer.parseInt(id.getText())); // se añade id / transformar id a int
            objetoEntidadProducto.setNombreProducto(nombreProducto.getText());
            objetoEntidadProducto.setDescripcionProducto(descripcionProducto.getText());
            objetoEntidadProducto.setPrecioProducto(Double.parseDouble(precioProducto.getText())); //transformar double o int a string
            
            /*La interfaz CallableStatement permite la utilización
               de sentencias SQL para llamar a procedimientos almacenados.
               Se llama al objetoConexion junto con la funcion establecerConexion*/
            CallableStatement cs = objetoConexion.establecerConexion().prepareCall(consulta);
            /*se llama al objeto anterior cs y como anteriormente 
               se le asigno nombre con set, ahora se usa el get para obtener.
               Este es para el primer argumento (nombreProducto.*/
               cs.setString(1, objetoEntidadProducto.getNombreProducto());
               //2do argumento descripcionProducto
               cs.setString(2, objetoEntidadProducto.getDescripcionProducto());
               //3er argumento precioProducto(setDouble)
               cs.setDouble(3, objetoEntidadProducto.getPrecioProducto());
               //se añade 4to argumento para el id
               cs.setInt(4, objetoEntidadProducto.getId());
               
               //ejecutar consulta
               cs.execute();
               
               JOptionPane.showMessageDialog(null, "Se modifico correctamente!");
               //se puede añadir SQLException para que la excepcion sea mas clara al ser tipo sql
        } catch (SQLException e) {
            
            JOptionPane.showMessageDialog(null, "No se modifico correctamente, Error : "+e.toString());
            //abrir conexion para añadir, cerrar para despues de
        } finally {
            objetoConexion.CerrarConexion();
        }
    }
     
     //METODO PARA LIMPIAR CAMPOS
     public void LimpiarCamposProductos(JTextField id, JTextField nombreProducto, JTextArea descripcionProducto, JTextField precioProducto){ //se puede pegar los argumentos de modificar
         //se puede colocar "" o null para dejar los campos vacios
         id.setText("");
         nombreProducto.setText("");
         descripcionProducto.setText("");
         precioProducto.setText("");
      
     }
     
     //METODO ELIMINAR (pegado de metodo modificar)
     public void EliminarProducto(JTextField id){ //se deja solo argumento id para eliminacion
        //para agregar producto se necesita conexion 
        CConexion_BD objetoConexion = new CConexion_BD();
        //para poder utilizar los getters y setters de productos
        EntidadProducto objetoEntidadProducto = new EntidadProducto();
        //consulta de insert
        String consulta = "delete from productos where productos.id = ?;";
        
        try {
            //se llama al objetoEntidadProducto y como se le asignara un nombre, se llama al set
            //SE DEJA SOLO EL DEL ID
            objetoEntidadProducto.setId(Integer.parseInt(id.getText())); // se añade id / transformar id a int
            //objetoEntidadProducto.setNombreProducto(nombreProducto.getText());
            //objetoEntidadProducto.setDescripcionProducto(descripcionProducto.getText());
            //objetoEntidadProducto.setPrecioProducto(Double.parseDouble(precioProducto.getText())); //transformar double o int a string
            
            /*La interfaz CallableStatement permite la utilización
               de sentencias SQL para llamar a procedimientos almacenados.
               Se llama al objetoConexion junto con la funcion establecerConexion*/
            CallableStatement cs = objetoConexion.establecerConexion().prepareCall(consulta);
            /*se llama al objeto anterior cs y como anteriormente 
               se le asigno nombre con set, ahora se usa el get para obtener.
               Este es para el primer argumento (nombreProducto.*/
               //cs.setString(1, objetoEntidadProducto.getNombreProducto());
               //2do argumento descripcionProducto
               //cs.setString(2, objetoEntidadProducto.getDescripcionProducto());
               //3er argumento precioProducto(setDouble)
               //cs.setDouble(3, objetoEntidadProducto.getPrecioProducto());
               //se añade 4to argumento para el id
               cs.setInt(1, objetoEntidadProducto.getId());
               
               //ejecutar consulta
               cs.execute();
               
               JOptionPane.showMessageDialog(null, "Se elimino correctamente!");
               //se puede añadir SQLException para que la excepcion sea mas clara al ser tipo sql
        } catch (SQLException e) {
            
            JOptionPane.showMessageDialog(null, "No se pudo eliminar correctamente, Error : "+e.toString());
            //abrir conexion para añadir, cerrar para despues de
        } finally {
            objetoConexion.CerrarConexion();
        }
    }
     
     
     
} 
