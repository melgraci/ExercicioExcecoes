package model;

public class Main {
    public static void main(String[] args) {

        Voo voo = new Voo("123", 5, 100.0);

        try {
            voo.reservarAssento(2, 200);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            voo.reservarAssento(1, 50);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

       
        try {
            voo.reservarAssento(10, 1000);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        
        try {
            voo.cancelarVoo();
        } catch (VooCanceladoException e) {
            System.out.println(e.getMessage());
        }
    }
}