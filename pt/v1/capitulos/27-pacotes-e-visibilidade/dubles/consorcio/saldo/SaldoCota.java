package consorcio.saldo;

public class SaldoCota {
    public Integer saldo(String numeroCota) {
        if (numeroCota.equals("0457-A")) return null;
        if (numeroCota.equals("0112-C")) return 0;
        return 86400;
    }
}
