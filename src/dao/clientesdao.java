
package dao;

import java.sql.*;
import conexion.CreateConnection;
import java.util.List;
import java.util.ArrayList;
import modelo.clientesmodel;

public class clientesdao {
    
    
    CreateConnection connFactory= new CreateConnection();
    
    
    
    public boolean guardar (clientesmodel cm){
    
    String sql = "insert into cliente (nombre,apellido,telefono,email,direccion) values(?,?,?,?,?)";
        
    try(Connection conn=connFactory.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql))
    {
           
        ps.setString(1, cm.getNombre());
        ps.setString(2, cm.getApellido());
        ps.setInt(3, cm.getTelefono());
        ps.setString(4, cm.getEmail());
        ps.setString(5, cm.getDireccion());
        ps.executeUpdate();    
                  
    }
    catch(SQLException e){
    e.printStackTrace();   
    }
    return false;
    }
    
    
    
    public boolean elminar(int id){
      
    String sql="delete from cliente where id=?"; 
    
    try(Connection conn=connFactory.getConnection();
                PreparedStatement ps=conn.prepareStatement(sql)){

            ps.setInt(1, id);
            ps.executeUpdate();

            return true;
        }catch(SQLException e){
            e.printStackTrace();
        }
        return false;   
    }
    
    
 
    public boolean actualizar (clientesmodel cm){
        
        String sql="update cliente set nombre=?, apellido=?, telefono=?, email=?, direccion=? where id=?";
        
        try(Connection conn=connFactory.getConnection();
                PreparedStatement ps=conn.prepareStatement(sql)){
            
        ps.setString(1, cm.getNombre());
        ps.setString(2, cm.getApellido());
        ps.setInt(3, cm.getTelefono());
        ps.setString(4, cm.getEmail());
        ps.setString(5, cm.getDireccion());
        ps.setInt(6, cm.getId());
        ps.executeUpdate();   
        
        
        
        return true;
        
    }catch (SQLException e){
    e.getStackTrace();
}   
    return false;
    
}
    
   
    
    ////////////////////////////////////////////////////////////////////////////
    
    
    
    public List<clientesmodel> mostrar(){
        
        List<clientesmodel> lista= new ArrayList<>();
        
        String sql="select * from cliente"; // orden que le da a sql
        
        try(Connection conn=connFactory.getConnection(); //define la conexion
                PreparedStatement ps=conn.prepareStatement(sql);
                ResultSet rs=ps.executeQuery()){
            
            while(rs.next()){ //muestra los valores
                clientesmodel cm= new clientesmodel( //variables que tenemos en modelo
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getInt("telefono"),
                        rs.getString("email"),
                        rs.getString("direccion")
                        
                        
                );
                lista.add(cm);
            }

        }catch(SQLException hola){
            hola.printStackTrace();
        }
        return lista;
    } 
    
    
    
    public List<clientesmodel> buscar(String nombre){
        
        List<clientesmodel> lista= new ArrayList<>();
        
        String sql="select * from cliente where nombre=?"; // orden que le da a sql
        
        try(Connection conn=connFactory.getConnection(); //define la conexion
                PreparedStatement ps=conn.prepareStatement(sql);
                ){
            
            ps.setString(1,nombre);
            ResultSet rs=ps.executeQuery();
            
            while(rs.next()){ //muestra los valores
                clientesmodel cm= new clientesmodel( //variables que tenemos en modelo
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getInt("telefono"),
                        rs.getString("email"),
                        rs.getString("direccion")
                        
                );
                lista.add(cm);
            }

        }catch(SQLException hola){
            hola.printStackTrace();
        }
        return lista;
    } 
    
}
