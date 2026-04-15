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

    public ReservaAerea(String numeroVoo2, String cpfPassageiro2, int idadePassageiro2, int valorPassagem2,
			int assentosDisponiveis2, boolean vooInternacional2, boolean passageiroPossuiVisto2, int saldoCliente2) {
		
	}

	public void reservar() throws Exception {

        if (idadePassageiro < 18)
            throw new IdadeMinimaException("Menor de idade");

        if (idadePassageiro > 100)
            throw new IdadeMaximaException("Idade inválida");

        if (assentosDisponiveis == 0)
            throw new SemAssentoException("Sem assentos");

        if (valorPassagem > saldoCliente)
            throw new SaldoInsuficienteException("Saldo insuficiente");

        if (vooInternacional && !passageiroPossuiVisto)
            throw new SemVistoException("Sem visto");

        if (!cpfPassageiro.matches("\\d{11}"))
            throw new CpfInvalidoException("CPF inválido");

        if (valorPassagem <= 0)
            throw new ValorInvalidoException("Valor inválido");

        int qtd = reservasPorCpf.getOrDefault(cpfPassageiro, 0);
        if (qtd >= 3)
            throw new LimiteReservasException("Limite atingido");

        reservasPorCpf.put(cpfPassageiro, qtd + 1);
        assentosDisponiveis--;
        saldoCliente -= valorPassagem;

        System.out.println("Reserva realizada com sucesso!");
    }
}