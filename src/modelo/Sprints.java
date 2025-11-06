
package modelo;


public class Sprints extends ElementoGeneral{
    
    private String duracion;
    
    public Sprints(String nombre, String descripcion, String estado, String duracion) {
        super(nombre, descripcion, estado);
        this.duracion = duracion;
    }

    public String getDuracion() {
        return duracion;
    }

    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }
    
    
    
}
