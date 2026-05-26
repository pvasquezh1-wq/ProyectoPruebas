
package controlador;

import dao.ventadao;
import java.util.ArrayList;
import java.util.List;
import modelo.ventamodel;


public class ventacontroller {
    
    ventadao dao=new ventadao();
    
    
    public void guardarRegistro(String nombre_cliente, String nombre_usuario, int id_partido,String area, int cantidad){
        ventamodel vm= new ventamodel(nombre_cliente,nombre_usuario,id_partido,area,cantidad); // error
        dao.guardar(vm);
    }
    
    
    public List<ventamodel> mostrar(){
        return dao.mostrar();
    }
}
