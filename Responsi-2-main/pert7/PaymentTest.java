public class PaymentTest {

    public static void main(String[] args) {

        // TODO:
        // - Buat objek dari EWalletPayment
        // - Panggil method yang telah dibuat untuk menguji fungsionalitas
        // - Tampilkan hasil akhir informasi saldo dan detail pembayaran
        //
        // Contoh alur (boleh diikuti atau dimodifikasi oleh praktikan):
        // 1. Menampilkan data sebelum transaksi
        // 2. Memproses pembayaran
        // 3. Menampilkan data setelah transaksi
        System.out.println("=== PROGRAM SISTEM PEMBAYARAN (E-WALLET) ===");
        EWalletPayment pay = new EWalletPayment("OVO", 150000, 50000);
        System.out.println("Saldo awal: " + pay.getBalance());
        System.out.println("Memproses pembayaran sebesar 50000...");
        System.out.println(pay.processPayment());
        System.out.println("Sisa saldo: " + pay.getBalance());
        System.out.println("Detail transaksi: " + pay.getPaymentDetails());
    }
}
