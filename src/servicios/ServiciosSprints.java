package servicios;

import java.util.ArrayList;
import modelo.Sprints;
import modelo.Tarea;


public class ServiciosSprints {

    public void agregarSprintATarea(Tarea tarea, Sprints sprint) {
        if (tarea.getSprints().size() >= 4) {
            System.out.println("No se pueden agregar más tareas");
            return;
        }
        
        tarea.agragarSprint(sprint);

    }
    
    public void eliminarSprintsTarea(Tarea tarea, int index){
       tarea.getSprints().remove(index);
        
    }
    
    public ArrayList<Sprints> obtenerSprints(Tarea tarea){
        return tarea.getSprints();
    }
    
    
    
}
