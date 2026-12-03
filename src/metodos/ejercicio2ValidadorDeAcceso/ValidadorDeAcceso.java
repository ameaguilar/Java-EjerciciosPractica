package metodos.ejercicio2ValidadorDeAcceso;
import java.util.Locale;
import java.util.Scanner;

public class ValidadorDeAcceso {

    private static final String USUARIO = "ameyalito";
    private static final String CONTRASENIA = "elotes100";

    static boolean validarAcceso(String usuario, String contrasenia) {

        if (usuario.equals(USUARIO) & contrasenia.equals(CONTRASENIA)) {
            return true;
        } else {
            return false;
        }

    } //metodo validarAcceso que recibe los datos

    public static void main (String[] args) {

       Scanner sc = new Scanner(System.in);

       System.out.println("Ingresa tu nombre de usuario");
       String usuario = sc.nextLine();

        System.out.println("Ingresa tu contraseña");
        String contrasenia = sc.nextLine();

       if (validarAcceso(usuario, contrasenia)) {
           System.out.println("Acceso validado");
           sc.close();
           return;
       } else {
           System.out.println("Revisa tus datos, acceso inválido");
       }//if
        sc.close();

    }//main
} //ValidadorDeAcceso class