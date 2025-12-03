class ReduceByHalf {
    public static void main(String[] args) {
        double num = 100;
        int steps = 0;
        while (num >= 1) {
        num /= 2;
        steps++;
        }
    System.out.println("Steps to reduce below 1: " + steps);
    }
}