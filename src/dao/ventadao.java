
package dao;

import java.sql.*;
import conexion.CreateConnection;
import java.util.List;
import java.util.ArrayList;
import modelo.ventamodel;

public class ventadao {
    
    
   CreateConnection connFactory= new CreateConnection();
  
   
   public boolean guardar (ventamodel vm){
    
    String sql = "insert into venta (nombre_cliente,nombre_usuario,id_partido,area,cantidad) values(?,?,?,?,?)";
        
    try(Connection conn=connFactory.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql))
    {
        
        ps.setString(1, vm.getNombre_cliente());
        ps.setString(2, vm.getNombre_usuario());
        ps.setInt(3, vm.getId_partido());
        ps.setString(4, vm.getArea());
        ps.setInt(5, vm.getCantidad());
        ps.executeUpdate();    
                  
    }
    catch(SQLException e){
    e.printStackTrace();   
    }
    return false;
    }
   
   
   
   
   // creamos el metodo para poder mostrar en una tabla 
   public List<ventamodel> mostrar(){
        
        List<ventamodel> lista= new ArrayList<>();
        
        String sql="select * from venta"; // orden que le da a sql
        
        try(Connection conn=connFactory.getConnection(); //define la conexion
                PreparedStatement ps=conn.prepareStatement(sql);
                ResultSet rs=ps.executeQuery()){
            
            while(rs.next()){ //muestra los valores
                ventamodel vm= new ventamodel( //variables que tenemos en modelo
                        rs.getInt("id"),
                        rs.getString("fecha_compra"),
                        rs.getString("nombre_cliente"),
                        rs.getString("nombre_usuario"),  // error
                        rs.getInt("id_partido"),
                        rs.getString("area"),
                        rs.getInt("cantidad"),
                        rs.getInt("id_ticket")
                        
                );
                lista.add(vm);
            }

        }catch(SQLException hola){
            hola.printStackTrace();
        }
        return lista;
    } 
   
    
}
