
package controlador;

import dao.ticketdao;
import java.util.ArrayList;
import java.util.List;
import modelo.ticketmodel;

public class ticketcontroller {
    
   ticketdao dao=new ticketdao();
   
   
   
   public void guardarRegistro(int id_partido,String area,int cantidad_total,int precio,String estado ){
        ticketmodel tm= new ticketmodel(0,id_partido,area,cantidad_total,precio,estado);
        dao.guardar(tm);
    }
   
   
   public void eliminarRegistro(int id){
    dao.elminar(id);
    }
    
   
   public void actaulziarRegistro(int id, int id_partido,String area,int cantidad_total,int precio,String estado){
        ticketmodel tm= new ticketmodel(id,id_partido,area,cantidad_total,precio,estado);
        dao.actualizar(tm);
    }
      
   
   ////////////////////////////////////////////////////////////////////////////////////////////////
   
   
   public List<ticketmodel> mostrar(){
        return dao.mostrar();
    }
   
   
   
}
