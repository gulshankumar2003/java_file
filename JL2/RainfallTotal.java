class RainfallTotal {
    public static void main(String[] args) {
        int[] rainfall = {12, 15, 10, 8, 20, 5, 14};
        int total = 0;
        for (int i = 0; i < rainfall.length; i++) {
        total += rainfall[i];
        }
        System.out.println("Total Rainfall in 7 days: " + total);
    }
}