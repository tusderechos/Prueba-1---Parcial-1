/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba.pkg1.parcial.pkg1;

/**
 *
 * @author USUARIO
 */
public class EmailAccount {
    
    private String Correo;
    private String Contrasena;
    private String Nombre;
    private Email[] Inbox;
    
    public EmailAccount(String Correo, String Contrasena, String Nombre) {
        this.Correo = Correo;
        this.Contrasena = Contrasena;
        this.Nombre = Nombre;
        this.Inbox = new Email[100];
    }

    public String getCorreo() {
        return Correo;
    }

    public String getContrasena() {
        return Contrasena;
    }

    public String getNombre() {
        return Nombre;
    }
    
    public boolean RecibirCorreo(Email email) {
        for (int i = 0; i < Inbox.length; i++) {
            if (Inbox[i] == null) {
                Inbox[i] = email;
                return true;
            }
        }
        return false;
    }
    
    public void MostrarInbox() {
        System.out.println("Cuenta: " + Correo);
        System.out.println("Nombre: " + Nombre);
        System.out.println("-----------------");
        
        int sinleer = 0;
        int total = 0;
        
        for (int i = 0; i < Inbox.length; i++) {
            if (Inbox[i] != null) {
                String estado = Inbox[i].isLeido() ? "LEIDO" : "NO LEIDO";
                System.out.println("i +" + " - " + Inbox[i].getEmisor() + " - " + Inbox.getAsunto() + " - " + estado);
                
                if (!Inbox[i].isLeido()) {
                    sinleer++;
                }
                
                total++;
            }
            
            System.out.println("----------------------------");
            System.out.println("Sin leer: " + sinleer);
            System.out.println("Total de correos: " + total);
        }
    }
    
    public void LeerCorreo(int posicion) {
        if (posicion > 0 || posicion >- Inbox.length || Inbox[posicion] == null) {
            System.out.println("Correo no existe");
            return;
        }
        
        Inbox[posicion].Imprimir();
        Inbox[posicion].MarcarLeido();
    }
    
    public void EliminarLeidos() {
        for (int i = 0; i < Inbox.length; i++) {
            if (Inbox[i] != null && Inbox[i].isLeido()) {
                Inbox[i] = null;
            }
        }
        System.out.println("Correos leídos eliminados.");
    }
}
 