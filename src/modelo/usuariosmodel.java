
package modelo;


public class usuariosmodel {
   int id;
   String username;
   String password;
   String rol;
   String estado;

    public usuariosmodel() {
        this.id = 0;
        this.username = "";
        this.password = "";
        this.rol = "";
        this.estado = "";
    }

    public usuariosmodel(int id, String username, String password, String rol, String estado) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.rol = rol;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
   
   
   
}
