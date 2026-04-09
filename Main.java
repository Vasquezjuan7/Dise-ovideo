import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Publicacion> publicaciones = new ArrayList<>();

        // Datos iniciales para probar
        publicaciones.add(new Libro("Cien Años de Soledad", 25000, 450, 1967));
        publicaciones.add(new Disco("Thriller", 15000, 42.0f));

        int opcion = 0;
        do {
            System.out.println("\n--- MENU EDITORIAL ---");
            System.out.println("1. Mostrar todas las publicaciones");
            System.out.println("2. Agregar un Libro");
            System.out.println("3. Agregar un Disco");
            System.out.println("4. Agregar un Video");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");
            
            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1:
                        System.out.println("\n--- LISTA DE PUBLICACIONES ---");
                        for (Publicacion p : publicaciones) {
                            System.out.println(p.toString());
                        }
                        break;

                    case 2:
                        System.out.print("Titulo del libro: ");
                        String tLibro = scanner.nextLine();
                        System.out.print("Precio: ");
                        double pLibro = Double.parseDouble(scanner.nextLine());
                        System.out.print("Numero de paginas: ");
                        int paginas = Integer.parseInt(scanner.nextLine());
                        System.out.print("Año de publicacion: ");
                        int anio = Integer.parseInt(scanner.nextLine());
                        publicaciones.add(new Libro(tLibro, pLibro, paginas, anio));
                        System.out.println("¡Libro agregado!");
                        break;

                    case 3:
                        System.out.print("Titulo del disco: ");
                        String tDisco = scanner.nextLine();
                        System.out.print("Precio: ");
                        double pDisco = Double.parseDouble(scanner.nextLine());
                        System.out.print("Duracion (minutos): ");
                        float duracion = Float.parseFloat(scanner.nextLine());
                        publicaciones.add(new Disco(tDisco, pDisco, duracion));
                        System.out.println("¡Disco agregado!");
                        break;

                    case 4:
                        System.out.print("Titulo del video: ");
                        String tVideo = scanner.nextLine();
                        System.out.print("Precio: ");
                        double pVideo = Double.parseDouble(scanner.nextLine());
                        System.out.print("Duracion (horas): ");
                        float horas = Float.parseFloat(scanner.nextLine());
                        System.out.println("Seleccione idioma (1.ESPANOL, 2.INGLES, 3.PORTUGUES): ");
                        int idOp = Integer.parseInt(scanner.nextLine());
                        Idioma idioma = Idioma.ESPANOL;
                        if(idOp == 2) idioma = Idioma.INGLES;
                        if(idOp == 3) idioma = Idioma.PORTUGUES;
                        
                        publicaciones.add(new Video(tVideo, pVideo, horas, idioma));
                        System.out.println("¡Video agregado!");
                        break;

                    case 5:
                        System.out.println("Saliendo del programa...");
                        break;

                    default:
                        System.out.println("Opcion no valida.");
                }
            } catch (Exception e) {
                System.out.println("Error en el ingreso de datos. Intente de nuevo.");
            }

        } while (opcion != 5);

        scanner.close();
    }
}
