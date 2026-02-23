package Encapsulamento;

public class CartaoPassagem {
    private double saldo;

    public double getSaldo() {
        return saldo;
    }

    private void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void recarregar(double valor){
        setSaldo(valor);

//        saldo += valor;
    }

}
