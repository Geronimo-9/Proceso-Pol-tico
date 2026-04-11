package Clientes;

public abstract class Persona {

    public int id;
    public String nombre;
    public String contrasena;
    public int edad;
    public String direccion;

    public Persona(int id, String nombre, int edad, String direccion, String contrasena) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.direccion = direccion;
        this.contrasena = contrasena;
    }




}





