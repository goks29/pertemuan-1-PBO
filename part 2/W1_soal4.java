class ConvertDataType {
    static short methodOne(long l) {
        int i = (int) l; //mengcasting nilai l ke int -> memasukannya ke dalam variabel i
        return (short)i;  //return nilai i dengan tipe short
    }

    public static void main(String[] args) {
        double d = 10.25;
        float f = (float) d;
        byte b = (byte) methodOne((long) f);
        System.out.println(b);
    }
}

