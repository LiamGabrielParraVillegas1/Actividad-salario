import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa tu nombre:");
        String nombre = sc.nextLine();
        System.out.println("Cuantas horas trabajaste:");
        int horas = sc.nextInt();
        int pago_horas = 100;
        int salario_bruto = pago_horas * horas;
        double isr = salario_bruto * .10;
        double salario_neto = salario_bruto - isr;


        System.out.println("Tu nombre es: "+nombre);
        System.out.println("Trabajaste estas horas: "+horas);
        System.out.println("Tu salario bruto es: "+salario_bruto);
        System.out.println("Tus impuestos son: "+isr);
        System.out.println("Tu salario neto es de: "+salario_neto);
        if (salario_neto>=12000){
            System.out.println("Empleado con ingresos altos");
        }else {
            System.out.println("Empleado con salario normal");
        }
    }
}