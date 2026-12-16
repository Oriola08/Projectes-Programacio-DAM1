package exercicisStringsIncremental.bloc2;

import java.util.Scanner;

public class Exercise3 {
    static void main() {
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Introdueix URL: ");
        String url = keyboard.nextLine();
        int index_protocol = url.indexOf("://");
        int index_domain = url.indexOf("://" + 3);
        int index_path = url.indexOf("/",index_domain);
        int index_route = url.indexOf("?");

        String url_protocol = url.substring(0,index_protocol);
        String url_domain = url.substring(index_path,index_domain);
        String url_path = url.substring(index_path,index_route);
        String url_params = url.substring(index_route + 1);

        System.out.println("El protocol es " + url_protocol);
        System.out.println("El domini es " + url_domain);
        System.out.println("El endpoint es " + url_path);
        System.out.println("L'atribut es " + url_params);
    }
}
