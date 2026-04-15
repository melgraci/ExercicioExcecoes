package model;

public class Voo {
    private String numeroVoo;
    private int assentosDisponiveis;
    private double valorPassagem;
    private boolean cancelado;

    public Voo(String numeroVoo, int assentosDisponiveis, double valorPassagem) {
        this.numeroVoo = numeroVoo;
        this.assentosDisponiveis = assentosDisponiveis;
        this.valorPassagem = valorPassagem;
        this.cancelado = false;
    }

    public void reservarAssento(int quantidade, double valorPago)
            throws VooLotadoException {

        if (quantidade <= 0) {
            throw new ValorInvalidoException("Quantidade inválida");
        }

        if (cancelado) {
            throw new RuntimeException("Voo cancelado"); // segurança extra
        }

        if (quantidade > assentosDisponiveis) {
            throw new VooLotadoException("Não há assentos suficientes");
        }

        if (valorPago < (quantidade * valorPassagem)) {
            throw new ValorInvalidoException("Valor pago insuficiente");
        }

        assentosDisponiveis -= quantidade;
        System.out.println("Reserva realizada com sucesso!");
    }

    public void cancelarVoo() throws VooCanceladoException {
        cancelado = true;
        throw new VooCanceladoException("Voo foi cancelado");
    }
}