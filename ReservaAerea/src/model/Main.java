package model;

public class Main {
    public static void main(String[] args) {

        ReservaAerea reserva1 = new ReservaAerea("1", "12345678901", 25, 100, 5, false, false, 200);
        System.out.println(reserva1.reservar()); 

        ReservaAerea reserva2 = new ReservaAerea("1", "12345678901", 25, 100, 5, false, false, 50);
        System.out.println(reserva2.reservar());

        ReservaAerea reserva3 = new ReservaAerea("1", "12345678901", 15, 100, 5, false, false, 200);
        System.out.println(reserva3.reservar()); 

        ReservaAerea reserva4 = new ReservaAerea("1", "12345678901", 5, 100, 5, true, false, 200);
        System.out.println(reserva4.reservar()); 

        ReservaAerea reserva5 = new ReservaAerea("1", "12345678901", 25, 100, 0, false, false, 200);
        System.out.println(reserva5.reservar()); 
    }
}