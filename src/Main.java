import java.util.Scanner;

public class Main{
public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);

    System.out.print( "ingrese su nombre: ");
    String nombre = entrada.nextLine();

    System.out.print( "Ingrese su apellido: ");
    String apellido = entrada.nextLine();

    System.out.print( "Ingrese su edad: ");
    int edad = entrada.nextInt();
    entrada.nextLine();

    System.out.print("Ingrese su edad: ");
    String ciudad = entrada.nextLine();

    Variables persona = new Variables(nombre, apellido, edad, ciudad);

    persona.presentar();
    entrada.close();

}

}