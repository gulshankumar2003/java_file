class RethrowExample {
    static void validate() throws ArithmeticException {
        try {
            int x = 10 / 0;
}
        catch (ArithmeticException e) {
            System.out.println("Inside validate method");
            throw e; 
        }
    }
    public static void main(String[] args) {
        try {
            validate();
        } 
        catch (ArithmeticException e) {
            System.out.println("ArithmeticException caught in main");
        }
    }
}
