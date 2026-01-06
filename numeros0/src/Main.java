import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int numero=-1;
        int resultado=0;
        List<Integer> numeros =new ArrayList<>();
        while (numero!=0){
            System.out.println("Ingresa un numero, ingresa 0 para terminar");
            Scanner sc=new Scanner(System.in);
            numero=sc.nextInt();
            numeros.add(numero);
            System.out.print("numeros ingresados:");
            for (int i=0;i<numeros.size();i++){
                System.out.print(" "+numeros.get(i));
            }
            System.out.println();
        }
        System.out.println();
        for (int i=0;i<numeros.size();i++){
        resultado=resultado+ numeros.get(i);
        }
        System.out.println("La suma de los numeros es: "+resultado);
    }
}