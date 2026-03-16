class BujurSangkar extends BangunDatar {
    double sisi;

    BujurSangkar(double sisi) {
        this.sisi = sisi;
    }

    void hitungLuas() {
        luas = sisi * sisi;
        System.out.println("Luas Bujur Sangkar = " + luas);
    }

    void hitungKeliling() {
        keliling = 4 * sisi;
        System.out.println("Keliling Bujur Sangkar = " + keliling);
    }
}