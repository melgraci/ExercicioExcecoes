package model;

import java.util.HashMap;

public class ReservaAerea {

    private String numeroVoo;
    private String cpfPassageiro;
    private int idadePassageiro;
    private double valorPassagem;
    private int assentosDisponiveis;
    private boolean vooInternacional;
    private boolean passageiroPossuiVisto;
    private double saldoCliente;

   
    private static HashMap<String, Integer> reservasPorCpf = new HashMap<>();

    public ReservaAerea(String numeroVoo, String cpfPassageiro, int idadePassageiro,
                        double valorPassagem, int assentosDisponiveis,
                        boolean vooInternacional, boolean passageiroPossuiVisto,
                        double saldoCliente) {

        this.numeroVoo = numeroVoo;
        this.cpfPassageiro = cpfPassageiro;
        this.idadePassageiro = idadePassageiro;
        this.valorPassagem = valorPassagem;
        this.assentosDisponiveis = assentosDisponiveis;
        this.vooInternacional = vooInternacional;
        this.passageiroPossuiVisto = passageiroPossuiVisto;
        this.saldoCliente = saldoCliente;
    }

    public String reservar() {

        if (idadePassageiro < 18) return "ERRO_IDADE_MINIMA";
        if (idadePassageiro > 100) return "ERRO_IDADE_MAXIMA";
        if (assentosDisponiveis == 0) return "ERRO_SEM_ASSENTO";
        if (valorPassagem > saldoCliente) return "ERRO_SALDO_INSUFICIENTE";
        if (vooInternacional && !passageiroPossuiVisto) return "ERRO_SEM_VISTO";
        if (!cpfPassageiro.matches("\\d{11}")) return "ERRO_CPF_INVALIDO";
        if (valorPassagem <= 0) return "ERRO_VALOR_INVALIDO";

        int qtd = reservasPorCpf.getOrDefault(cpfPassageiro, 0);
        if (qtd >= 3) return "ERRO_LIMITE_RESERVAS";

        
        reservasPorCpf.put(cpfPassageiro, qtd + 1);
        assentosDisponiveis--;
        saldoCliente -= valorPassagem;

        return "SUCESSO";
    }
}