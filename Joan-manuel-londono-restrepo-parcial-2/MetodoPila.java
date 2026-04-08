import java.net.URL;
import java.util.Scanner;
import java.util.Stack;

public class MetodoPila {



    Scanner sc = new Scanner(System.in);
    public Stack<Integer> llenarURL(Stack<Integer> p) {
        MetodoPila m = new MetodoPila();
        System.out.println("Ingrese la URL");
        String url = sc.nextLine();
       
        p.push(url.hashCode());
        return p;

    }



    public void mostrarPaginaWeb(Stack<Integer> p) {
        for ( int i = 0; i < p.size(); i++) {
            System.out.println("Pagina web: " + p.get(i));
            
        }
    
        
    
}
    public Stack<Integer> RetrocederPagina(Stack<Integer> p) {
        if (p.isEmpty()) {
            System.out.println("No hay paginas web");
        } else {
            p.pop();
        }
        return p;
      
}
}
    
