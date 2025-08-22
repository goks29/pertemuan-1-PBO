public class W1_soal5 {
    
    public static void main(String[] args) {
        String A = "hello";
        String B = "java";

        System.out.println(A.length() + B.length());

        if (A.compareTo(B) > 0) { //melihat setiap huruf dari awal dan mengurangi kedua string dengan kode hexa
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

        String FirstLetterA = A.substring(0, 1); //mengambil index pertama dari string A
        String RemainingA = A.substring(1); //mengambil index string dari urutan index 1 sampai terakhir

        String FirstLetterB = B.substring(0, 1);
        String RemainingB = B.substring(1);

        String UpperCaseA = FirstLetterA.toUpperCase() + RemainingA;
        String upperCaseB = FirstLetterB.toUpperCase() + RemainingB;

        System.out.println(UpperCaseA + " " + upperCaseB);

    }
}
