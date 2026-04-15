package model;

public class Main {
    public static void main(String[] args) {

        ReservaAerea r = new ReservaAerea("1", "12345678901", 25, 100, 5, true, false, 200);

        try {
            r.reservar();
        } catch (IdadeMinimaException e) {
            System.out.println(e.getMessage());
        } catch (IdadeMaximaException e) {
            System.out.println(e.getMessage());
        } catch (SemAssentoException e) {
            System.out.println(e.getMessage());
        } catch (SaldoInsuficienteException e) {
            System.out.println(e.getMessage());
        } catch (SemVistoException e) {
            System.out.println(e.getMessage());
        } catch (CpfInvalidoException e) {
            System.out.println(e.getMessage());
        } catch (LimiteReservasException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro geral");
        }
    }
}