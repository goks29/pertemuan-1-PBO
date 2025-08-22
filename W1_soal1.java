public class W1_soal1 {
    public static void main(String[] args) {
        int T = Integer.parseInt(args[0]);

        for (int i = 0; i < T; i++) {
            String TestNumber = args[i];

            try {
                long Num = Long.parseLong(TestNumber);

                System.out.println(Num + " can be fitted in :");
                if (Num >= Byte.MIN_VALUE && Num <= Byte.MAX_VALUE) {
                    System.out.println("* byte");
                }
                if (Num >= Short.MIN_VALUE && Num <= Short.MAX_VALUE) {
                    System.out.println("* short");
                }
                if (Num >= Integer.MIN_VALUE && Num <= Integer.MAX_VALUE) {
                    System.out.println("* int");
                }
                System.out.println("* long");
            } catch (NumberFormatException e) {
                System.out.println( TestNumber + " can't fitted anywhere.");
            }
        }
    }
}
