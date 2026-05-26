
package dao;

import java.sql.*;
import conexion.CreateConnection;
import java.util.List;
import java.util.ArrayList;
import modelo.ticketmodel;


public class ticketdao {
    
    
   CreateConnection connFactory= new CreateConnection();
   
   
   public boolean guardar (ticketmodel tm){
    
    String sql = "insert into ticket (id_partido,area,cantidad_total,precio,estado) values(?,?,?,?,?)";
        
    try(Connection conn=connFactory.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql))
    {
        ps.setInt(1, tm.getId_partido());   
        ps.setString(2, tm.getArea());
        ps.setInt(3, tm.getCantidad_total());
        ps.setInt(4, tm.getPrecio());
        ps.setString(5, tm.getEstado());
        ps.executeUpdate();    
                  
    }
    catch(SQLException e){
    e.printStackTrace();   
    }
    return false;
    }
    
    
    
   public boolean elminar(int id){
      
    String sql="delete from ticket where id=?"; 
    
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
    
   
   
   public boolean actualizar (ticketmodel tm){
        
        String sql="update ticket set id_partido=? ,area=? ,cantidad_total=? ,precio=? ,estado=?  where id=?";
        
        try(Connection conn=connFactory.getConnection();
                PreparedStatement ps=conn.prepareStatement(sql)){
            
        ps.setInt(1, tm.getId_partido());   
        ps.setString(2, tm.getArea());
        ps.setInt(3, tm.getCantidad_total());
        ps.setInt(4, tm.getPrecio());
        ps.setString(5, tm.getEstado());
        ps.setInt(6, tm.getId());
        ps.executeUpdate();   
        
        
        
        return true;
        
    }catch (SQLException e){
    e.getStackTrace();
}   
    return false;
    
}
    
  //////////////////////////////////////////////////////////////////////////////  
   
   
   
   public List<ticketmodel> mostrar(){
        
        List<ticketmodel> lista= new ArrayList<>();
        
        String sql="select * from ticket"; // orden que le da a sql
        
        try(Connection conn=connFactory.getConnection(); //define la conexion
                PreparedStatement ps=conn.prepareStatement(sql);
                ResultSet rs=ps.executeQuery()){
            
            while(rs.next()){ //muestra los valores
                ticketmodel tm= new ticketmodel( //variables que tenemos en modelo
                        rs.getInt("id"),
                        rs.getInt("id_partido"),
                        rs.getString("area"),
                        rs.getInt("cantidad_total"),
                        rs.getInt("precio"),
                        rs.getString("estado")
                        
                );
                lista.add(tm);
            }

        }catch(SQLException hola){
            hola.printStackTrace();
        }
        return lista;
    } 
   
   
    
}
