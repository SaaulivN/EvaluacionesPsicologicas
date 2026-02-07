import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Coleccion miColeccion = new Coleccion();

        miColeccion.agregarInstrumento(new Instrumento("Inventario de Ansiedad de Beck", "Beck", true, 95, 105, 1988, Tipo.ANSIEDAD, Forma.CUESTIONARIO, Finalidad.IDENTIFICAR));
        miColeccion.agregarInstrumento(new Instrumento("Escala de Estres Percibido", "Cohen", false, 85, 101, 1983, Tipo.ESTRES, Forma.ESCALA, Finalidad.IDENTIFICAR));
        miColeccion.agregarInstrumento(new Instrumento("Test de Estres Laboral", "Beck", true, 90, 110, 2005, Tipo.ESTRES, Forma.TEST, Finalidad.IDENTIFICAR));
        miColeccion.agregarInstrumento(new Instrumento("Escala de Salud Mental", "Smith", true, 80, 102, 2010, Tipo.AMBAS, Forma.ESCALA, Finalidad.MANEJAR));

        try (Scanner sc = new Scanner(System.in)) {
            boolean salir = false;
            while (!salir) {
                System.out.println("\n=== SISTEMA SALUD MENTAL - MENU ===");
                System.out.println("[1] Buscar por autor");
                System.out.println("[2] Buscar por finalidad (identificar/manejar)");
                System.out.println("[3] Buscar por forma (test/escala/cuestionario)");
                System.out.println("[4] Buscar por condicion (estres/ansiedad/ambas)");
                System.out.println("[5] Buscar por validez y confiabilidad");
                System.out.println("[6] Mostrar todos ordenados por clave");
                System.out.println("[7] Mostrar todos ordenados por autor");
                System.out.println("[8] Consultar por condicion y si estan validados");
                System.out.println("[9] Eliminar por clave");
                System.out.println("[0] Salir");
                System.out.print("Seleccione una opcion: ");
                String opt = sc.nextLine().trim();
                switch (opt) {
                    case "1":
                        System.out.print("Introduzca autor: ");
                        String autor = sc.nextLine().trim();
                        miColeccion.buscarPorAutor(autor);
                        break;
                    case "2":
                        System.out.print("Introduzca finalidad (identificar/manejar): ");
                        String fin = sc.nextLine().trim();
                        Finalidad finalidad = fin.equalsIgnoreCase("manejar") ? Finalidad.MANEJAR : Finalidad.IDENTIFICAR;
                        miColeccion.buscarPorFinalidad(finalidad);
                        break;
                    case "3":
                        System.out.print("Introduzca forma (test/escala/cuestionario): ");
                        String f = sc.nextLine().trim().toLowerCase();
                        Forma forma;
                        switch (f) {
                            case "test": forma = Forma.TEST; break;
                            case "escala": forma = Forma.ESCALA; break;
                            default: forma = Forma.CUESTIONARIO; break;
                        }
                        miColeccion.buscarPorForma(forma);
                        break;
                    case "4":
                        System.out.print("Introduzca condicion (estres/ansiedad/ambas): ");
                        String c = sc.nextLine().trim().toLowerCase();
                        Tipo tipo;
                        switch (c) {
                            case "ansiedad": tipo = Tipo.ANSIEDAD; break;
                            case "ambas": tipo = Tipo.AMBAS; break;
                            default: tipo = Tipo.ESTRES; break;
                        }
                        miColeccion.buscarPorTipo(tipo);
                        break;
                    case "5":
                        System.out.print("Validez (true/false): ");
                        boolean val = Boolean.parseBoolean(sc.nextLine().trim());
                        System.out.print("Confiabilidad minima (numero): ");
                        int min = Integer.parseInt(sc.nextLine().trim());
                        miColeccion.buscarPorValidezYConfiabilidad(val, min);
                        break;
                    case "6":
                        miColeccion.ordenarPorClave();
                        miColeccion.getInstrumentos().forEach(System.out::println);
                        break;
                    case "7":
                        miColeccion.ordenarPorAutor();
                        miColeccion.getInstrumentos().forEach(System.out::println);
                        break;
                    case "8":
                        System.out.print("Introduzca condicion (estres/ansiedad/ambas): ");
                        String cond = sc.nextLine().trim().toLowerCase();
                        Tipo t2;
                        switch (cond) {
                            case "ansiedad": t2 = Tipo.ANSIEDAD; break;
                            case "ambas": t2 = Tipo.AMBAS; break;
                            default: t2 = Tipo.ESTRES; break;
                        }
                        System.out.print("Solo validados? (true/false): ");
                        boolean v = Boolean.parseBoolean(sc.nextLine().trim());
                        miColeccion.buscarPorCondicionYValidados(t2, v);
                        break;
                    case "9":
                        System.out.print("Introduzca clave a eliminar: ");
                        int clave = Integer.parseInt(sc.nextLine().trim());
                        boolean eliminado = miColeccion.eliminarPorClave(clave);
                        if (eliminado) System.out.println("Confirmación: El elemento fue borrado.");
                        else System.out.println("No se encontro instrumento con clave: " + clave);
                        break;
                    case "0":
                        salir = true;
                        break;
                    default:
                        System.out.println("Opcion no valida.");
                }
            }
        }
    }
}
