
package controlador;

import modelo.partidosmodel;
import dao.partidosdao;
import java.util.List;

public class partidoscontroller {
    
    partidosdao dao=new partidosdao();
    
     public void guardarRegistro(String elocal, String evisitante,String fec, String est, String ciu, int cap, String sta){
        partidosmodel sm= new partidosmodel(0,elocal,evisitante,fec,est,ciu,cap,sta);
        dao.guardar(sm);
    }
     
    public void eliminarRegistro(int id){
    dao.elminar(id);
    }
     
    public void actaulziarRegistro(int id, String elocal, String evisitante,String fec, String est, String ciu, int cap, String sta){
        partidosmodel sm= new partidosmodel(id,elocal,evisitante,fec,est,ciu,cap,sta);
        dao.actualizar(sm);
    }
    
    
   public List<partidosmodel> mostrar(){
        return dao.mostrar();
    }
   
   
  public List<partidosmodel> buscar(int id){
        return dao.buscar(id);
    }
}
