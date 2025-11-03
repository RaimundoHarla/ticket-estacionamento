package estacionamento;

import java.util.ArrayList;

public class MaquinaEstacionamento {
    private ArrayList<Ticket> tickets;
    private double saldo;
    private int proximoNumero;
    private double valorFixo;

    public MaquinaEstacionamento(double valorFixo) {
        this.valorFixo = valorFixo;
        this.tickets = new ArrayList<>();
        this.saldo = 0;
        this.proximoNumero = 1;
    }

    public Ticket emitirTicket() {
        Ticket novoTicket = new Ticket(proximoNumero, valorFixo);
        tickets.add(novoTicket);
        proximoNumero++;
        return novoTicket;
    }

    public boolean pagarTicket(int numeroTicket) {
        for (Ticket t : tickets) {
            if (t.getNumero() == numeroTicket) {
                if (!t.isPago()) {
                    t.pagar();
                    saldo += t.getValor();
                    return true;
                } else {
                    System.out.println("Ticket já foi pago!");
                    return false;
                }
            }
        }
        System.out.println("Ticket não encontrado!");
        return false;
    }

    public double getSaldo() {
        return saldo;
    }

    public void listarTickets() {
        for (Ticket t : tickets) {
            System.out.println(t);
        }
    }
}
