public class W1_soal2_1 {
    public static final double CM_PER_INCH = 2.54; //nilai nya tidak bisa ubah-ubah dan berupa class (blueprint nya)
    public static void main(String[] args) {
        double paperWidth = 8.5;
        double paperHeight = 11;
        System.out.println("Paper size in centimeters: " + paperWidth * CM_PER_INCH + " by " + paperHeight * CM_PER_INCH);
    }
}