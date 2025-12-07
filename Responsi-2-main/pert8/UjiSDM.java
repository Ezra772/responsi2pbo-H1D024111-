public class UjiSDM {
    public static void main(String[] args) {
        
        // ==========================================================
        // DATA UJI COBA
        // ==========================================================
        System.out.println("=== UJI SDM PERUSAHAAN ===\n");
        
        // 1. BUAT OBJEK ProgrammerMagang
        // Gunakan constructor dengan data: "Andi", 50000.0, "1234".
        ProgrammerMagang p = new ProgrammerMagang("Andi", 50000.0, "1234");

        
        // 2. PENGUJIAN METODE BERURUTAN
        
        // Panggil method hitungGaji(160).
        p.hitungGaji(160);
        
        // Cetak hasil dari method getStatusCuti().
        System.out.println("Status cuti: " + p.getStatusCuti());
        
        // Panggil login("9999") (Tes PIN salah).
        p.login("9999");
        
        // Panggil login("1234") (Tes PIN benar).
        p.login("1234");
        
        // Cetak hasil dari method getRoleAkses().
        System.out.println("Role akses: " + p.getRoleAkses());
        
        // Panggil perpanjangKontrak(6).
        p.perpanjangKontrak(6);
        
        // Panggil logout().
        p.logout();
    
    }
}