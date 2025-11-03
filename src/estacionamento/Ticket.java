package estacionamento;

public class Ticket {
    private int numero;
    private double valor;
    private boolean pago;

    public Ticket(int numero, double valor) {
        this.numero = numero;
        this.valor = valor;
    }

    public void pagar(){
        this.pago = true;
    }

    public int getNumero() {
        return numero;
    }

    public double getValor() {
        return valor;
    }

    public boolean isPago() {
        return pago;
    }

    @Override
    public String toString(){
        return "Ticket [" + "numero: " + numero + " / valor:" + valor + " / pago:" + pago + ']';
    }
}
