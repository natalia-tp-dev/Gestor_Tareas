
package modelo;

import java.util.ArrayList;


public class Tarea extends ElementoGeneral{
    
    private ArrayList<Sprints> sprints;
    private String prioridad;
    
    
    public Tarea(String nombre, String descripcion, String estado, String prioridad) {
        super(nombre, descripcion, estado);
        this.sprints = new ArrayList();
        this.prioridad = prioridad;
    }

    public ArrayList<Sprints> getSprints() {
        return sprints;
    }

    public void setSprints(ArrayList<Sprints> sprints) {
        this.sprints = sprints;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }
    
    
   public boolean agragarSprint(Sprints sprint){
       if (sprints.size() >= 4) {
           return false;
       }
       sprints.add(sprint);
       return true;
   }
   

    
}
