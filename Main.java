import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        while (salir) {
            
        Personajes user = null;

        System.out.println("Crear un personaje:\n 1.Vampiro\n 2.Dragón\n 3.Princesa \n 4.Salir");
        byte eleccionUsuario = scanner.nextByte();
        scanner.nextLine();

        switch (eleccionUsuario) {
            case 1:
                System.out.println("Ingrese el nombre del vampiro:");
                String nombreVampiro = scanner.nextLine();

                System.out.println("Ingrese la habilidad:");
                String skillVampiro = scanner.nextLine();

                System.out.println("Ingrese el nivel:");
                int nivelVampiro = scanner.nextInt();
                scanner.nextLine(); 

                System.out.println("Ingrese la transformación del vampiro:");
                String transformacionVampiro = scanner.nextLine();

                user = new Vampiro(nombreVampiro, skillVampiro, nivelVampiro, transformacionVampiro);
                break;

            case 2:
                System.out.println("Ingrese el nombre del vampiro:");
                String nombrePrincesa = scanner.nextLine();

                System.out.println("Ingrese la habilidad:");
                String skillPrincesa = scanner.nextLine();

                System.out.println("Ingrese el nivel:");
                int nivelPrincesa = scanner.nextInt();
                scanner.nextLine(); 

                System.out.println("Ingrese la transformación del vampiro:");
                String vozPrincesa = scanner.nextLine();

                user = new Princesa(nombrePrincesa, skillPrincesa, nivelPrincesa, vozPrincesa);
                break;

            case 3:
                System.out.println("Ingrese el nombre del vampiro:");
                String nombreDragon = scanner.nextLine();

                System.out.println("Ingrese la habilidad:");
                String skillDragon = scanner.nextLine();

                System.out.println("Ingrese el nivel:");
                int nivelDragon = scanner.nextInt();
                scanner.nextLine(); 

                System.out.println("Ingrese la transformación del vampiro:");
                String fuegoDragon = scanner.nextLine();

                user = new Dragon(nombreDragon, skillDragon, nivelDragon, fuegoDragon);
                break;

            case 4:
                salir = true; 
                System.out.println("Hasta una nueva aventura!");
                break;

            default:
                System.out.println("Opción no válida");
                break;
        }
        
        if (user != null) {
            System.out.println(user.getMostrarInfo());
            user.poder();
            user.aumentarNivel();
            System.out.println("Nuevo nivel: " + user.getNivel());
        }
    }

        scanner.close();
    }
}
