/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
import prueba.pkg1.parcial.pkg1.Email;
import prueba.pkg1.parcial.pkg1.EmailAccount;

public class Main {

    private static EmailAccount[] Cuentas = new EmailAccount[100];
    private static EmailAccount CuentaActiva = null;
    
    private static Scanner Scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            opcion = MenuInicial();
        } while (opcion != 0);
        System.out.println("Hasta luego.");
    }

    private static int MenuInicial() {
        System.out.println("\n=== MENU INICIAL ===");
        System.out.println("1. Login");
        System.out.println("2. Crear cuenta");
        System.out.println("0. Salir");
        System.out.print("Opcion: ");
        int op = LeerEntero();

        switch (op) {
            case 1: Login();       break;
            case 2: CrearCuenta(); break;
        }
        return op;
    }

    private static void Login() {
        System.out.print("Correo: ");
        String correo = Scanner.nextLine();
        System.out.print("Contraseza: ");
        String pass = Scanner.nextLine();

        for (int i = 0; i < Cuentas.length; i++) {
            if (Cuentas[i] != null
                    && Cuentas[i].getCorreo().equals(correo)
                    && Cuentas[i].getContrasena().equals(pass)) {
                CuentaActiva = Cuentas[i];
                System.out.println("Sesion iniciada. Bienvenido, " + CuentaActiva.getNombre());
                MenuPrincipal();
                return;
            }
        }
        System.out.println("Credenciales incorrectas.");
    }

    private static void CrearCuenta() {
        int libre = -1;
        for (int i = 0; i < Cuentas.length; i++) {
            if (Cuentas[i] == null) { 
                libre = i; break; 
            }
        }
        
        if (libre == -1) {
            System.out.println("No hay espacio para nuevas cuentas");
            return;
        }

        System.out.print("Direccion de correo: ");
        String correo = Scanner.nextLine();

        for (int i = 0; i < Cuentas.length; i++) {
            if (Cuentas[i] != null && Cuentas[i].getCorreo().equals(correo)) {
                System.out.println("Ese correo ya esta registrado");
                return;
            }
        }

        System.out.print("Nombre completo: ");
        String nombre = Scanner.nextLine();
        System.out.print("Contraseña: ");
        String pass = Scanner.nextLine();

        Cuentas[libre] = new EmailAccount(correo, pass, nombre);
        CuentaActiva   = Cuentas[libre];
        System.out.println("Cuenta creada. Bienvenido, " + nombre);
        MenuPrincipal();
    }

    private static void MenuPrincipal() {
        int op;
        do {
            System.out.println("\n=== MENU PRINCIPAL (" + CuentaActiva.getCorreo() + ") ===");
            System.out.println("1. Ver inbox");
            System.out.println("2. Mandar correo");
            System.out.println("3. Leer un correo");
            System.out.println("4. Limpiar inbox");
            System.out.println("5. Cerrar sesion");
            System.out.print("Opcion: ");
            op = LeerEntero();

            switch (op) {
                case 1: CuentaActiva.MostrarInbox();     break;
                case 2: MandarCorreo();                  break;
                case 3: LeerCorreo();                    break;
                case 4: CuentaActiva.EliminarLeidos();   break;
                case 5: CuentaActiva = null;
                        System.out.println("Sesion cerrada.");{ 
                            break;
                        }
                default: System.out.println("Opcion no valida.");
            }
        } while (op != 5);
    }

    private static void MandarCorreo() {
        System.out.print("Destinatario: ");
        String dest = Scanner.nextLine();

        EmailAccount destinatario = null;
        for (int i = 0; i < Cuentas.length; i++) {
            if (Cuentas[i] != null && Cuentas[i].getCorreo().equals(dest)) {
                destinatario = Cuentas[i];
                break;
            }
        }

        if (destinatario == null) {
            System.out.println("El destinatario no existe.");
            return;
        }

        System.out.print("Asunto: ");
        String asunto = Scanner.nextLine();
        System.out.print("Contenido: ");
        String contenido = Scanner.nextLine();

        Email email = new Email(CuentaActiva.getCorreo(), asunto, contenido);
        
        boolean enviado = destinatario.RecibirCorreo(email);
        System.out.println(enviado ? "Correo enviado correctamente" : "No se pudo enviar: inbox del destinatario lleno");
    }

    private static void LeerCorreo() {
        System.out.print("Posicion del correo: ");
        int pos = LeerEntero();
        CuentaActiva.LeerCorreo(pos);
    }

    private static int LeerEntero() {
        while (!Scanner.hasNextInt()) {
            Scanner.nextLine();
            System.out.print("Ingrese un numero valido: ");
        }
        int numero = Scanner.nextInt();
        Scanner.nextLine();
        return numero;
    }
} 
