package model;

public class Main {

	public static void main(String[] args) {
		ContaBancaria conta = new ContaBancaria(1, 123, 100.0, true);

        try {
            conta.sacarSaldo(150); 
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            conta.depositar(0); 
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Saldo final: " + conta.getSaldo());

	}

}
