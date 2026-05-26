
package controlador;

import dao.usuariosdao;
import java.util.ArrayList;
import java.util.List;
import modelo.clientesmodel;
import modelo.usuariosmodel;



public class usuarioscontroller {
    
    usuariosdao dao=new usuariosdao();
    
    public void guardarRegistro(String username, String password, String rol, String estado)
    {
        usuariosmodel um= new usuariosmodel (0,username,password,rol,estado);
        dao.guardar(um);
    }
    
    public void eliminarRegistro(int id)
    {
       dao.eliminar(id); 
    }
    
    public void actualizarRegristro(int id, String username, String password, String rol, String estado )
    {
        usuariosmodel um= new usuariosmodel (id,username,password,rol,estado);
        dao.actualizar(um);
    }
    
    ////////////////////////////////////////////////////////////////////////////
    
    
    public List<usuariosmodel> mostrar(){
        return dao.mostrar();
    }
    
    
    public boolean filtro(String usuario, String password, String rol) {
        return dao.filtro(usuario, password, rol);
    }
    
    
}




