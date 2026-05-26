
package dao;

import java.sql.*;
import conexion.CreateConnection;
import java.util.List;
import java.util.ArrayList;
import modelo.partidosmodel;

public class partidosdao {
    
    CreateConnection connFactory= new CreateConnection();
    
    
    
    
    public boolean guardar (partidosmodel pm){
    
    String sql = "insert into partido (equipo_local,equipo_visitante,fecha,estadio,ciudad,capacidad,estado) values(?,?,?,?,?,?,?)";
        
    try(Connection conn=connFactory.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql))
    {
           
        ps.setString(1, pm.getElocal());
        ps.setString(2, pm.getEvisitante());
        ps.setTimestamp(3, java.sql.Timestamp.valueOf(pm.getFec()));
        ps.setString(4, pm.getEst());
        ps.setString(5, pm.getCiu());
        ps.setInt(6, pm.getCap());
        ps.setString(7, pm.getSta());
        ps.executeUpdate();    
                  
    }
    catch(SQLException e){
    e.printStackTrace();   
    }
    return false;
    }
    
    
    
    
    
    public boolean elminar(int id){
      
    String sql="delete from partido where id=?"; 
    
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
    
   
    
    public boolean actualizar (partidosmodel pm){
        
        String sql="update partido set equipo_local=?, equipo_visitante=?, fecha=?, estadio=?, ciudad=?, capacidad=?, estado=? where id=?";
        
        try(Connection conn=connFactory.getConnection();
                PreparedStatement ps=conn.prepareStatement(sql)){
            
        
        
        ps.setString(1, pm.getElocal());
        ps.setString(2, pm.getEvisitante());
        ps.setTimestamp(3, java.sql.Timestamp.valueOf(pm.getFec()));
        ps.setString(4, pm.getEst());
        ps.setString(5, pm.getCiu());
        ps.setInt(6, pm.getCap());
        ps.setString(7, pm.getSta());
        ps.setInt(8, pm.getId());
        ps.executeUpdate(); 
        
        return true;
        
    }catch (SQLException e){
    e.getStackTrace();
}   
    return false;
    
}
    
    
   public List<partidosmodel> mostrar(){
        
        List<partidosmodel> lista= new ArrayList<>();
        
        String sql="select * from partido"; // orden que le da a sql
        
        try(Connection conn=connFactory.getConnection(); //define la conexion
                PreparedStatement ps=conn.prepareStatement(sql);
                ResultSet rs=ps.executeQuery()){
            
            while(rs.next()){ //muestra los valores
                partidosmodel sm= new partidosmodel( //variables que tenemos en modelo
                        rs.getInt("id"),
                        rs.getString("equipo_local"),
                        rs.getString("equipo_visitante"),
                        rs.getString("fecha"),
                        rs.getString("estadio"),
                        rs.getString("ciudad"),
                        rs.getInt("capacidad"),
                        rs.getString("estado")
                        
                );
                lista.add(sm);
            }

        }catch(SQLException hola){
            hola.printStackTrace();
        }
        return lista;
    } 
    
  
   
   
   public List<partidosmodel> buscar(int id){
        
        List<partidosmodel> lista= new ArrayList<>();
        
        String sql="select * from partido where id=?"; // orden que le da a sql
        
        try(Connection conn=connFactory.getConnection(); //define la conexion
                PreparedStatement ps=conn.prepareStatement(sql);
                ){
            
            ps.setInt(1,id);
            ResultSet rs=ps.executeQuery();
            
            while(rs.next()){ //muestra los valores
                partidosmodel sm= new partidosmodel( //variables que tenemos en modelo
                        rs.getInt("id"),
                        rs.getString("equipo_local"),
                        rs.getString("equipo_visitante"),
                        rs.getString("fecha"),
                        rs.getString("estadio"),
                        rs.getString("ciudad"),
                        rs.getInt("capacidad"),
                        rs.getString("estado")
                        
                );
                lista.add(sm);
            }

        }catch(SQLException hola){
            hola.printStackTrace();
        }
        return lista;
    } 
        
       
    
}
