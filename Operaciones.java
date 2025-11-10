import java.util.Scanner;

public class Operaciones{
	public static void main(String[]args){
		int num1,num2,resultadoSuma,resultadoResta,resultadoMultiplicacion,resultadoDivision;
		Scanner sc=new Scanner(System.in);
		System.out.println("Este programa reliza las 4 operaciones aritmeticas básicas entre dos numeros, ingrese los datos solicitados para realizar las operaciones");
		System.out.println("\nIngrese el primer número:\n");
		num1=sc.nextInt();
		System.out.println("\nIngrese el segundo número:\n");
		num2=sc.nextInt();
		resultadoSuma=num1+num2;
		resultadoResta=num1-num2;
		resultadoMultiplicacion=num1*num2;
		resultadoDivision=num1/num2;
		System.out.println("\nEl resultado de "+num1+" + "+num2+" es: "+resultadoSuma);
		System.out.println("El resultado de "+num1+" - "+num2+" es: "+resultadoResta);
		System.out.println("El resultado de "+num1+" x "+num2+" es: "+resultadoMultiplicacion);
		System.out.println("El resultado de "+num1+" ÷ "+num2+" es: "+resultadoDivision);
	}
}