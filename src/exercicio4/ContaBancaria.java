package exercicio4;

public class ContaBancaria {

    private int id;
    private String numeroConta;
    private double saldo;
    private int correntistaId;

    public ContaBancaria(int id, String numeroConta, double saldo, int correntistaId) {
        this.id = id;
        this.numeroConta = numeroConta;
        this.saldo = saldo;
        this.correntistaId = correntistaId;
    }

    public int getId() { return id; }
    public String getNumeroConta() { return numeroConta; }
    public double getSaldo() { return saldo; }
    public int getCorrentistaId() { return correntistaId; }

    public void setId(int id) { this.id = id; }
    public void setNumeroConta(String numeroConta) { this.numeroConta = numeroConta; }
    public void setSaldo(double saldo) { this.saldo = saldo; }
    public void setCorrentistaId(int correntistaId) { this.correntistaId = correntistaId; }

    @Override
    public String toString() {
        return "Conta: " + numeroConta + " | Saldo: R$" + String.format("%.2f", saldo)
                + " | CorrentistaID: " + correntistaId;
    }
}

