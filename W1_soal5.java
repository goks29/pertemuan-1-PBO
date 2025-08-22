public class W1_soal5 {
    
    public static void main(String[] args) {
        String A = "hello";
        String B = "java";

        System.out.println(A.length() + B.length());

        if (A.compareTo(B) > 0) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

        String FirstLetterA = A.substring(0, 1);
        String RemainingA = A.substring(1);

        String FirstLetterB = B.substring(0, 1);
        String RemainingB = B.substring(1);

        String UpperCaseA = FirstLetterA + RemainingA;
        String upperCaseB = FirstLetterB + RemainingB;

        System.out.println(UpperCaseA + " " + upperCaseB);

    }
}
