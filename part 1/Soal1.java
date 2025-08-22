public class Soal1 {
    public static void main(String[] args) {
        byte angka1 = 125;
        byte angka2 = 6;
        byte hasil = (byte) (angka1+angka2);
        //range byte -128 hingga 127
        System.out.println("Hasil 1"+hasil); //126,127, overflow, -128, -127, -126, -125 
    }
}
