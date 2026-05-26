
    package modelo;


    public class ventamodel {

        int id;
        String fecha_compra;
        String nombre_cliente;
        String nombre_usuario;
        int id_partido;
        String area;
        int cantidad;
        int id_ticket;


        public ventamodel() {
            this.id = 0;
            this.fecha_compra= "";
            this.nombre_cliente = "";
            this.nombre_usuario = "";
            this.id_partido =0;
            this.area="";
            this.cantidad=0;
            this.id_ticket =0;

        }

        // contructor para mostrar
        public ventamodel(int id,String fecha_compra, String nombre_cliente, String nombre_usuario,int id_partido,String area, int cantidad, int id_ticket) {
            this.id = id;
            this.fecha_compra=fecha_compra;
            this.nombre_cliente = nombre_cliente;
            this.nombre_usuario = nombre_usuario;
            this.id_partido = id_partido;
            this.area=area;
            this.cantidad = cantidad;
            this.id_ticket =id_ticket;

        }
        // constructor para guardar (no guarda el id_ticket porque lo vamos a buscar internamente)
       
        public ventamodel(String nombre_cliente, String nombre_usuario,int id_partido,String area, int cantidad) {
            this.nombre_cliente = nombre_cliente;
            this.nombre_usuario = nombre_usuario;
            this.id_partido = id_partido;
            this.area=area;
            this.cantidad = cantidad;
   
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

    public String getFecha_compra() {
        return fecha_compra;
    }

    public void setFecha_compra(String fecha_compra) {
        this.fecha_compra = fecha_compra;
    }

        public String getNombre_cliente() {
            return nombre_cliente;
        }

        public void setNombre_cliente(String nombre_cliente) {
            this.nombre_cliente = nombre_cliente;
        }



        public String getNombre_usuario() {
            return nombre_usuario;
        }

        public void setNombre_usuario(String nombre_usuario) {
            this.nombre_usuario = nombre_usuario;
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

        
        
    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getId_ticket() {
        return id_ticket;
    }

    public void setId_ticket(int id_ticket) {
        this.id_ticket = id_ticket;
    }


    }
