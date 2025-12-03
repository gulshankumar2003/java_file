class VisitorCounter {
    public static void main(String[] args){
        int visitors = 0;
        System.out.println("Visitors entering store:");
        System.out.println("Prefix: " + (++visitors)); // 1
        System.out.println("Postfix: " + (visitors++)); // 1 but increments after
        System.out.println("Total Visitors: " + visitors); // 2
    }
}