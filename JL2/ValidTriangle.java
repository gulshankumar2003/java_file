class ValidTriangle {
    public static void main(String[] args) {
        int a = 60, b = 60, c = 60;
        if ((a + b + c == 180) && a > 0 && b > 0 && c > 0)
            System.out.println("Valid Triangle");
        else
            System.out.println("Invalid Triangle");
    }
}