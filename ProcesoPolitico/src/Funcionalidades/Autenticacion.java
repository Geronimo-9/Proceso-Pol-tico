package Funcionalidades;

public class Autenticacion {


    static boolean autenticarPersona(int id, String contrasena){
        return id == 1234567890 && contrasena.equals("pqr");
    }


}
