
package modelo;


public class partidosmodel {
    
    int id;
    String elocal;
    String evisitante;
    String fec;
    String est;
    String ciu;
    int cap;
    String sta;

    public partidosmodel() {
       this.id = 0;
        this.elocal = "";
        this.evisitante = "";
        this.fec = "";
        this.est = "";
        this.ciu = "";
        this.cap = 0;
        this.sta = ""; 
    }

    public partidosmodel(int id, String elocal, String evisitante, String fec, String est, String ciu, int cap, String sta) {
        this.id = id;
        this.elocal = elocal;
        this.evisitante = evisitante;
        this.fec = fec;
        this.est = est;
        this.ciu = ciu;
        this.cap = cap;
        this.sta = sta;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getElocal() {
        return elocal;
    }

    public void setElocal(String elocal) {
        this.elocal = elocal;
    }

    public String getEvisitante() {
        return evisitante;
    }

    public void setEvisitante(String evisitante) {
        this.evisitante = evisitante;
    }

    public String getFec() {
        return fec;
    }

    public void setFec(String fec) {
        this.fec = fec;
    }

    public String getEst() {
        return est;
    }

    public void setEst(String est) {
        this.est = est;
    }

    public String getCiu() {
        return ciu;
    }

    public void setCiu(String ciu) {
        this.ciu = ciu;
    }

    public int getCap() {
        return cap;
    }

    public void setCap(int cap) {
        this.cap = cap;
    }

    public String getSta() {
        return sta;
    }

    public void setSta(String sta) {
        this.sta = sta;
    }

    
    
    
}
