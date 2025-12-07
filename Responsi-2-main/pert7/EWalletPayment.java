public class EWalletPayment implements PaymentMethod {

    // TODO: Buat atribut yang diperlukan, misalnya:
    // - nama penyedia layanan (contoh: Dana, OVO, Gopay)
    // - jumlah saldo
    // - nominal transaksi
    private String provider;
    private double saldo;
    private double nominal;

    // TODO: Buat constructor untuk mengisi nilai atribut
    public EWalletPayment(String provider, double saldo, double nominal) {
        this.provider = provider;
        this.saldo = saldo;
        this.nominal = nominal;
    }

    // TODO: Implementasikan semua method yang ada pada interface PaymentMethod
    @Override
    public String processPayment() {
        double total = nominal + getTransactionFee();
        if (saldo >= total) {
            saldo -= total;
            return "Pembayaran berhasil!";
        } else {
            return "Pembayaran gagal! Saldo tidak cukup.";
        }
    }

    @Override
    public String getPaymentDetails() {
        return "Pembayaran dilakukan melalui " + provider;
    }

    @Override
    public double getTransactionFee() {
        return 2000; // biaya tetap
    }

    @Override
    public double getBalance() {
        return saldo;
    }
    // Catatan:
    // - Pada method processPayment(), lakukan pengecekan kecukupan saldo
    // - Jika saldo cukup, kurangi saldo lalu tampilkan pesan berhasil
    // - Jika saldo tidak cukup, tampilkan pesan gagal

}
