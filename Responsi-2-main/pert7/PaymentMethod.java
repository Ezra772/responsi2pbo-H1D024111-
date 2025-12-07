public interface PaymentMethod {

    // TODO: Tambahkan method abstract berikut:
    // - processPayment(): digunakan untuk memproses pembayaran
    String processPayment();
    // - getPaymentDetails(): mengembalikan informasi pembayaran
    String getPaymentDetails();
    // - getTransactionFee(): mengembalikan biaya transaksi
    double getTransactionFee();
    // - getBalance(): mengembalikan saldo	
    double getBalance();
}
