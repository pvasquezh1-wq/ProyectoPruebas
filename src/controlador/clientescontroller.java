
package controlador;

import modelo.clientesmodel;
import dao.clientesdao;
import java.util.List;
import modelo.clientesmodel;


public class clientescontroller {
    
    clientesdao dao=new clientesdao();
    
    
    public void guardarRegistro(String nombre, String apellido, int telefono, String email, String direccion){
        clientesmodel cm= new clientesmodel(0,nombre,apellido,telefono,email,direccion);
        dao.guardar(cm);
    }
    
    public void eliminarRegistro(int id){
    dao.elminar(id);
    }
    
     public void actaulziarRegistro(int id, String nombre, String apellido, int telefono, String email, String direccion){
        clientesmodel cm= new clientesmodel(id,nombre,apellido,telefono,email,direccion);
        dao.actualizar(cm);
    }
    
     
    //////////////////////////////////////////////////////////////////////////// 
     
    public List<clientesmodel> mostrar(){
        return dao.mostrar();
    }
    
    public List<clientesmodel> buscar(String nombre){
        return dao.buscar(nombre);
    }
}
