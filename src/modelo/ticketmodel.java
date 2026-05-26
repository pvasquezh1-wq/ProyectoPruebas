
package modelo;


public class ticketmodel {
    
    int id;
    int id_partido;
    String area;
    int cantidad_total;
    int precio;
    String estado;

    public ticketmodel() {
        this.id = 0;
        this.id_partido = 0;
        this.area = "";
        this.cantidad_total = 0;
        this.precio = 0;
        this.estado = "";
    }

    public ticketmodel(int id, int id_partido, String area, int cantidad_total, int precio, String estado) {
        this.id = id;
        this.id_partido = id_partido;
        this.area = area;
        this.cantidad_total = cantidad_total;
        this.precio = precio;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId_partido() {
        return id_partido;
    }

    public void setId_partido(int id_partido) {
        this.id_partido = id_partido;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public int getCantidad_total() {
        return cantidad_total;
    }

    public void setCantidad_total(int cantidad_total) {
        this.cantidad_total = cantidad_total;
    }


    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    
    
    
    
}
