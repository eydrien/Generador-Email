
public class GeneradorEmails {
    static void main() {
        var nombre = "Adrian david Gonzalez Romero";
        var empresa = "Reg" ;
        var dominio = "com.co";

        //normalizaciones
        var nombreNormanilzado = nombre.replace(" ",".");
        var emailNormalizado = "@"+empresa.replace(" ",".")+"."+dominio;

        System.out.println("*****Generador Emails*****");
        System.out.println("Nombre de usuario: "+ nombre);
        System.out.println("Nombre de usuario normalizado: "+nombreNormanilzado);
        System.out.println();
        System.out.println("Nombre de la empresa: "+empresa);
        System.out.println("Extension del dominio: " + dominio);
        System.out.println("Dominio de email normalizado: "+ emailNormalizado);
        System.out.println();
        System.out.println("Email finalizado generado: "+nombreNormanilzado+emailNormalizado);
    }
}