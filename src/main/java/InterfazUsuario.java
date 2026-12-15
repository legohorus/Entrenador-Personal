import java.io.IOException;
import java.util.Scanner;

/**
 * la clase InterfazUsuario, encargada de interactuar con el usuario, pedir los datos y devolver lo pedido
 */
public class InterfazUsuario {
    /**
     * instancia de CatalogoDeRutinas que almacena las rutinas del usuario
     */
    private CatalogoDeRutinas catalogo;
    /**
     * instancia de PlanificadorSemanal que almacena el plan del usuario
     */
    private PlanificadorSemanal planificador;
    /**
     * maximo de ejercicios permitidos por rutina para el usuario
     */
    private int maxEjercicios;
    /**
     * maximo de estiramientos permitidos por rutina para el usuario
     */
    private int maxEstiramientos;


    /**
     * Inicialización de la herramienta de entrenamiento sin cargar un archivo
     * @param maxEjercicios maximo de ejercicios permitidos por rutina
     * @param maxEstiramientos maximo de estiramientos permitidos por rutina
     * @param maxRutinasEnCatalogo capacidad maxima del catalogo de rutinas
     */
    public InterfazUsuario(int maxEjercicios, int maxEstiramientos, int maxRutinasEnCatalogo) {
        this.maxEjercicios = maxEjercicios;
        this.maxEstiramientos = maxEstiramientos;
        planificador = new PlanificadorSemanal();
        catalogo = new CatalogoDeRutinas(maxRutinasEnCatalogo);
    }

    /**
     * Inicialización de la herramienta de entrenamiento cargando un archivo con un catalogo
     * (Carga las rutinas predefinidas al iniciar la aplicación)
     * @param maxEjercicios maximo de ejercicios permitidos por rutina
     * @param maxEstiramientos maximo de estiramientos permitidos por rutina
     * @param maxRutinasEnCatalogo capacidad maxima del catalogo de rutinas
     * @param archivoRutinas archivo del que se desea extraer las rutinas
     */
    public InterfazUsuario(int maxEjercicios, int maxEstiramientos, int maxRutinasEnCatalogo, String archivoRutinas) {
        this(maxEjercicios, maxEstiramientos, maxRutinasEnCatalogo);
        planificador = new PlanificadorSemanal();
        catalogo = new CatalogoDeRutinas(maxRutinasEnCatalogo);
        try {
            catalogo.cargarRutinasDeArchivo(archivoRutinas, maxEjercicios, maxEstiramientos);
        }catch (IOException ex){
            System.out.println("Error al cargar el archivo.");
        }
    }

    /**
     * inicializa el menu principal y su entrada de datos
     */
    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        menuPrincipal(scanner);
        scanner.close();
    }

    /**
     * Muestra el menú principal y gestiona la entrada del usuario para dirigirlo a la opción seleccionada
     * @param scanner entrada de datos
     */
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
    }

    /**
     * Solicita al usuario los datos de la rutina (nombre, ejercicios y estiramientos) y la añade al catálogo.
     * Finaliza cuando el usuario escribe fin, sin importar mayusculas o minusculas.
     * @param scanner entrada de datos
     */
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
    }

    /**
     * Busca una rutina por su nombre y activa el menú de edición
     * @param scanner entrada de datos
     */
    private void consultarRutina(Scanner scanner) {
        Rutina seleccionada = buscarRutinaPorNombre(scanner);
        if (seleccionada != null){
            editarRutina(scanner, seleccionada);
        }
    }

    /**
     * Solicita al usuario un texto para buscar rutinas coincidentes y seleccionar una rutina de entre ellas.
     * Finaliza cuando es usuario escribe -FIN-, sin importar mayusculas o minusculas
     * @param scanner entrada de datos
     * @return la rutina seleccionada por el usuario tras buscar todas las coincidencias
     */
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
        return elegido;
    }

    /**
     * Pantalla de edición de rutina, permite añadir ejercicios y estiramientos o eliminar la rutina
     * @param scanner entrada de datos
     * @param seleccionada rutina sobre la que se va a trabajar
     */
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
    }

    /**
     * Muestra las rutinas encontradas y solicita al usuario que elija una. Submetodo de buscarRutinaPorNombre.
     * @param scanner entrada de datos
     * @param rutinas array de las rutinas con coincidencia de nombre con el texto buscado
     * @return la rutina elegida por el usuario de entre las posibles
     */
    private Rutina seleccionarRutina(Scanner scanner, Rutina[] rutinas) {
        int opciones = rutinas.length;
        System.out.println("Rutinas encontradas:");
        for (int i = 0; i < opciones; i++ ){
            System.out.println((i+1) + ". " + rutinas[i].getNombre());
        }
        int elegido = Utilidades.leerNumero(scanner, "Elige una rutina: ", 1, opciones);
        return rutinas[elegido-1];
    }

    /**
     * Inicia el proceso de planificación de entrenamientos, permite agregar entrenamientos a cada dia de la semana
     * @param scanner entrada de datos
     */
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
    }

    /**
     * Solicita al usuario un nombre de archivo y guarda las rutinas en ese archivo. Si hay algún error
     * al guardar se lo comunica al usuario. Distingue mayusculas y minusculas.
     * @param scanner entrada de datos
     */
    private void guardarRutinas(Scanner scanner) {
        System.out.print("Introduce el nombre del archivo donde guardar las rutinas: ");
        String nombre = scanner.nextLine();
        try {
            catalogo.guardarRutinasEnArchivo(nombre);
            System.out.println("Rutinas guardadas en " + nombre);
        }catch (IOException ex){
            System.out.println("Error al guardar el archivo.");
        }
    }

    /**
     * Solicita al usuario un nombre de archivo y carga las rutinas desde ese archivo Si hay algún error
     * al cargar se lo comunica al usuario. Distingue mayusculas y minusculas.
     * @param scanner entrada de datos
     */
    private void cargarRutinas(Scanner scanner) {
        System.out.print("Introduce la ruta del archivo de donde cargar las rutinas: ");
        String nombre = scanner.nextLine();
        try {
            catalogo.cargarRutinasDeArchivo(nombre, maxEjercicios, maxEstiramientos);
            System.out.println("Rutinas cargadas desde " + nombre);
        }catch (IOException ex){
            System.out.println("Error al cargar el archivo.");
        }
    }

    /**
     * Solicita al usuario un nombre de archivo y guarda el plan semanal en ese archivo. Si hay algún error
     * al guardar se lo comunica al usuario. Distingue mayusculas y minusculas.
     * @param scanner entrada de datos
     */
    private void guardarPlanSemanal(Scanner scanner) {
        System.out.print("Introduce el nombre del archivo donde guardar el plan semanal: ");
        String nombre = scanner.nextLine();
        try {
            planificador.guardarPlanEnArchivo(nombre);
            System.out.println("Plan semanal guardado en " + nombre);
        }catch (IOException ex){
            System.out.println("Error al guardar el archivo.");
        }
    }
}
