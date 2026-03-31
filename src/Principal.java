import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Principal {

    static int contador = 1;

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        ArrayList<Tarea> tareas = new ArrayList<>();
        int numeroDigitado;

        bienvenida();
        cargarTareas(tareas);

        if(!tareas.isEmpty()){
            int contador = tareas.getLast().getId();
        }

        do{

            numeroDigitado = mostrarMenu(entrada);
            switch (numeroDigitado){
                case 1:
                    crearTarea(entrada, tareas);
                    break;
                case 2:
                    listarTareas(tareas);
                    break;
                case 3:
                    checkTarea(entrada, tareas);
                    break;
                case 4:
                    deleteTarea(entrada, tareas);
                    break;
                case 5:
                    System.out.println("Saliste del programa.");
                    break;

                default:
                    System.out.println("Opcion invalida. Intente de nuevo");
            }

        } while(numeroDigitado != 5);

    }

    public static void bienvenida(){
        System.out.println("Bienvenido al programa To-Do. Digite la opción que requiere");
    }

    public static int mostrarMenu(Scanner entrada){
        int numeroDigitado;
        System.out.println("1. Crear tarea");
        System.out.println("2. Listar tareas");
        System.out.println("3. Marcar tarea como completada");
        System.out.println("4. Eliminar tarea");
        System.out.println("5. Salir");
        numeroDigitado = entrada.nextInt();
        entrada.nextLine();
        return numeroDigitado;
    }

    public static void crearTarea(Scanner entrada, ArrayList<Tarea> tareas){

        System.out.println("Digite la descripcion de su tarea: ");
        String description = entrada.nextLine();
        if(description.isBlank()){
            System.out.println("Debes digitar una descripcion");
        } else {
            Tarea agregar = new Tarea(contador, description);
            tareas.add(agregar);
            System.out.println("Tarea creada con exito!");
            contador++;
            guardarTareas(tareas);
        }
    }

    public static void listarTareas(ArrayList<Tarea> tareas){

        if(tareas.isEmpty()){
            System.out.println("No tienes tareas registradas");
        } else {
            ordenarLista(tareas);
            for(Tarea imprimir: tareas){
                System.out.println(imprimir);
            }
        }

    }

    public static void checkTarea(Scanner entrada, ArrayList<Tarea> tarea){
        int numeroDigitado;
        boolean numeroEncontrado = false;
        if(tarea.isEmpty()){
            System.out.println("No tienes tareas registradas");
        } else{
            listarTareas(tarea);
            System.out.println("Que tarea deseas marcar como completada: ");
            numeroDigitado = entrada.nextInt();
            entrada.nextLine();
            for(Tarea imprimir: tarea){
                if (imprimir.getId() == numeroDigitado){
                    imprimir.setCompletada(true);
                    numeroEncontrado = true;
                    guardarTareas(tarea);
                }
            }
            if(!numeroEncontrado){
                System.out.println("El numero digitado no fue encontrado");
            }
        }
    }

    public static void deleteTarea(Scanner entrada, ArrayList<Tarea> tarea){
        int numeroDigitado;
        boolean numeroEncontrado = false;
        if(tarea.isEmpty()){
            System.out.println("No tienes tareas para eliminar");
        } else{
            listarTareas(tarea);
            System.out.println("Que tarea quieres eliminar: ");
            numeroDigitado = entrada.nextInt();
            entrada.nextLine();

            Iterator<Tarea> it = tarea.iterator();
            while(it.hasNext()){
                Tarea actual = it.next();
                if(actual.getId() == numeroDigitado){
                    it.remove();
                    numeroEncontrado = true;
                    guardarTareas(tarea);
                }
            }

            if(!numeroEncontrado) {
                System.out.println("El numero no fue encontrado");
            }
        }
    }

    public static void guardarTareas(ArrayList<Tarea> tarea){
        try {
            FileWriter archivo = new FileWriter("tareas.txt");
            for(Tarea imprimir: tarea){
                archivo.write(imprimir.getId() + ", " + imprimir.getDescription() + ", " + imprimir.isCompletada() + "\n");
            }
            archivo.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void cargarTareas(ArrayList<Tarea> tarea){

        try {

            BufferedReader lector = new BufferedReader(new FileReader("tareas.txt"));
            String linea = lector.readLine();

            while(linea != null){
                String[] partes = linea.split(", ");
                int id = Integer.parseInt(partes[0]);
                String description = partes[1];
                boolean completada = Boolean.parseBoolean(partes[2]);

                Tarea t = new Tarea(id, description);
                t.setCompletada(completada);
                tarea.add(t);

                linea = lector.readLine();

            }
            lector.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void ordenarLista(ArrayList<Tarea> tarea){
        tarea.sort((a, b) -> Boolean.compare(a.isCompletada(), b.isCompletada()));
    }

}
