class Segitiga extends BangunDatar {

    double alas;
    double tinggi;
    double sisi1, sisi2, sisi3;

    Segitiga(double a, double t, double s1, double s2, double s3){
        alas = a;
        tinggi = t;
        sisi1 = s1;
        sisi2 = s2;
        sisi3 = s3;
    }

    void hitungLuas(){
        luas = 0.5 * alas * tinggi;
        System.out.println("Luas Segitiga = " + luas);
    }

    void hitungKeliling(){
        keliling = sisi1 + sisi2 + sisi3;
        System.out.println("Keliling Segitiga = " + keliling);
    }
}