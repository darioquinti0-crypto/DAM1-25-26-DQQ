package ud1;
import java.util.Scanner;

public class ProgramaParejas1 {
/**
 * @author Darío y Marco
 * 
 */
public static void main(String[] args) throws Exception {

    
Scanner sc = new Scanner(System.in);
System.out.print("Introduce la cantidad de hectáreas: ");
double hectareas = sc.nextDouble();
double hectareasM2 = hectareas * 10000;

double campoFutbol = hectareasM2 / 7350;
System.out.printf("Las hectáreas quemadas equivalen a: %.2f pistas de basket %n ",campoFutbol);

double campoBasket = hectareasM2 / 700;
System.out.printf("Las hectáreas quemadas equivalen a: %.2f pistas de basket %n ",campoBasket);

double campoTenis = hectareasM2 / 260.7569;
System.out.printf("Las hectáreas quemadas equivalen a: %.2f campos de tenis %n ",campoTenis);

double retiroQuemados = hectareas / 125;
System.out.printf("Las hectáreas quemadas equivalen a: %.2f parques del retiro quemados %n ",retiroQuemados);
sc.close();
}
}