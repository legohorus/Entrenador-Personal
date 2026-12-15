public class Main {
    public static void main(String[] args) {
        // Comprueba los argumentos de la línea de comandos y lanza la interfaz de usuario
        try {
            boolean validez = args.length==3 || args.length==4;
            int a = 0;
            int b = 0;
            int c = 0;
            if (validez){
                a = numeroNoNegativo(args[0]);
                b = numeroNoNegativo(args[1]);
                c = numeroNoNegativo(args[2]);
            }
            if (a >= 0 && b >= 0 && c >= 0 && validez && args.length==4) {
                new InterfazUsuario(a, b, c, args[3]).iniciar();
            } else if (a >= 0 && b >= 0 && c >= 0 && validez) {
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
