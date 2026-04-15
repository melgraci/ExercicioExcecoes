package model;


public class ContaBancaria {
 private int numero;
 private int titular;
 private double saldo;
 private boolean contaAtiva;
 
 public ContaBancaria (int numero, int titular, double saldo, boolean contaAtiva) {
     this.numero = numero;
     this.titular = titular;
     this.saldo = saldo;
     this.contaAtiva = contaAtiva;
 }
 
 public int getNumero() {
     return  numero;
 }
 
 public void setNumero(int numero) {
    this.numero = numero;
 }

 public int getTitular() {
     return titular;
 }
 
 public void setTitular(int titular) {
     this.titular = titular;
 }
 
 public double getSaldo() {
     return saldo;
 }
 
 public void setSaldo(double saldo) {
     this.saldo = saldo;
 }
 
 public boolean isAtiva() {
    return contaAtiva;
 }

 public void setAtiva(boolean contaAtiva) {
    this.contaAtiva = contaAtiva;
 }


 public double sacarSaldo(double valor) 
         throws ContaInativaException, SaldoInsuficienteException {
     
     if(valor <= 0) {
         throw new ValorInvalidoException("valor invalido");
     }
     else if(contaAtiva == false) {
        throw new ContaInativaException("a conta não está ativada");
     }
     else if(valor > saldo) {
         throw new SaldoInsuficienteException("saldo insuficiente");
     }
     
     saldo -= valor;
     return saldo;
 }

 
 public void depositar(double valor) {
     if(valor <= 0) {
         throw new ValorInvalidoException("valor invalido");
     }
     
     saldo += valor;
 }
}