class CompoundInterest {
    public static void main(String[] args) {
        double principal = 10000, rate = 5, time = 2; // P, R%, T (in years)

        double amount = principal * Math.pow((1 + rate / 100), time);
        double ci = amount - principal;

        System.out.println("Compound Interest = " + ci);
        System.out.println("Total Amount = " + amount);
    }
}