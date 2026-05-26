
package dao;

import java.sql.*;
import conexion.CreateConnection;
import java.util.List;
import java.util.ArrayList;
import modelo.usuariosmodel;

public class usuariosdao {
    
    
    CreateConnection connFactory = new CreateConnection();
    
    
    public boolean guardar (usuariosmodel um){
    
    String sql = "insert into usuario (username,password,rol,estado) values(?,?,?,?)";
        
    try(Connection conn=connFactory.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql))
    {
           
        ps.setString(1, um.getUsername());
        ps.setString(2, um.getPassword());
        ps.setString(3, um.getRol());
        ps.setString(4, um.getEstado());
        ps.executeUpdate();    
                  
    }
    catch(SQLException e){
    e.printStackTrace();   
    }
    return false;
    }
    
    
    
     public boolean eliminar(int id){
      
    String sql="delete from usuario where id=?"; 
    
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
    
    
     
       public boolean actualizar (usuariosmodel um){
        
        String sql="update usuario set username=?, password=?, rol=?, estado=? where id=?";
        
        try(Connection conn=connFactory.getConnection();
                PreparedStatement ps=conn.prepareStatement(sql)){
            
        ps.setString(1, um.getUsername());
        ps.setString(2, um.getPassword());
        ps.setString(3, um.getRol());
        ps.setString(4, um.getEstado());
        ps.setInt(5, um.getId());
        ps.executeUpdate();   
        
        
        
        return true;
        
    }catch (SQLException e){
    e.getStackTrace();
}   
    return false;
    
}
    
       
       
    ////////////////////////////////////////////////////////////////////////////   
       
       
       
    public List<usuariosmodel> mostrar(){
        
        List<usuariosmodel> lista= new ArrayList<>();
        
        String sql="select * from usuario order by id"; // orden que le da a sql
        
        try(Connection conn=connFactory.getConnection(); //define la conexion
                PreparedStatement ps=conn.prepareStatement(sql);
                ResultSet rs=ps.executeQuery()){
            
            while(rs.next()){ //muestra los valores
                usuariosmodel um= new usuariosmodel( //variables que tenemos en modelo
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("rol"),
                        rs.getString("estado")    
                        
                );
                lista.add(um);
            }

        }catch(SQLException hola){
            hola.printStackTrace();
        }
        return lista;
    } 
       
       
       
   
       
       
    public boolean filtro(String usuario, String password, String rol) {
    
    String sql = "select * from usuario where username = ? and password = ? and rol = ? and estado = 'ACTIVO'";

    try {
        Connection con = connFactory.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, usuario);
        ps.setString(2, password);
        ps.setString(3, rol);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return true;
        } else {
            return false;
        }

    } catch (Exception e) {
        System.out.println("usuario incorrecto " + e.getMessage());
        return false;
    }
}   
  
       
       
       
       
}
