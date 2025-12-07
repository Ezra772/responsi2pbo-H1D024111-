public abstract class KendaraanGalaksi {

    // ==========================================================
    // ATRIBUT/STATE (semua private)
    // ==========================================================

    // TODO:
    // - String namaKendaraan
    // - int levelEnergi         (0–100)
    // - int kapasitasPenumpang
    private String namaKendaraan;
    private int levelEnergi;
    private int kapasitasPenumpang;
    


    // ==========================================================
    // CONSTRUCTOR
    // ==========================================================

    // TODO:
    // Constructor menerima:
    //   - namaKendaraan
    //   - kapasitasPenumpang
    // levelEnergi default = 100.
    public KendaraanGalaksi(String namaKendaraan, int kapasitasPenumpang) {
        this.namaKendaraan = namaKendaraan;
        this.kapasitasPenumpang = kapasitasPenumpang;
        this.levelEnergi = 100;
    }


    // ==========================================================
    // GETTER
    // ==========================================================

    // TODO: Getter namaKendaraan
    // TODO: Getter levelEnergi
    // TODO: Getter kapasitasPenumpang
    public String getNamaKendaraan() {
        return namaKendaraan;
    }
    public int getLevelEnergi() {
        return levelEnergi;
    }
    public int getKapasitasPenumpang() {
        return kapasitasPenumpang;
    }

    protected void setEnergi(int energi) {
        if (energi < 0) energi = 0;
        if (energi > 100) energi = 100;
        this.levelEnergi = energi;
    }

    // ==========================================================
    // METHOD BIASA
    // ==========================================================

    // TODO:
    // Method final tampilStatus()
    // Format:
    // "[namaKendaraan] | Energi: [levelEnergi]% | Kapasitas: [kapasitasPenumpang] awak"
     public final void tampilStatus() {
        System.out.println(getNamaKendaraan() + " | Energi: " + getLevelEnergi() + "% | Kapasitas: " + getKapasitasPenumpang() + " orang");
    }

    // ==========================================================
    // ABSTRACT METHOD (WAJIB DIIMPLEMENTASI SUBCLASS)
    // ==========================================================

    // TODO:
    // abstract void aktifkanMesin();
    abstract void aktifkanMesin();

    // TODO:
    // abstract void jelajah(int jarak);
    abstract void jelajah(int jarak);

    // TODO:
    // abstract void isiEnergi(int jumlah);
    abstract void isiEnergi(int jumlah);
}
