package pullrequest;

import java.util.Scanner;

public class Personaje {
    private final String nom;
    private int dinero;
    Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Personaje jugador = new Personaje("Trevor", 500);
        jugador.mostrarInfo();
        jugador.gastar();
    }
    public Personaje(String nom, int dinero) {
        this.nom = nom;
        this.dinero = dinero;
    }
    public void mostrarInfo() {
        System.out.println(nom + " tiene " + dinero + "$.");
    }

    public void gastar() {
        System.out.println("INGRESE DINERO QUE DESEA GASTAR");;
        int dineroGastar = sc.nextInt();
        dinero -= dineroGastar;
        System.out.println(nom +" gasto " +  dineroGastar + "$.");
        System.out.println("Dinero total: " + dinero);
    }
}