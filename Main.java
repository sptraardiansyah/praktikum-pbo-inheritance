public class Main {

    public static void main(String[] args) {

        BujurSangkar bs = new BujurSangkar(4);
        bs.hitungLuas();
        bs.hitungKeliling();

        System.out.println();

        PersegiPanjang pp = new PersegiPanjang(6,3);
        pp.hitungLuas();
        pp.hitungKeliling();

        System.out.println();

        Segitiga sg = new Segitiga(6,4,3,4,5);
        sg.hitungLuas();
        sg.hitungKeliling();
    }
}