import java.util.Scanner;
import java.util.Stack;
public class main {
    public static void main(String[] args) {
        MetodoPila m = new MetodoPila();
        Stack<Integer> pila = new Stack<Integer>();
        int opcion;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("1. Ingresar URL");
            System.out.println("2. Mostrar pagina web");
            System.out.println("3. Retroceder pagina");
            System.out.println("4. Salir");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    pila = m.llenarURL(pila);
                    break;
                case 2:
                    m.mostrarPaginaWeb(pila);
                    break;
                case 3:
                    pila = m.RetrocederPagina(pila);
                    break;
                case 4:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        } while (opcion != 4);
    }

    
}
