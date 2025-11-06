package servicios;

import java.util.ArrayList;
import modelo.Tarea;
import vista.ITarea;

public class ServiciosTarea {

    private ITarea vista;

    public ServiciosTarea() {
        this.vista = vista;
    }

    private ArrayList<Tarea> tareas = new ArrayList<>();

    public void agregarTarea(Tarea tarea) {
        tareas.add(tarea);

    }


    public ArrayList<Tarea> getTareas() {
        return tareas;
    }

    public Tarea obtenerTarea(int index) {
        if (index >= 0 && index < tareas.size()) {
            return tareas.get(index);
        }
        return null;
    }
    
    public void actualizarTarea(Tarea t, int index){
        if (index >= 0 && index < tareas.size()) {
            tareas.set(index, t);
        }
    }
    
    
    public void eliminarTarea(int index) {
        if (index >= 0 && index < tareas.size()) {
            tareas.remove(index);
        }

    }
}
