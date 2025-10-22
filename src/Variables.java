
public class Variables {
    String nombre;
    String apellido;
    int edad;
    String ciudad;

    public Variables(String nombre, String apellido, int edad, String ciudad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.ciudad = ciudad;
    }

    public void presentar() {
        System.out.println("\n--- Presentacion Personal ---");
        System.out.println("Hola, ni nombre es " + nombre + " " + apellido + ".");
        System.out.println("Tengo " + edad + " años y vivo en " + ciudad + ".");
        System.out.println("!Encantado de conocerte¡");
    }
}
