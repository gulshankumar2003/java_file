class Distance2D {
    public static void main(String[] args) {
        double x1 = 2, y1 = 3;
        double x2 = 7, y2 = 8;

        double distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));

        System.out.println("Distance = " + distance);
    }
}
