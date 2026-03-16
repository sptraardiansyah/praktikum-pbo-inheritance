class PersegiPanjang extends BangunDatar {

    double panjang;
    double lebar;

    PersegiPanjang(double p, double l){
        panjang = p;
        lebar = l;
    }

    void hitungLuas(){
        luas = panjang * lebar;
        System.out.println("Luas Persegi Panjang = " + luas);
    }

    void hitungKeliling(){
        keliling = 2 * (panjang + lebar);
        System.out.println("Keliling Persegi Panjang = " + keliling);
    }
}