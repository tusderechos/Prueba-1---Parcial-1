/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prueba.pkg1.parcial.pkg1;

/**
 *
 * @author USUARIO
 */
public class Email {

   private String Emisor;
   private String Asunto;
   private String Contenido;
   private boolean Leido;
   
    public Email(String Emisor, String Asunto, String Contenido) {
        this.Emisor = Emisor;
        this.Asunto = Asunto;
        this.Contenido = Contenido;
        this.Leido = false;
    }

    public String getEmisor() {
        return Emisor;
    }

    public void setEmisor(String Emisor) {
        this.Emisor = Emisor;
    }

    public String getAsunto() {
        return Asunto;
    }

    public void setAsunto(String Asunto) {
        this.Asunto = Asunto;
    }

    public String getContenido() {
        return Contenido;
    }

    public void setContenido(String Contenido) {
        this.Contenido = Contenido;
    }

    public boolean isLeido() {
        return Leido;
    }

    public void setLeido(boolean Leido) {
        this.Leido = Leido;
    }
    
    public void MarcarLeido() {
        this.Leido = true;
    }
    
    public void Imprimir() {
        System.out.println("DE: " + Emisor);
        System.out.println("ASUNTO: " + Asunto);
        System.out.println(Contenido);
        System.out.println();
    }
}
