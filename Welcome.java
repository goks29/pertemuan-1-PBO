public class Welcome {
   public Welcome() {
   }

   public static void main(String[] args) {
      String var1 = "Welcome to Core Java!";
      System.out.println(var1);

      for(int var2 = 0; var2 < var1.length(); ++var2) {
         System.out.print("=");
         System.out.println();
      }

   }
}
