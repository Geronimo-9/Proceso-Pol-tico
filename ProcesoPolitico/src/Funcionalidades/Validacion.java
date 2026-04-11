package Funcionalidades;

import java.security.InvalidParameterException;

import static Funcionalidades.Autenticacion.autenticarPersona;

public class Validacion {

    public static void validarUsuario(int id, String contrasena){

        if(autenticarPersona(id,contrasena)){
            System.out.println("incio de Seccion Correctamente");
        } else {
            System.out.println("Error: El Docuemnto de identidad o la contraseña no son correctos");
        }

    }







}
