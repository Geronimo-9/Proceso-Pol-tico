package Clientes;


public class Ciudadano extends Persona {


    public Ciudadano(int id, String nombre, int edad, String direccion, String contrasena) {
        super(id, nombre, edad, direccion, contrasena);
    }


public void seccionCiudadano(int id, String contrasena){


}

    public void regitrarse(int id, String nombre, int edad, String direccion){
        System.out.println("Su registro al sistema ha sido correcto");
    }


    public void registrarVoto(){
        System.out.println("su voto se ha registrado correctamente");
    }




    //Prototipo Funcional (OK)
    public void verTarjeton(){
        System.out.println("lista de candidatos disponibles");
        System.out.println("[1] Felipe Diaz -- Partido: [Alianza Verde]");
        System.out.println("[2] Duvan Perez -- Partido: [Polo Central]");
        System.out.println("[3] Ramiro Lopez -- Partido: [Nueva Vida]");
        System.out.println("[4] Alejandra Acosta -- Partido: [Siempre Contigo]");

    }


}
