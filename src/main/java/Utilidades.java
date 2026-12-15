import java.util.Scanner;

/**
 * Clase con métodos de utilidad para la entrada de datos por teclado y el manejo de días de la semana.
 */
public class Utilidades {
    /**
     * lista con los dias de la semana
     */
    private static final String[] DIAS = {
            "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"
    };

    /**
     * Muestra un mensaje y lee una cadena (línea completa) por teclado
     * @param teclado entrada
     * @param s linea a imprimir
     * @return la siguiente linea que entra por la entrada de datos
     */
    public static String leerCadena(Scanner teclado, String s) {
        System.out.print(s);
        return teclado.nextLine();
    }

    /**
     * Muestra un mensaje y lee un número por teclado (si no es un número o está fuera de rango, vuelve a
     * solicitarlo)
     * @param teclado entrada de datos
     * @param mensaje mensaje a mostrar
     * @param minimo valor minimo del rango
     * @param maximo valor maximo del rango
     * @return el numero que entra por el teclado, una vez validado
     */
    public static int leerNumero(Scanner teclado, String mensaje, int minimo, int maximo) {
        int numero = Integer.MIN_VALUE;
        boolean valido = false;
        while (!valido) {
            System.out.print(mensaje);
            String respuesta = teclado.nextLine();
            try {
                numero = Integer.parseInt(respuesta.trim());
                valido = numero >= minimo && numero <= maximo;
            } catch (NumberFormatException ex) {
                valido = false;
            }
        }
        return numero;
    }

    /**
     * Muestra un mensaje, lee un día de la semana por teclado (L, M, X, J, V, S, D) y devuelve su posición
     * dentro de la semana (0-6). Si la entrada no es válida, vuelve a solicitarla
     * @param teclado entrada de datos
     * @param mensaje mensaje a mostrar
     * @return la posicion del dia de la semana (0-6), una vez validado
     */
    public static int leerDiaDeLaSemana(Scanner teclado, String mensaje) {
        int pos = -1;
        while (pos == -1) {
            String respuesta = leerCadena(teclado, mensaje);
            pos = diaSemanaAPosicion(respuesta);
        }
        return pos;
    }

    /**
     * Devuelve la posición de un día de la semana (L, M, X, J, V, S, D) dentro de la semana (0-6),
     * o -1 si no es un día válido
     * @param dia dia de la semana del que se busca la posicion
     * @return la posicion de ese dia de la semana (0-6) o -1 si no es valido
     */
    public static int diaSemanaAPosicion(String dia) {
        int resultado = -1;
        if (dia != null && dia.length() == 1){
            for (int i = 0; i < DIAS.length; i++){
                if (DIAS[i].substring(0, 1).equalsIgnoreCase(dia) ||
                        (dia.equalsIgnoreCase("X") && i == 2)){
                    resultado = i;
                    return resultado;
                }
            }
        }
        return resultado;
    }

    /**
     * Devuelve el día de la semana (Lunes, Martes, Miércoles, Jueves, Viernes, Sábado, Domingo)
     * correspondiente a una posición dentro de la semana (0-6), o "Desconocido" si no es válida
     * @param pos posicion sobre la que se busca un dia de la semana
     * @return el dia de la semana correspondiente o "desconocido" si no es valido
     */
    public static String posicionADiaSemana(int pos) {
        String resultado = "Desconocido";
        if (pos >= 0 && pos <= 6){
            resultado = DIAS[pos];
        }
        return resultado;
    }
}
