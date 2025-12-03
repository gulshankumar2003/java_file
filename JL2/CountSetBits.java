class CountSetBits {
    public static void main(String[] args) {
        int num = 29; // 11101 in binary
        int count = 0;
        while (num > 0) {
            count += (num & 1);
            num >>= 1;
        }
        System.out.println("Number of set bits: " + count);
    }
}