public class Tarea {

    private int id;
    private String description;
    private boolean completada;

    public Tarea(int id, String description){
        this.id = id;
        this.description = description;
        this.completada = false;
    }

    public int getId(){
        return id;
    }

    public String getDescription(){
        return description;
    }

    public boolean isCompletada(){
        return completada;
    }

    public void setCompletada(boolean completada){
        this.completada = completada;
    }

    @Override
    public String toString(){
        String estado = completada ? "✅" : "❌";
        return "[" + id + "] " + description + " - " + estado;
    }

}
