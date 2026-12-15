public class Main {
    public static void main(String[] args) {
        // Comprueba los argumentos de la línea de comandos y lanza la interfaz de usuario
        try {
            boolean validez = args.length==3 || args.length==4;
            int a = numeroNoNegativo(args[0]);
            int b = numeroNoNegativo(args[1]);
            int c = numeroNoNegativo(args[2]);
            boolean noNulo = args [0] != null && args [1] != null && args [2] != null;
            if (noNulo && a >= 0 && b >= 0 && c >= 0 && validez && args.length==4) {
                new InterfazUsuario(a, b, c, args[3]).iniciar();
            } else if (noNulo && a >= 0 && b >= 0 && c >= 0 && validez) {
             new InterfazUsuario(a, b, c).iniciar();
            }
            else {
                System.out.println("Uso: java Main <maxEjerciciosPorRutina> <maxEstiramientosPorRutina> <maxRutinasEnCatalogo> [archivoRutinas]\n");
            }
        } catch(Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

    }
    private static int numeroNoNegativo(String nombre){
        int n;
        try{
            n = Integer.parseInt(nombre);
        }
        catch(NumberFormatException e){
            n = -1;
        }
        return n < 0 ? -1 : n;
    }
}
