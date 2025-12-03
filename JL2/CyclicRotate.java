class CyclicRotate {
    public static void main(String[] args) {
        int num = 19; // binary 10011
        int bits = 32; // assuming int is 32-bit
        int rotated = (num << 2) | (num >>> (bits - 2));
        System.out.println("After Left Rotate by 2: " +rotated);
    }
}