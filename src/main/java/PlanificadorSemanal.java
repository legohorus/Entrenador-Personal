import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class PlanificadorSemanal {

    private Rutina[] dias;

    public PlanificadorSemanal() {
        dias = new Rutina[7];
        // Inicialización del planificador semanal
    }

    public void agregarEntrenamiento(int dia, Rutina rutina) {
        if (dia >= 0 && dia < dias.length){
            dias[dia] = rutina;
        }
        // Planifica una rutina en un día de la semana (0 = lunes ... 6 = domingo)
    }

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
        // Guarda el planificador semanal en un archivo de texto
    }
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
