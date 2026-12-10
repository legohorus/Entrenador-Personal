import java.io.IOException;
import java.util.Scanner;

public class InterfazUsuario {
    private CatalogoDeRutinas catalogo;
    private PlanificadorSemanal planificador;
    private int maxEjercicios;
    private int maxEstiramientos;


    public InterfazUsuario(int maxEjercicios, int maxEstiramientos, int maxRutinasEnCatalogo) {
        this.maxEjercicios = maxEjercicios;
        this.maxEstiramientos = maxEstiramientos;
        planificador = new PlanificadorSemanal();
        catalogo = new CatalogoDeRutinas(maxRutinasEnCatalogo);
        // Inicialización de la herramienta de entrenamiento
    }

    public InterfazUsuario(int maxEjercicios, int maxEstiramientos, int maxRutinasEnCatalogo, String archivoRutinas) {
        this(maxEjercicios, maxEstiramientos, maxRutinasEnCatalogo);
        planificador = new PlanificadorSemanal();
        catalogo = new CatalogoDeRutinas(maxRutinasEnCatalogo);
        try {
            catalogo.cargarRutinasDeArchivo(archivoRutinas, maxEjercicios, maxEstiramientos);
        }catch (IOException ex){
            System.out.println("Error al cargar el archivo.");
        }

        // Cargar las rutinas predefinidas al iniciar la aplicación
    }

    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        menuPrincipal(scanner);
        scanner.close();
    }

    private void menuPrincipal(Scanner scanner) {
        int opcion = 0;
        do {
            System.out.println("--- Menú Principal ---");
            System.out.println("1. Agregar Rutina");
            System.out.println("2. Consultar/Editar Rutina");
            System.out.println("3. Planificar Entrenamientos");
            System.out.println("4. Guardar Rutinas");
            System.out.println("5. Cargar Rutinas");
            System.out.println("6. Guardar Plan Semanal");
            System.out.println("7. Salir");
            System.out.println();
            opcion = Utilidades.leerNumero(scanner, "Elige una opción: ", 1, 7);
            switch (opcion) {
                case 1: agregarRutina(scanner);
                break;
                case 2: consultarRutina(scanner);
                break;
                case 3: planificarEntrenamientos(scanner);
                break;
                case 4: guardarRutinas(scanner);
                break;
                case 5: cargarRutinas(scanner);
                break;
                case 6: guardarPlanSemanal(scanner);
                break;
                case 7: break;
            }
        }while (opcion != 7);
        // Muestra el menú principal y gestiona la entrada del usuario para dirigirlo a la opción seleccionada
    }

    private void agregarRutina(Scanner scanner) {
        System.out.print("Nombre de la rutina: ");
        String nombre = scanner.nextLine();
        Rutina aux = new Rutina(nombre, maxEjercicios, maxEstiramientos);
        System.out.print("Introduce los ejercicios (una línea por ejercicio, escribe 'fin' para terminar):");
        String linea = scanner.nextLine();
        while (!linea.equalsIgnoreCase("fin")){
            aux.agregarEjercicio(linea);
            linea = scanner.nextLine();
        }
        System.out.print("Introduce los estiramientos (una línea por estiramiento, escribe 'fin' para terminar):");
        linea = scanner.nextLine();
        while (!linea.equalsIgnoreCase("fin")){
            aux.agregarEstiramiento(linea);
            linea = scanner.nextLine();
        }
        if (catalogo.agregarRutina(aux)){
            System.out.println("¡Rutina agregada exitosamente!");
        }else {
            System.out.println("No se pudo añadir la rutina.");
        }
        // Solicita al usuario los datos de la rutina y la añade al catálogo
    }

    private void consultarRutina(Scanner scanner) {
        Rutina seleccionada = buscarRutinaPorNombre(scanner);
        if (seleccionada != null){
            editarRutina(scanner, seleccionada);
        }
        // Busca una rutina por su nombre y activa el menú de edición
    }

    private Rutina buscarRutinaPorNombre(Scanner scanner) {
        Rutina elegido = null;
        Rutina[] encontrados = null;
        boolean terminar = false;
        while (!terminar){
            String texto = Utilidades.leerCadena(scanner,
                    "Introduce el texto de la rutina a buscar (-FIN- para volver): ");
            if (texto.equalsIgnoreCase("-FIN-")) {
                terminar = true;
            }else {
                encontrados = catalogo.buscarRutinaPorNombre(texto);
                if (encontrados.length == 0){
                    System.out.println("No se encontraron rutinas.");
                }else {
                    elegido = seleccionarRutina(scanner, encontrados);
                    terminar = true;
                }
            }
        }
        // Solicita al usuario un texto para buscar y seleccionar una rutina por su nombre
        return elegido;
    }

    private void editarRutina(Scanner scanner, Rutina seleccionada) {
        int opcion = 0;
        System.out.println(seleccionada);
        System.out.println("1. Añadir ejercicio");
        System.out.println("2. Añadir estiramiento");
        System.out.println("3. Eliminar rutina");
        System.out.println("4. Volver");
        opcion = Utilidades.leerNumero(scanner, "Elige una opción: ", 1, 4);
        switch (opcion){
            case 1: seleccionada.agregarEjercicio(Utilidades.leerCadena(scanner,
                    "Introduce el ejercicio a añadir: "));
            break;
            case 2: seleccionada.agregarEstiramiento(Utilidades.leerCadena(scanner,
                    "Introduce el estiramiento a añadir: "));
            break;
            case 3: catalogo.eliminarRutina(seleccionada);
                System.out.println("Rutina eliminada.");
                break;
            case 4: break;
        }
        // Pantalla de edición de rutina
    }

    private Rutina seleccionarRutina(Scanner scanner, Rutina[] rutinas) {
        int opciones = rutinas.length;
        System.out.println("Rutinas encontradas:");
        for (int i = 0; i < opciones; i++ ){
            System.out.println((i+1) + ". " + rutinas[i].getNombre());
        }
        int elegido = Utilidades.leerNumero(scanner, "Elige una rutina: ", 1, opciones);
        // Muestra las rutinas encontradas y solicita al usuario que elija una
        return rutinas[elegido-1];
    }

    private void planificarEntrenamientos(Scanner scanner) {
        System.out.println("Planificación de entrenamientos para la semana:");
        System.out.println(planificador.toString());
        int numeroDia = Utilidades.leerDiaDeLaSemana(scanner,
                "Introduce el día de la semana (L, M, X, J, V, S, D): ");
        Rutina elegida = buscarRutinaPorNombre(scanner);
        if (elegida != null){
            planificador.agregarEntrenamiento(numeroDia, elegida );
            System.out.println("Rutina planificada para " + Utilidades.posicionADiaSemana(numeroDia));
        }
        // Inicia el proceso de planificación de entrenamientos
    }

    private void guardarRutinas(Scanner scanner) {
        System.out.print("Introduce el nombre del archivo donde guardar las rutinas: ");
        String nombre = scanner.nextLine();
        try {
            catalogo.guardarRutinasEnArchivo(nombre);
            System.out.println("Rutinas guardadas en " + nombre);
        }catch (IOException ex){
            System.out.println("Error al guardar el archivo.");
        }
        // Solicita al usuario un nombre de archivo y guarda las rutinas en ese archivo
    }

    private void cargarRutinas(Scanner scanner) {
        System.out.print("Introduce la ruta del archivo de donde cargar las rutinas: ");
        String nombre = scanner.nextLine();
        try {
            catalogo.cargarRutinasDeArchivo(nombre, maxEjercicios, maxEstiramientos);
            System.out.println("Rutinas cargadas desde " + nombre);
        }catch (IOException ex){
            System.out.println("Error al cargar el archivo.");
        }
        // Solicita al usuario un nombre de archivo y carga las rutinas desde ese archivo
    }

    private void guardarPlanSemanal(Scanner scanner) {
        System.out.print("Introduce el nombre del archivo donde guardar el plan semanal: ");
        String nombre = scanner.nextLine();
        try {
            planificador.guardarPlanEnArchivo(nombre);
            System.out.println("Plan semanal guardado en " + nombre);
        }catch (IOException ex){
            System.out.println("Error al guardar el archivo.");
        }
        // Solicita al usuario un nombre de archivo y guarda el plan semanal en ese archivo
    }
}
