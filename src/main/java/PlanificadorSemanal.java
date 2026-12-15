import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * clase PlanificadorSemanal, que guarda las distintas rutinas asociadas a cada dia. Puede imprimirse una representacion por pantalla.
 */
public class PlanificadorSemanal {

    private Rutina[] dias;

    /**
     * Constructor PlanificadorSemanal, que permite su inicialización
     */
    public PlanificadorSemanal() {
        dias = new Rutina[7];
    }
    /**
     * Metodo agregarEntrenamiento, de tipo void, que permite añadir un entrenamiento según un determinado día y rutina.
     * (Planifica una rutina en un día de la semana (0 = lunes ... 6 = domingo))
     * @param rutina rutina a añadir al entrenamiento
     * @param dia Día (de tipo entero habiendo usado el conversor diaASemana) al que añadir el entrenamiento
    */
    public void agregarEntrenamiento(int dia, Rutina rutina) {
        if (dia >= 0 && dia < dias.length){
            dias[dia] = rutina;
        }
    }

    /**
     * Metodo toString para crear una tabla con determinado ancho y largo
     * Devuelve una representación en forma de tabla del planificador semanal
     * @return sb.toString, que devuelve la tabla pedida
     */
    @Override
    public String toString() {
        int ancho = this.calcularAncho();
        String separador = "-".repeat(dias.length * (ancho + 1));
        StringBuilder sb = new StringBuilder();
        sb.append(separador).append("\n");
        for (int i = 0; i < dias.length; i++) {
            sb.append(" ").append(String.format("%-" + ancho + "s", Utilidades.posicionADiaSemana(i)));
        }
        sb.append("\n");
        sb.append(separador).append("\n");
        for (int i = 0; i < dias.length; i++) {
            if (dias[i] == null) {
                sb.append(" ").append(String.format("%-" + ancho + "s", " "));
            } else {
                sb.append(" ").append(String.format("%-" + ancho + "s", dias[i].getNombre()));
            }
        }
        sb.append("\n");
        sb.append(separador).append("\n");
        sb.append("\n");
        return sb.toString();
    }

    /**
     * metodo guardarPlanEnArchivo, que guarda en un fichero el nuevo planificador semanal.
     * Distingue mayusculas y minusculas.
     * @param nombreArchivo nombre del archivo de texto en donde se desea almacenar el planificador semanal.
     * @throws IOException Excepción prevista para el guardado del archivo.
     */
    public void guardarPlanEnArchivo(String nombreArchivo) throws IOException {
        try (FileWriter fileWriter = new FileWriter(nombreArchivo, StandardCharsets.UTF_8)) {
            for (int i = 0; i < dias.length; i++) {
                String texto;
                if (dias[i] == null) {
                    texto = "Descanso";
                } else {
                    texto = dias[i].getNombre();
                }
                fileWriter.write(Utilidades.posicionADiaSemana(i) + ": " + texto + "\n");
            }
        }
    }

    /**
     * metodo calcularAncho, que busca establecer el ancho de las celdas la tabla del planificador semanal
     * en funcion de su contenido.
     * @return ancho, entero enviado a toString para elaborar la tabla
     */
    public int calcularAncho(){
        int mayor = 0;
        for (int i = 0; i < dias.length; i++) {
            mayor = Math.max(mayor, Utilidades.posicionADiaSemana(i).length());
        }
        for (int i = 0; i < dias.length; i++) {
            if (dias[i] != null) {
                mayor = Math.max(mayor, dias[i].getNombre().length());
            }
        }
        return mayor + 1;
    }
}
