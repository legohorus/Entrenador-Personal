import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class PlanificadorSemanal {

    private Rutina[] dias;

    /**
     * Constructor PlanificadorSemanal, que permite su inicialización
     */
    public PlanificadorSemanal() {
        dias = new Rutina[7];
    }
    /**
     * Metodo agregarEntrenamiento, de tipo void, que permite añadir un entrenamiento según determinado día y rutina.
     * @param rutina rutina a la que añadir el entrenamiento
     * @param dia Día (de tipo entero habiendo usado el conversor diaASemana) al que añadir el entrenamiento
    */
    public void agregarEntrenamiento(int dia, Rutina rutina) {
        if (dia >= 0 && dia < dias.length){
            dias[dia] = rutina;
        }
        // Planifica una rutina en un día de la semana (0 = lunes ... 6 = domingo)
    }

    /**
     * Metodo toString para crear una tabla con determinado ancho y largo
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
        // Devuelve una representación en forma de tabla del planificador semanal
        // @todo MODIFICAR PARA DEVOLVER LA CADENA CORRECTA
    }

    /**
     * metodo guardarPlanEnArchivo, que administra en un fichero el nuevo planificador semanal.
     * @param nombreArchivo título del archivo de texto en donde se desea almacenar el planificador semanal.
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
     * metodo calcularAncho, que busca establecer el ancho de la tabla en donde se recoge el planificador semanal.
     * @return ancho, entero enviado a toString para elaborar la tabla
     */
    public int calcularAncho(){
        int mayor = 0;
        for (int i = 0; i < dias.length; i++) {
            mayor = Math.max(mayor, Utilidades.posicionADiaSemana(i).length());
        }
        for (int i = 0; i < dias.length; i++) {
            if (dias[i] != null) {                       // las casillas vacías no cuentan
                mayor = Math.max(mayor, dias[i].getNombre().length());
            }
        }
        int ancho = mayor + 1;
        return ancho;
    }
}
