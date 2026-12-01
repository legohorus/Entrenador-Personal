import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * objeto catalogo de rutinas
 */
public class CatalogoDeRutinas {
    /**
     * numero de rutinas en el catalogo
     */
    private int numRutinas;
    /**
     * array de las rutinas
     */
    private Rutina[] rutinas;

    /**
     * Inicialización del catálogo de rutinas
     * @param maxRutinasEnCatalogo tamaño máximo del catálogo
     */
    public CatalogoDeRutinas(int maxRutinasEnCatalogo) {
        rutinas = new Rutina[maxRutinasEnCatalogo];
        numRutinas = 0;
    }

    /**
    * Metodo agregarRutina, que añade una rutina al catálogo de rutinas
     * @param rutina Rutina a añadir
     * @return agregado, que devuelve [@code true] si el catálogo no está completo y [@code false] en caso inverso.
    */
    public boolean agregarRutina(Rutina rutina) {
        // Añade una rutina al catálogo (si está completo, muestra un mensaje de error)
        boolean agregado = false;
        if (catalogoCompleto()) {
            System.out.print("No se pueden añadir más rutinas.");
        }
        else if (rutina != null){
            rutinas [numRutinas] = rutina;
            numRutinas++;
            agregado = true;
        }
        return agregado;
        // @todo MODIFICAR PARA DEVOLVER SI SE HA AÑADIDO LA RUTINA
    }
    /**
     * Metodo buscarRutinaPorNombre, que filtra el catálogo de rutinas para localizar una en concreto.
     * @param texto Nombre de la rutina a buscar.
     * @return resultado, que devuelve la rutina buscada.
    */
    public Rutina[] buscarRutinaPorNombre(String texto) {
        // Busca rutinas cuyo nombre contenga el texto (sin distinguir mayúsculas) y devuelve todas las encontradas
        // @todo MODIFICAR PARA DEVOLVER LAS RUTINAS ENCONTRADAS
        int cuenta = 0;
        for (int i = 0; i < numRutinas; i++) {
            if (rutinas[i].getNombre().toLowerCase().contains(texto.toLowerCase())) {
                cuenta++;
            }
        }
        Rutina[] resultado = new Rutina[cuenta];
        int pos = 0;
        for (int i = 0; i < numRutinas; i++) {
            if (rutinas[i].getNombre().toLowerCase().contains(texto.toLowerCase())) {
                resultado[pos] = rutinas[i];
                pos++;
            }
        }
        return resultado;
    }
    /**
     * Metodo guardarRutinasEnArchivo, que almacena en un fichero las rutinas presentadas.
    */
    public void guardarRutinasEnArchivo(String nombreArchivo) throws IOException {
        try (FileWriter fileWriter = new FileWriter(nombreArchivo, StandardCharsets.UTF_8)) {
            for (int i = 0; i < numRutinas; i++) {
                fileWriter.write(rutinas[i].toRawString());
            }
        }
        // Guarda las rutinas en un archivo de texto
    }

    /**
     * Metodo cargarRutinasDeArchivo, que carga en pantalla el fichero de rutinas buscado.
     * @param nombreArchivo nombre del archivo en donde contiene las rutinas.
     * @param maxEjercicios Número máximo de ejercicios posibles.
     * @param maxEstiramientos Número máximo de estiramientos posibles
     * @throws IOException Excepción premeditada en caso de error.
     */

    public void cargarRutinasDeArchivo(String nombreArchivo, int maxEjercicios, int maxEstiramientos) throws IOException {
        // Carga las rutinas desde un archivo de texto y las añade al catálogo
        try(BufferedReader bufferedReader = new BufferedReader(new FileReader(nombreArchivo, StandardCharsets.UTF_8))) {
            String linea = bufferedReader.readLine();
            while (!catalogoCompleto() && linea != null){
                while (linea.isBlank()) {
                    linea = bufferedReader.readLine();
                }
                Rutina rutinaActual = new Rutina(linea, maxEjercicios, maxEstiramientos);
                linea = bufferedReader.readLine();
                while (linea != null && !linea.contentEquals("ESTIRAMIENTOS" )){
                    if (!linea.isBlank()){
                        rutinaActual.agregarEjercicio(linea);
                    }
                    linea = bufferedReader.readLine();
                }
                linea = bufferedReader.readLine();
                while (linea != null && !linea.contentEquals("=====")){
                    if (!linea.isBlank()){
                        rutinaActual.agregarEstiramiento(linea);
                    }
                    linea = bufferedReader.readLine();
                }
                linea = bufferedReader.readLine();
                this.agregarRutina(rutinaActual);
            }
        }
    }

    /**
     * Metodo catálogoCompleto, que comprueba si el catálogo de rutinas está lleno.
     * @return numRutinas, que devuelve [@code true] si está completo y [@code false] en caso contrario.
     */
    public boolean catalogoCompleto() {
        // Comprueba si el catálogo de rutinas está completo
        return numRutinas == rutinas.length;
        // @todo MODIFICAR PARA DEVOLVER SI ESTÁ COMPLETO
    }

/**
 * @return Devuelve el número de ejercicios de la rutina
 */

 public int numRutinas() {
     // Devuelve el número de rutinas en el catálogo
     return numRutinas; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO DE RUTINAS
 }

    /**
     * metodo eliminarRutina, que elimina la rutina seleccionada.
     * @param seleccionada , rutina a eliminar.
     */
 public void eliminarRutina(Rutina seleccionada) {
        // Elimina una rutina del catálogo
        int pos = -1;
        for (int i = 0; i < numRutinas; i++) {
            if (rutinas[i] == seleccionada) {
                pos = i;
            }
        }
        if (pos != -1) {
            for (int i = pos; i < numRutinas - 1; i++) {
                rutinas[i] = rutinas[i + 1];
            }
            numRutinas--;
            }
        }
}
